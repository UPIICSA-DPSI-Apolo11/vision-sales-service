package upiicsa.dev.ServicioOptometria.repository;

import upiicsa.dev.ServicioOptometria.domain.Sujeto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SujetoRepository extends JpaRepository<Sujeto, Integer> {

    Optional<Sujeto> findByCurp(String curp);
}