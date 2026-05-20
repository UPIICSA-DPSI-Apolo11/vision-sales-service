package upiicsa.dev.ServicioOptometria.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.domain.Contacto;
import upiicsa.dev.ServicioOptometria.domain.Sujeto;
import upiicsa.dev.ServicioOptometria.dto.RegistroPacienteDTO;
import upiicsa.dev.ServicioOptometria.repository.ContactoRepository;
import upiicsa.dev.ServicioOptometria.repository.SujetoRepository;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements IPacienteService {

    @Autowired
    private SujetoRepository sujetoRepository;

    @Autowired
    private ContactoRepository contactoRepository;

    @Override
    @Transactional
    public Map<String, Object> registrarNuevoPaciente(RegistroPacienteDTO datos) {
        Map<String, Object> resultado = new HashMap<>();

        // 1) Validaciones previas para evitar violaciones de constraints
        // Verificar CURP
        Optional<Sujeto> sujetoExistenteCurp = sujetoRepository.findByCurp(datos.getCurp());
        if (sujetoExistenteCurp.isPresent()) {
            Sujeto s = sujetoExistenteCurp.get();
            if (s.getNombre().equalsIgnoreCase(datos.getNombre())
                    && s.getApellidoPaterno().equalsIgnoreCase(datos.getApellidoPaterno())
                    && (s.getApellidoMaterno() == null && datos.getApellidoMaterno() == null
                    || s.getApellidoMaterno() != null && s.getApellidoMaterno().equalsIgnoreCase(datos.getApellidoMaterno()))) {
                resultado.put("error", "400 Bad Request");
                resultado.put("mensaje", "El paciente ya se encuentra registrado con el ID: " + s.getIdSujeto());
                resultado.put("idSujetoExistente", s.getIdSujeto());
                return resultado;
            }
        }

        // Verificar contacto existente por correo o teléfono
        Optional<Contacto> contactoExistenteCorreo = contactoRepository.findByCorreo(datos.getCorreo());
        Optional<Contacto> contactoExistenteTelefono = contactoRepository.findByTelefonoCelular(datos.getTelefono());
        Optional<Contacto> contactoExistente = contactoExistenteCorreo.or(() -> contactoExistenteTelefono);

        if (contactoExistente.isPresent()) {
            Sujeto sujetoRelacionado = contactoExistente.get().getSujeto();
            if (sujetoRelacionado.getNombre().equalsIgnoreCase(datos.getNombre())
                    && sujetoRelacionado.getApellidoPaterno().equalsIgnoreCase(datos.getApellidoPaterno())
                    && (sujetoRelacionado.getApellidoMaterno() == null && datos.getApellidoMaterno() == null
                    || sujetoRelacionado.getApellidoMaterno() != null && sujetoRelacionado.getApellidoMaterno().equalsIgnoreCase(datos.getApellidoMaterno()))) {

                resultado.put("error", "400 Bad Request");
                resultado.put("mensaje", "El paciente ya se encuentra registrado con el ID: " + sujetoRelacionado.getIdSujeto());
                resultado.put("idSujetoExistente", sujetoRelacionado.getIdSujeto());
                return resultado;
            } else {
                // Vínculo familiar: crear nuevo sujeto y contacto (aquí no debería haber conflicto porque contact check ya se hizo)
                Sujeto nuevoSujeto = convertirDTOaSujeto(datos);
                nuevoSujeto.setIdEstatus(1);
                nuevoSujeto.setCreadoPor("SISTEMA");
                nuevoSujeto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

                Sujeto sujetoGuardado = sujetoRepository.save(nuevoSujeto);

                Contacto nuevoContacto = new Contacto();
                nuevoContacto.setSujeto(sujetoGuardado);
                nuevoContacto.setCorreo(datos.getCorreo());
                nuevoContacto.setTelefonoCelular(datos.getTelefono());
                nuevoContacto.setCreadoPor("SISTEMA");
                nuevoContacto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

                contactoRepository.save(nuevoContacto);

                resultado.put("status", "VINCULO_FAMILIAR");
                resultado.put("mensaje", "Se ha detectado un contacto existente. Creando vínculo familiar para " + datos.getNombre());
                resultado.put("idSujetoCreado", sujetoGuardado.getIdSujeto());
                resultado.put("idSujetoRelacionado", sujetoRelacionado.getIdSujeto());
                return resultado;
            }
        }

        // Si llegamos aquí, no existía contacto ni CURP: registrar nuevo sujeto + contacto
        try {
            Sujeto nuevoSujeto = convertirDTOaSujeto(datos);
            nuevoSujeto.setIdEstatus(1);
            nuevoSujeto.setCreadoPor("SISTEMA");
            nuevoSujeto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

            Sujeto sujetoGuardado = sujetoRepository.save(nuevoSujeto);

            Contacto nuevoContacto = new Contacto();
            nuevoContacto.setSujeto(sujetoGuardado);
            nuevoContacto.setCorreo(datos.getCorreo());
            nuevoContacto.setTelefonoCelular(datos.getTelefono());
            nuevoContacto.setCreadoPor("SISTEMA");
            nuevoContacto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

            contactoRepository.save(nuevoContacto);

            resultado.put("status", "NUEVO_REGISTRO");
            resultado.put("mensaje", "Paciente registrado exitosamente.");
            resultado.put("idSujeto", sujetoGuardado.getIdSujeto());
            return resultado;

        } catch (org.springframework.dao.DataIntegrityViolationException ex) {
            // Excepción de integridad: devolvemos info clara al caller; no intentamos más operaciones.
            resultado.put("error", "400 Bad Request");
            resultado.put("mensaje", "Violación de integridad en la BD: " + ex.getMostSpecificCause().getMessage());
            return resultado;
        } catch (Exception ex) {
            resultado.put("error", "500 Internal Server Error");
            resultado.put("mensaje", "Error al registrar el paciente: " + ex.getMessage());
            return resultado;
        }
    }

    // Método privado añadido: convierte DTO a entidad Sujeto
    private Sujeto convertirDTOaSujeto(RegistroPacienteDTO dto) {
        Sujeto sujeto = new Sujeto();
        sujeto.setNombre(dto.getNombre());
        sujeto.setApellidoPaterno(dto.getApellidoPaterno());
        sujeto.setApellidoMaterno(dto.getApellidoMaterno());
        sujeto.setCurp(dto.getCurp());
        sujeto.setFechaNacimiento(dto.getFechaNacimiento());
        sujeto.setGenero(dto.getGenero());
        // No seteamos campos relacionados con auditoría/estatus aquí, se rellenan donde se guarda
        return sujeto;
    }
}