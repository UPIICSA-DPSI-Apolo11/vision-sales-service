package upiicsa.dev.ServicioOptometria.application.asesor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoAsesor;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoUsuario;
import upiicsa.dev.ServicioOptometria.domain.asesor.ports.EstadoUsuarioPort;
import upiicsa.dev.ServicioOptometria.repository.SujetoRepository;

@Service
public class CambiarEstadoAsesorService implements CambiarEstadoAsesorUseCase {

    private final EstadoUsuarioPort estadoUsuarioPort;
    private final SujetoRepository sujetoRepository;

    public CambiarEstadoAsesorService(EstadoUsuarioPort estadoUsuarioPort, SujetoRepository sujetoRepository) {
        this.estadoUsuarioPort = estadoUsuarioPort;
        this.sujetoRepository = sujetoRepository;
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

        // Validar que el sujeto existe
        boolean sujetoExiste = sujetoRepository.existsById(idSujeto);
        if (!sujetoExiste) {
            throw new RuntimeException("El sujeto con ID " + idSujeto + " no existe.");
        }

        return estadoUsuarioPort.upsertEstado(idSujeto, estado);
    }
}