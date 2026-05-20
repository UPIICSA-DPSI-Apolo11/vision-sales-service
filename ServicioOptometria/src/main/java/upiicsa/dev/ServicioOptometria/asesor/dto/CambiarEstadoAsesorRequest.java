package upiicsa.dev.ServicioOptometria.api.asesor.dto;

import jakarta.validation.constraints.NotNull;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoAsesor;

public class CambiarEstadoAsesorRequest {

    @NotNull(message = "El estado es obligatorio.")
    private EstadoAsesor estado;

    public EstadoAsesor getEstado() {
        return estado;
    }

    public void setEstado(EstadoAsesor estado) {
        this.estado = estado;
    }
}