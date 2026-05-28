package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.MovimientoInventario;

import java.util.List;

@Repository
public interface MovimientoInventarioRepository extends JpaRepository<MovimientoInventario, Integer> {
    List<MovimientoInventario> findByInventarioIdInventario(Integer idInventario);
    List<MovimientoInventario> findBySujetoIdSujeto(Integer idSujeto);
}
