package upiicsa.dev.ServicioOptometria.application.pacientes;

import upiicsa.dev.ServicioOptometria.api.pacientes.dto.RegistroPacienteDTO;

import java.util.Map;

public interface RegistrarNuevoPacienteUseCase {
    Map<String, Object> registrarNuevoPaciente(RegistroPacienteDTO datos);
}