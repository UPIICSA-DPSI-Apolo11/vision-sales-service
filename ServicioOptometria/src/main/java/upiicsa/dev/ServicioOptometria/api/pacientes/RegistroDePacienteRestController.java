package upiicsa.dev.ServicioOptometria.api.pacientes;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import upiicsa.dev.ServicioOptometria.api.pacientes.dto.RegistroPacienteDTO;
import upiicsa.dev.ServicioOptometria.application.pacientes.RegistrarNuevoPacienteUseCase;

import java.util.Map;

@RestController
@RequestMapping("/api/pacientes")
public class RegistroDePacienteRestController {

    private final RegistrarNuevoPacienteUseCase registrarNuevoPacienteUseCase;

    public RegistroDePacienteRestController(RegistrarNuevoPacienteUseCase registrarNuevoPacienteUseCase) {
        this.registrarNuevoPacienteUseCase = registrarNuevoPacienteUseCase;
    }

    @GetMapping
    public ResponseEntity<Map<String, Object>> obtenerPacientes() {
        Map<String, Object> resultado = new java.util.HashMap<>();
        resultado.put("mensaje", "Endpoint de listar pacientes (próximamente implementado)");
        resultado.put("status", "OK");
        return new ResponseEntity<>(resultado, HttpStatus.OK);
    }

    @PostMapping("/registrar")
    public ResponseEntity<Map<String, Object>> registrarPaciente(@Valid @RequestBody RegistroPacienteDTO registroDTO) {

        Map<String, Object> resultado = registrarNuevoPacienteUseCase.registrarNuevoPaciente(registroDTO);

        if (resultado.containsKey("error")) {
            return new ResponseEntity<>(resultado, HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(resultado, HttpStatus.CREATED);
    }
}