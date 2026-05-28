package upiicsa.dev.serviciovendedor.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.serviciovendedor.dto.OrdenTrabajoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciovendedor.entity.OrdenTrabajo;
import upiicsa.dev.serviciovendedor.repository.OrdenTrabajoRepository;
import upiicsa.dev.serviciovendedor.repository.VentaEncabezadoRepository;
import upiicsa.dev.serviciovendedor.repository.SujetoRepository;
import upiicsa.dev.serviciovendedor.service.OrdenTrabajoService;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrdenTrabajoServiceImpl implements OrdenTrabajoService {
    private final OrdenTrabajoRepository ordenRepository;
    private final VentaEncabezadoRepository ventaRepository;
    private final SujetoRepository sujetoRepository;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    @Override
    public OrdenTrabajoResponseDTO crear(OrdenTrabajoRequestDTO request) {
        OrdenTrabajo orden = OrdenTrabajo.builder()
                .venta(ventaRepository.findById(request.getIdVenta())
                    .orElseThrow(() -> new RuntimeException("Venta no encontrada")))
                .idExamen(request.getIdExamen())
                .tecnico(request.getIdTecnico() != null ? 
                    sujetoRepository.findById(request.getIdTecnico()).orElse(null) : null)
                .estadoTaller("PENDIENTE")
                .prioridad(request.getPrioridad() != null ? request.getPrioridad() : 1)
                .comentarios(request.getComentarios())
                .creadoPor("SYSTEM")
                .fechaCreacion(LocalDateTime.now())
                .build();

        OrdenTrabajo saved = ordenRepository.save(orden);
        return mapToResponseDTO(saved);
    }

    @Override
    public OrdenTrabajoResponseDTO obtenerPorId(Integer id) {
        return ordenRepository.findById(id)
                .map(this::mapToResponseDTO)
                .orElseThrow(() -> new RuntimeException("Orden de trabajo no encontrada"));
    }

    @Override
    public List<OrdenTrabajoResponseDTO> obtenerTodas() {
        return ordenRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public OrdenTrabajoResponseDTO actualizar(Integer id, OrdenTrabajoRequestDTO request) {
        OrdenTrabajo orden = ordenRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Orden de trabajo no encontrada"));

        orden.setEstadoTaller("PENDIENTE");
        orden.setPrioridad(request.getPrioridad());
        orden.setComentarios(request.getComentarios());

        OrdenTrabajo updated = ordenRepository.save(orden);
        return mapToResponseDTO(updated);
    }

    @Override
    public void eliminar(Integer id) {
        ordenRepository.deleteById(id);
    }

    @Override
    public List<OrdenTrabajoResponseDTO> obtenerPorEstado(String estado) {
        return ordenRepository.findByEstadoTaller(estado).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<OrdenTrabajoResponseDTO> obtenerPorVenta(Integer idVenta) {
        return ordenRepository.findByVentaIdVenta(idVenta).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private OrdenTrabajoResponseDTO mapToResponseDTO(OrdenTrabajo orden) {
        return OrdenTrabajoResponseDTO.builder()
                .idOrden(orden.getIdOrden())
                .idVenta(orden.getVenta().getIdVenta())
                .idExamen(orden.getIdExamen())
                .idTecnico(orden.getTecnico() != null ? orden.getTecnico().getIdSujeto() : null)
                .estadoTaller(orden.getEstadoTaller())
                .prioridad(orden.getPrioridad())
                .fechaInicio(orden.getFechaInicio() != null ? orden.getFechaInicio().format(dateFormatter) : null)
                .fechaTermino(orden.getFechaTermino() != null ? orden.getFechaTermino().format(dateFormatter) : null)
                .fechaEntrega(orden.getFechaEntrega() != null ? orden.getFechaEntrega().format(dateFormatter) : null)
                .comentarios(orden.getComentarios())
                .fechaCreacion(orden.getFechaCreacion().format(dateFormatter))
                .build();
    }
}
