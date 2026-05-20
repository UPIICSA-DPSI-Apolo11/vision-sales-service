package upiicsa.dev.ServicioOptometria.repository;

import upiicsa.dev.ServicioOptometria.domain.Contacto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ContactoRepository extends JpaRepository<Contacto, Integer> {

    Optional<Contacto> findByCorreo(String correo);

    Optional<Contacto> findByTelefonoCelular(String telefonoCelular);
}