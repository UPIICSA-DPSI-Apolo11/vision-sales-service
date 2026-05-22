package upiicsa.dev.ServicioOptometria.domain.port;

import upiicsa.dev.ServicioOptometria.domain.Contacto;
import upiicsa.dev.ServicioOptometria.domain.Sujeto;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

public interface PacientePersistencePort {

    Optional<Sujeto> findSujetoByCurp(String curp);

    Optional<Contacto> findContactoByCorreo(String correo);

    Optional<Contacto> findContactoByTelefonoCelular(String telefonoCelular);

    Sujeto saveSujeto(Sujeto sujeto);

    Contacto saveContacto(Contacto contacto);

    boolean existsSujetoById(Integer idSujeto);

    Optional<Sujeto> findSujetoById(Integer idSujeto);

    Page<Sujeto> searchSujetosByQuery(String query, Pageable pageable);

    Optional<String> findLatestEstadoPedidoByPacienteId(Integer pacienteId);
    Optional<Contacto> findContactoBySujetoId(Integer idSujeto);
}