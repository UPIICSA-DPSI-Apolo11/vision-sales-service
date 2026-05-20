package upiicsa.dev.ServicioOptometria.domain.asesor.ports;

import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoAsesor;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoUsuario;

public interface EstadoUsuarioPort {
    EstadoUsuario upsertEstado(Integer idSujeto, EstadoAsesor estado);
}