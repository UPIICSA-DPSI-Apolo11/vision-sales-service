package upiicsa.dev.ServicioOptometria.api.asesor;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import upiicsa.dev.ServicioOptometria.api.asesor.dto.CambiarEstadoAsesorRequest;
import upiicsa.dev.ServicioOptometria.api.asesor.dto.EstadoAsesorResponse;
import upiicsa.dev.ServicioOptometria.application.asesor.CambiarEstadoAsesorUseCase;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoUsuario;

@RestController
@RequestMapping("/api/asesores")
public class AsesorEstadoController {

    private final CambiarEstadoAsesorUseCase cambiarEstadoAsesorUseCase;

    public AsesorEstadoController(CambiarEstadoAsesorUseCase cambiarEstadoAsesorUseCase) {
        this.cambiarEstadoAsesorUseCase = cambiarEstadoAsesorUseCase;
    }

    @PutMapping("/{idSujeto}/estado")
    public ResponseEntity<EstadoAsesorResponse> cambiarEstado(
            @PathVariable Integer idSujeto,
            @Valid @RequestBody CambiarEstadoAsesorRequest request) {

        EstadoUsuario estadoActualizado = cambiarEstadoAsesorUseCase.ejecutar(idSujeto, request.getEstado());

        EstadoAsesorResponse response = new EstadoAsesorResponse();
        response.setIdEstadoUsuario(estadoActualizado.getIdEstadoUsuario());
        response.setIdSujeto(estadoActualizado.getIdSujeto());
        response.setEstado(estadoActualizado.getEstado().name());
        response.setFechaActualizacion(estadoActualizado.getFechaActualizacion());
        response.setMensaje("Estado del asesor actualizado correctamente.");

        return ResponseEntity.ok(response);
    }
}