package upiicsa.dev.ServicioOptometria.application.asesor;

import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoAsesor;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoUsuario;

public interface CambiarEstadoAsesorUseCase {
    EstadoUsuario ejecutar(Integer idSujeto, EstadoAsesor estado);
}