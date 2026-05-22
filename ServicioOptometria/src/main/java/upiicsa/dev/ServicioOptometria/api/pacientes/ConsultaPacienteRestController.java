package upiicsa.dev.ServicioOptometria.api.pacientes;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.ServicioOptometria.api.pacientes.dto.PacienteResponseDTO;
import upiicsa.dev.ServicioOptometria.application.pacientes.ConsultarPacienteUseCase;

import java.util.Optional;

@RestController
@RequestMapping("/api/pacientes")
public class ConsultaPacienteRestController {

    private final ConsultarPacienteUseCase consultarPacienteUseCase;

    public ConsultaPacienteRestController(ConsultarPacienteUseCase consultarPacienteUseCase) {
        this.consultarPacienteUseCase = consultarPacienteUseCase;
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPorId(@PathVariable("id") Integer id) {
        boolean isAsesor = currentUserIsAsesor();
        Optional<PacienteResponseDTO> dto = consultarPacienteUseCase.obtenerPorId(id, isAsesor);
        if (dto.isPresent()) {
            return ResponseEntity.ok(dto.get());
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Paciente no encontrado");
        }
    }

    @GetMapping
    public ResponseEntity<?> buscar(
            @RequestParam(value = "q", required = false) String q,
            @RequestParam(value = "curp", required = false) String curp,
            @RequestParam(value = "page", required = false) Integer page,
            @RequestParam(value = "size", required = false) Integer size
    ) {
        boolean isAsesor = false; // security not configured in test environment; default to non-asesor

        if (page == null || size == null) {
            return ResponseEntity.badRequest().body("Parámetros 'page' y 'size' son obligatorios");
        }

        if (size < 1 || size > 20) {
            return ResponseEntity.badRequest().body("El tamaño debe estar entre 1 y 20");
        }

        if (curp != null && !curp.isBlank()) {
            Optional<PacienteResponseDTO> maybe = consultarPacienteUseCase.obtenerPorCurp(curp, isAsesor);
            if (maybe.isPresent()) return ResponseEntity.ok(maybe.get());
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Paciente no encontrado por CURP");
        }

        Page<PacienteResponseDTO> result = consultarPacienteUseCase.buscar(q, page, size, isAsesor);
        return ResponseEntity.ok(result);
    }

    private boolean currentUserIsAsesor() {
        // Security not enabled in the project by default; integrate Spring Security later.
        return false;
    }
}
