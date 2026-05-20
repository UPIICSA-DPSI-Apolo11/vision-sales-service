package upiicsa.dev.ServicioOptometria.service;

import upiicsa.dev.ServicioOptometria.dto.RegistroPacienteDTO;
import java.util.Map;

public interface IPacienteService {
    // Método para procesar el registro siguiendo la lógica RN-01
    Map<String, Object> registrarNuevoPaciente(RegistroPacienteDTO datos);
}