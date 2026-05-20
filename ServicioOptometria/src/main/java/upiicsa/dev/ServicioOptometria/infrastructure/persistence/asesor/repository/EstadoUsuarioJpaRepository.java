package upiicsa.dev.ServicioOptometria.infrastructure.persistence.asesor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.asesor.entity.EstadoUsuarioEntity;

import java.util.Optional;

public interface EstadoUsuarioJpaRepository extends JpaRepository<EstadoUsuarioEntity, Integer> {
    Optional<EstadoUsuarioEntity> findByIdSujeto(Integer idSujeto);
}