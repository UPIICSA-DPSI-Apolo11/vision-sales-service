package upiicsa.dev.serviciovendedor.service.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.serviciovendedor.entity.EstadoUsuario;
import upiicsa.dev.serviciovendedor.entity.HistorialAsignacion;
import upiicsa.dev.serviciovendedor.entity.PerfilLaboral;
import upiicsa.dev.serviciovendedor.entity.Sujeto;
import upiicsa.dev.serviciovendedor.entity.VentaEncabezado;
import upiicsa.dev.serviciovendedor.repository.EstadoUsuarioRepository;
import upiicsa.dev.serviciovendedor.repository.HistorialAsignacionRepository;
import upiicsa.dev.serviciovendedor.repository.PerfilLaboralRepository;
import upiicsa.dev.serviciovendedor.repository.SujetoRepository;
import upiicsa.dev.serviciovendedor.repository.VentaEncabezadoRepository;
import upiicsa.dev.serviciovendedor.service.SalesLimboService;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
@Transactional
public class SalesLimboServiceImpl implements SalesLimboService {

    private static final String ROL_ASESOR_VENTAS = "ASESOR_VENTAS";
    private static final String ESTADO_DISPONIBLE = "DISPONIBLE";
    private static final String TIPO_ASIGNACION_ASESOR = "ASESOR";

    private final PerfilLaboralRepository perfilLaboralRepository;
    private final SujetoRepository sujetoRepository;
    private final EstadoUsuarioRepository estadoUsuarioRepository;
    private final HistorialAsignacionRepository historialAsignacionRepository;
    private final VentaEncabezadoRepository ventaEncabezadoRepository;

    public SalesLimboServiceImpl(
        PerfilLaboralRepository perfilLaboralRepository,
        SujetoRepository sujetoRepository,
        EstadoUsuarioRepository estadoUsuarioRepository,
        HistorialAsignacionRepository historialAsignacionRepository,
        VentaEncabezadoRepository ventaEncabezadoRepository
    ) {
        this.perfilLaboralRepository = perfilLaboralRepository;
        this.sujetoRepository = sujetoRepository;
        this.estadoUsuarioRepository = estadoUsuarioRepository;
        this.historialAsignacionRepository = historialAsignacionRepository;
        this.ventaEncabezadoRepository = ventaEncabezadoRepository;
    }

    @Override
    public Map<String, Object> obtenerAsesoresDisponibles() {
        try {
            log.info("Obteniendo asesores disponibles");

            List<PerfilLaboral> perfiles = perfilLaboralRepository
                .findAsesoresByRolAndEstado(ROL_ASESOR_VENTAS, ESTADO_DISPONIBLE);

            List<Map<String, Object>> asesoresDisponibles = perfiles.stream()
                .map(this::mapAsesor)
                .toList();

            Map<String, Object> response = new HashMap<>();
            response.put("exito", true);
            response.put("total", asesoresDisponibles.size());
            response.put("asesores", asesoresDisponibles);

            return response;

        } catch (Exception e) {
            log.error("Error al obtener asesores disponibles", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("exito", false);
            errorResponse.put("mensaje", "Error: " + e.getMessage());
            return errorResponse;
        }
    }

    @Override
    public Map<String, Object> asignarAsesor(Map<String, Object> request) {
        try {
            Long idPaciente = obtenerLongRequerido(request, "idPaciente");
            Long idExamen = obtenerLongRequerido(request, "idExamen");

            log.info("Asignando asesor para paciente: {} con examen: {}", idPaciente, idExamen);

            if (!sujetoRepository.existsById(idPaciente.intValue())) {
                Map<String, Object> response = new HashMap<>();
                response.put("exito", false);
                response.put("mensaje", "Paciente no encontrado");
                return response;
            }

            List<PerfilLaboral> asesoresDisponibles = perfilLaboralRepository
                .findAsesoresByRolAndEstado(ROL_ASESOR_VENTAS, ESTADO_DISPONIBLE);

            if (asesoresDisponibles.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("exito", false);
                response.put("mensaje", "No hay asesores disponibles en este momento");
                response.put("idPaciente", idPaciente);
                response.put("idExamen", idExamen);
                return response;
            }

            PerfilLaboral perfilAsignado = asesoresDisponibles.get(0);
            Sujeto asesor = perfilAsignado.getSujeto();

            actualizarEstadoOperativo(asesor.getIdSujeto(), "OCUPADO");
            registrarHistorialAsignacion(
                idPaciente.intValue(),
                asesor.getIdSujeto(),
                "Asignación automática post-consulta. Examen: " + idExamen
            );

            Map<String, Object> response = new HashMap<>();
            response.put("exito", true);
            response.put("mensaje", "Asesor asignado exitosamente");
            response.put("idPaciente", idPaciente);
            response.put("idExamen", idExamen);
            response.put("asesor", mapAsesor(perfilAsignado));

            return response;

        } catch (Exception e) {
            log.error("Error al asignar asesor", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("exito", false);
            errorResponse.put("mensaje", "Error: " + e.getMessage());
            return errorResponse;
        }
    }

    @Override
    public Map<String, Object> obtenerExamenPaciente(Long idPaciente) {
        try {
            log.info("Obteniendo examen del paciente: {}", idPaciente);

            Optional<VentaEncabezado> ultimaVenta = ventaEncabezadoRepository
                .findTopBySujetoPacienteIdSujetoOrderByFechaCreacionDesc(idPaciente.intValue());

            if (ultimaVenta.isEmpty()) {
                Map<String, Object> response = new HashMap<>();
                response.put("exito", false);
                response.put("mensaje", "No hay información comercial para el paciente");
                response.put("idPaciente", idPaciente);
                return response;
            }

            VentaEncabezado venta = ultimaVenta.get();
            Map<String, Object> response = new HashMap<>();
            response.put("exito", true);
            response.put("idPaciente", idPaciente);
            response.put("idVenta", venta.getIdVenta());
            response.put("estadoPago", venta.getEstadoPago());
            response.put("fechaVenta", venta.getFechaCreacion());
            response.put("mensaje", "Datos comerciales recuperados exitosamente");

            return response;

        } catch (Exception e) {
            log.error("Error al obtener examen del paciente", e);
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("exito", false);
            errorResponse.put("mensaje", "Error: " + e.getMessage());
            return errorResponse;
        }
    }

    @Override
    public void actualizarEstadoAsesor(Long idAsesor, String estado) {
        try {
            log.info("Actualizando estado de asesor {} a {}", idAsesor, estado);

            PerfilLaboral perfilLaboral = perfilLaboralRepository
                .findBySujetoIdSujeto(idAsesor.intValue())
                .orElseThrow(() -> new IllegalArgumentException("No se encontró perfil laboral para el asesor"));

            if (perfilLaboral.getRol() == null
                || perfilLaboral.getRol().getNombreRol() == null
                || !ROL_ASESOR_VENTAS.equalsIgnoreCase(perfilLaboral.getRol().getNombreRol())) {
                throw new IllegalArgumentException("El sujeto indicado no tiene rol ASESOR_VENTAS");
            }

            actualizarEstadoOperativo(idAsesor.intValue(), estado);
        } catch (Exception e) {
            log.error("Error al actualizar estado del asesor", e);
            throw new IllegalArgumentException("No se pudo actualizar el estado del asesor: " + e.getMessage(), e);
        }
    }

    private void actualizarEstadoOperativo(Integer idSujeto, String estado) {
        String estadoNormalizado = estado.toUpperCase();
        EstadoUsuario estadoUsuario = estadoUsuarioRepository.findBySujetoIdSujeto(idSujeto)
            .orElseGet(() -> EstadoUsuario.builder()
                .sujeto(sujetoRepository.getReferenceById(idSujeto))
                .estado(estadoNormalizado)
                .fechaActualizacion(LocalDateTime.now())
                .build());

        estadoUsuario.setEstado(estadoNormalizado);
        estadoUsuario.setFechaActualizacion(LocalDateTime.now());
        estadoUsuarioRepository.save(estadoUsuario);
    }

    private void registrarHistorialAsignacion(Integer idPaciente, Integer idAsesor, String motivo) {
        HistorialAsignacion historial = HistorialAsignacion.builder()
            .idPaciente(idPaciente)
            .idUsuarioAsignado(idAsesor)
            .tipoAsignacion(TIPO_ASIGNACION_ASESOR)
            .estadoAsignacion("ACTIVA")
            .fechaAsignacion(LocalDateTime.now())
            .rolUsuario(ROL_ASESOR_VENTAS)
            .motivo(motivo)
            .creadoPor("LIMBO_INTEGRATION")
            .fechaCreacion(LocalDateTime.now())
            .build();

        historialAsignacionRepository.save(historial);
    }

    private Map<String, Object> mapAsesor(PerfilLaboral perfil) {
        Sujeto s = perfil.getSujeto();
        String estadoOperativo = estadoUsuarioRepository.findBySujetoIdSujeto(s.getIdSujeto())
            .map(EstadoUsuario::getEstado)
            .orElse(null);

        Map<String, Object> asesor = new HashMap<>();
        asesor.put("idAsesor", s.getIdSujeto());
        asesor.put("nombre", s.getNombre());
        asesor.put("apellidoPaterno", s.getApellidoPaterno());
        asesor.put("apellidoMaterno", s.getApellidoMaterno());
        asesor.put("matricula", perfil.getMatricula());
        asesor.put("estado", estadoOperativo);
        return asesor;
    }

    private Long obtenerLongRequerido(Map<String, Object> request, String campo) {
        Object valor = request.get(campo);
        if (!(valor instanceof Number number)) {
            throw new IllegalArgumentException("Campo requerido inválido: " + campo);
        }
        return number.longValue();
    }
}
