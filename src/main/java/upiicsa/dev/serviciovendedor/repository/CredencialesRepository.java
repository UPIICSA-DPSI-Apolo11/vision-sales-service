package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.Credenciales;

import java.util.Optional;

@Repository
public interface CredencialesRepository extends JpaRepository<Credenciales, Integer> {
    Optional<Credenciales> findByUsername(String username);
    Optional<Credenciales> findBySujetoIdSujeto(Integer idSujeto);
}
