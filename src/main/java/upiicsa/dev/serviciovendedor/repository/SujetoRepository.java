package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.Sujeto;

import java.util.Optional;

@Repository
public interface SujetoRepository extends JpaRepository<Sujeto, Integer> {
    Optional<Sujeto> findByCurp(String curp);
    Optional<Sujeto> findByNombreAndApellidoPaterno(String nombre, String apellidoPaterno);
}
