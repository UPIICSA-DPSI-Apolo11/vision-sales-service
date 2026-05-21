package upiicsa.dev.ServicioOptometria.application.pacientes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.api.pacientes.dto.RegistroPacienteDTO;
import upiicsa.dev.ServicioOptometria.domain.Contacto;
import upiicsa.dev.ServicioOptometria.domain.Sujeto;
import upiicsa.dev.ServicioOptometria.domain.port.PacientePersistencePort;

import java.sql.Timestamp;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class PacienteServiceImpl implements RegistrarNuevoPacienteUseCase {

    private final PacientePersistencePort pacientePersistencePort;

    @Autowired
    public PacienteServiceImpl(PacientePersistencePort pacientePersistencePort) {
        this.pacientePersistencePort = pacientePersistencePort;
    }

    @Override
    public Map<String, Object> registrarNuevoPaciente(RegistroPacienteDTO datos) {
        Map<String, Object> resultado = new HashMap<>();

        Optional<Sujeto> sujetoExistenteCurp = pacientePersistencePort.findSujetoByCurp(datos.getCurp());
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

        Optional<Contacto> contactoExistenteCorreo = pacientePersistencePort.findContactoByCorreo(datos.getCorreo());
        Optional<Contacto> contactoExistenteTelefono = pacientePersistencePort.findContactoByTelefonoCelular(datos.getTelefono());
        Optional<Contacto> contactoExistente = contactoExistenteCorreo.isPresent() ? contactoExistenteCorreo : contactoExistenteTelefono;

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
                Sujeto nuevoSujeto = convertirDTOaSujeto(datos);
                nuevoSujeto.setIdEstatus(1);
                nuevoSujeto.setCreadoPor("SISTEMA");
                nuevoSujeto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

                Sujeto sujetoGuardado = pacientePersistencePort.saveSujeto(nuevoSujeto);

                Contacto nuevoContacto = new Contacto();
                nuevoContacto.setSujeto(sujetoGuardado);
                nuevoContacto.setCorreo(datos.getCorreo());
                nuevoContacto.setTelefonoCelular(datos.getTelefono());
                nuevoContacto.setCreadoPor("SISTEMA");
                nuevoContacto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

                pacientePersistencePort.saveContacto(nuevoContacto);

                resultado.put("status", "VINCULO_FAMILIAR");
                resultado.put("mensaje", "Se ha detectado un contacto existente. Creando vínculo familiar para " + datos.getNombre());
                resultado.put("idSujetoCreado", sujetoGuardado.getIdSujeto());
                resultado.put("idSujetoRelacionado", sujetoRelacionado.getIdSujeto());
                return resultado;
            }
        }

        try {
            Sujeto nuevoSujeto = convertirDTOaSujeto(datos);
            nuevoSujeto.setIdEstatus(1);
            nuevoSujeto.setCreadoPor("SISTEMA");
            nuevoSujeto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

            Sujeto sujetoGuardado = pacientePersistencePort.saveSujeto(nuevoSujeto);

            Contacto nuevoContacto = new Contacto();
            nuevoContacto.setSujeto(sujetoGuardado);
            nuevoContacto.setCorreo(datos.getCorreo());
            nuevoContacto.setTelefonoCelular(datos.getTelefono());
            nuevoContacto.setCreadoPor("SISTEMA");
            nuevoContacto.setFechaCreacion(new Timestamp(System.currentTimeMillis()));

            pacientePersistencePort.saveContacto(nuevoContacto);

            resultado.put("status", "NUEVO_REGISTRO");
            resultado.put("mensaje", "Paciente registrado exitosamente.");
            resultado.put("idSujeto", sujetoGuardado.getIdSujeto());
            return resultado;

        } catch (Exception ex) {
            resultado.put("error", "500 Internal Server Error");
            resultado.put("mensaje", "Error al registrar el paciente: " + ex.getMessage());
            return resultado;
        }
    }

    private Sujeto convertirDTOaSujeto(RegistroPacienteDTO dto) {
        Sujeto sujeto = new Sujeto();
        sujeto.setNombre(dto.getNombre());
        sujeto.setApellidoPaterno(dto.getApellidoPaterno());
        sujeto.setApellidoMaterno(dto.getApellidoMaterno());
        sujeto.setCurp(dto.getCurp());
        sujeto.setFechaNacimiento(dto.getFechaNacimiento());
        sujeto.setGenero(dto.getGenero());
        return sujeto;
    }
}