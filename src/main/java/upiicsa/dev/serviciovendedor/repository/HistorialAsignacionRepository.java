package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.HistorialAsignacion;

@Repository
public interface HistorialAsignacionRepository extends JpaRepository<HistorialAsignacion, Integer> {
}
