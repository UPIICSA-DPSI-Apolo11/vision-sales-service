package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.VentaEncabezado;

import java.util.List;

@Repository
public interface VentaEncabezadoRepository extends JpaRepository<VentaEncabezado, Integer> {
    List<VentaEncabezado> findBySujetoPacienteIdSujeto(Integer idSujeto);
    List<VentaEncabezado> findBySuetoAsesorIdSujeto(Integer idSujeto);
    List<VentaEncabezado> findByEstadoPago(String estadoPago);
    java.util.Optional<VentaEncabezado> findTopBySujetoPacienteIdSujetoOrderByFechaCreacionDesc(Integer idSujeto);
}
