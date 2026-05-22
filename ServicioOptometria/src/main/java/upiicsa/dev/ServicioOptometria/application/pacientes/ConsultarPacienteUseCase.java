package upiicsa.dev.ServicioOptometria.application.pacientes;

import org.springframework.data.domain.Page;
import upiicsa.dev.ServicioOptometria.api.pacientes.dto.PacienteResponseDTO;

import java.util.Optional;

public interface ConsultarPacienteUseCase {

    Optional<PacienteResponseDTO> obtenerPorId(Integer idSujeto, boolean isAsesor);

    Page<PacienteResponseDTO> buscar(String query, int page, int size, boolean isAsesor);

    Optional<PacienteResponseDTO> obtenerPorCurp(String curp, boolean isAsesor);
}
