package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.PagoTransaccion;

import java.util.List;

@Repository
public interface PagoTransaccionRepository extends JpaRepository<PagoTransaccion, Integer> {
    List<PagoTransaccion> findByVentaIdVenta(Integer idVenta);
}
