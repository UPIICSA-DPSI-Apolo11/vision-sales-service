package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.EstadoUsuario;

import java.util.Optional;

@Repository
public interface EstadoUsuarioRepository extends JpaRepository<EstadoUsuario, Integer> {
    Optional<EstadoUsuario> findBySujetoIdSujeto(Integer idSujeto);
}
