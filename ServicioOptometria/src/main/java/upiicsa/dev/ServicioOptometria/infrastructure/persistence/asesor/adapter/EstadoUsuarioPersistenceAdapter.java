package upiicsa.dev.ServicioOptometria.infrastructure.persistence.asesor.adapter;

import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoAsesor;
import upiicsa.dev.ServicioOptometria.domain.asesor.EstadoUsuario;
import upiicsa.dev.ServicioOptometria.domain.asesor.ports.EstadoUsuarioPort;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.asesor.entity.EstadoUsuarioEntity;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.asesor.repository.EstadoUsuarioJpaRepository;

import java.time.LocalDateTime;

@Component
public class EstadoUsuarioPersistenceAdapter implements EstadoUsuarioPort {

    private final EstadoUsuarioJpaRepository repository;

    public EstadoUsuarioPersistenceAdapter(EstadoUsuarioJpaRepository repository) {
        this.repository = repository;
    }

    @Override
    public EstadoUsuario upsertEstado(Integer idSujeto, EstadoAsesor estado) {
        EstadoUsuarioEntity entity = repository.findByIdSujeto(idSujeto)
                .orElseGet(() -> {
                    EstadoUsuarioEntity nuevo = new EstadoUsuarioEntity();
                    nuevo.setIdSujeto(idSujeto);
                    return nuevo;
                });

        entity.setEstado(estado.name());
        entity.setFechaActualizacion(LocalDateTime.now());

        EstadoUsuarioEntity guardado = repository.save(entity);

        return new EstadoUsuario(
                guardado.getIdEstadoUsuario(),
                guardado.getIdSujeto(),
                EstadoAsesor.valueOf(guardado.getEstado()),
                guardado.getFechaActualizacion()
        );
    }
}