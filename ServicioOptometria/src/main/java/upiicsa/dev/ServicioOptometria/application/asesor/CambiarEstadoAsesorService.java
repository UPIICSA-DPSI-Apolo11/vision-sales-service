package upiicsa.dev.ServicioOptometria.application.asesor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoAsesor;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoUsuario;
import upiicsa.dev.ServicioOptometria.domain.asesor.ports.EstadoUsuarioPort;
import upiicsa.dev.ServicioOptometria.domain.port.PacientePersistencePort;

@Service
public class CambiarEstadoAsesorService implements CambiarEstadoAsesorUseCase {

    private final EstadoUsuarioPort estadoUsuarioPort;
    private final PacientePersistencePort pacientePersistencePort;

    public CambiarEstadoAsesorService(EstadoUsuarioPort estadoUsuarioPort, PacientePersistencePort pacientePersistencePort) {
        this.estadoUsuarioPort = estadoUsuarioPort;
        this.pacientePersistencePort = pacientePersistencePort;
    }

    @Override
    @Transactional
    public EstadoUsuario ejecutar(Integer idSujeto, EstadoAsesor estado) {
        if (idSujeto == null || idSujeto <= 0) {
            throw new IllegalArgumentException("El ID_Sujeto es obligatorio y debe ser mayor a 0.");
        }
        if (estado == null) {
            throw new IllegalArgumentException("El estado es obligatorio.");
        }

        boolean sujetoExiste = pacientePersistencePort.existsSujetoById(idSujeto);
        if (!sujetoExiste) {
            throw new RuntimeException("El sujeto con ID " + idSujeto + " no existe.");
        }

        return estadoUsuarioPort.upsertEstado(idSujeto, estado);
    }
}