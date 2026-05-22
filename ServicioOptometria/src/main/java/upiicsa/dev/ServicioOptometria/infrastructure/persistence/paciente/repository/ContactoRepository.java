package upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.entity.ContactoEntity;

import java.util.Optional;

@Repository
public interface ContactoRepository extends JpaRepository<ContactoEntity, Integer> {

    Optional<ContactoEntity> findByCorreo(String correo);

    Optional<ContactoEntity> findByTelefonoCelular(String telefonoCelular);

    Optional<ContactoEntity> findBySujeto_IdSujeto(Integer idSujeto);
}