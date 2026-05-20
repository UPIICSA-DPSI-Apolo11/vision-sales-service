package upiicsa.dev.ServicioOptometria.Controller;

import upiicsa.dev.ServicioOptometria.dto.RegistroPacienteDTO;
import upiicsa.dev.ServicioOptometria.service.IPacienteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/pacientes")
public class RegistroDePacienteRestController {

    @Autowired
    private IPacienteService pacienteService;

    @GetMapping
    public ResponseEntity<Map<String, Object>> obtenerPacientes() {
        Map<String, Object> resultado = new java.util.HashMap<>();
        resultado.put("mensaje", "Endpoint de listar pacientes (próximamente implementado)");
        resultado.put("status", "OK");
        return new ResponseEntity<>(resultado, HttpStatus.OK);
    }

    @PostMapping("/registrar")
    public ResponseEntity<Map<String, Object>> registrarPaciente(@Valid @RequestBody RegistroPacienteDTO registroDTO) {

        Map<String, Object> resultado = pacienteService.registrarNuevoPaciente(registroDTO);

        if (resultado.containsKey("error")) {
            return new ResponseEntity<>(resultado, HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<>(resultado, HttpStatus.CREATED);
    }
}