package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.EstadoCatalogo;

import java.util.Optional;

@Repository
public interface EstadoCatalogoRepository extends JpaRepository<EstadoCatalogo, Integer> {
    Optional<EstadoCatalogo> findByNombre(String nombre);
    Optional<EstadoCatalogo> findByModulo(String modulo);
}
