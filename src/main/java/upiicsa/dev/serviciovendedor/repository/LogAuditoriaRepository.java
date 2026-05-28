package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.LogAuditoria;

import java.util.List;

@Repository
public interface LogAuditoriaRepository extends JpaRepository<LogAuditoria, Integer> {
    List<LogAuditoria> findBySujetoIdSujeto(Integer idSujeto);
    List<LogAuditoria> findByTablaAfectada(String tablaAfectada);
}
