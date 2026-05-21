package upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.entity.SujetoEntity;

import java.util.Optional;

@Repository
public interface SujetoRepository extends JpaRepository<SujetoEntity, Integer> {

    Optional<SujetoEntity> findByCurp(String curp);
}