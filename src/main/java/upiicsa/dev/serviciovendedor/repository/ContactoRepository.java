package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.Contacto;

import java.util.List;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Integer> {
    List<Contacto> findBySujetoIdSujeto(Integer idSujeto);
}
