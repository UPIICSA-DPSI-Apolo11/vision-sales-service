package upiicsa.dev.ServicioOptometria.application.pacientes;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import upiicsa.dev.ServicioOptometria.api.pacientes.dto.PacienteResponseDTO;
import upiicsa.dev.ServicioOptometria.domain.Contacto;
import upiicsa.dev.ServicioOptometria.domain.Sujeto;
import upiicsa.dev.ServicioOptometria.domain.port.PacientePersistencePort;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ConsultarPacienteService implements ConsultarPacienteUseCase {

    private final PacientePersistencePort pacientePersistencePort;

    public ConsultarPacienteService(PacientePersistencePort pacientePersistencePort) {
        this.pacientePersistencePort = pacientePersistencePort;
    }

    @Override
    public Optional<PacienteResponseDTO> obtenerPorId(Integer idSujeto, boolean isAsesor) {
        Optional<Sujeto> sujetoOpt = pacientePersistencePort.findSujetoById(idSujeto);
        if (sujetoOpt.isEmpty()) return Optional.empty();

        Sujeto sujeto = sujetoOpt.get();
        Contacto contacto = pacientePersistencePort.findContactoBySujetoId(idSujeto).orElse(null);

        PacienteResponseDTO dto = mapToDto(sujeto, contacto);

        // enforce RBAC: if asesor, hide sensitive fields (diagnosis not present here)
        if (isAsesor) {
            // nothing extra for now; ensure no sensitive fields are set
        }

        pacientePersistencePort.findLatestEstadoPedidoByPacienteId(idSujeto).ifPresent(dto::setEstadoPedido);

        return Optional.of(dto);
    }

    @Override
    public Optional<PacienteResponseDTO> obtenerPorCurp(String curp, boolean isAsesor) {
        Optional<Sujeto> sujetoOpt = pacientePersistencePort.findSujetoByCurp(curp);
        if (sujetoOpt.isEmpty()) return Optional.empty();
        Sujeto sujeto = sujetoOpt.get();
        Contacto contacto = pacientePersistencePort.findContactoBySujetoId(sujeto.getIdSujeto()).orElse(null);
        PacienteResponseDTO dto = mapToDto(sujeto, contacto);
        pacientePersistencePort.findLatestEstadoPedidoByPacienteId(sujeto.getIdSujeto()).ifPresent(dto::setEstadoPedido);
        return Optional.of(dto);
    }

    @Override
    public Page<PacienteResponseDTO> buscar(String query, int page, int size, boolean isAsesor) {
        PageRequest pageable = PageRequest.of(page, size);
        Page<Sujeto> sujetos = pacientePersistencePort.searchSujetosByQuery(query, pageable);

        List<PacienteResponseDTO> dtos = sujetos.stream().map(sujeto -> {
            Contacto contacto = pacientePersistencePort.findContactoBySujetoId(sujeto.getIdSujeto()).orElse(null);
            PacienteResponseDTO dto = mapToDto(sujeto, contacto);
            pacientePersistencePort.findLatestEstadoPedidoByPacienteId(sujeto.getIdSujeto()).ifPresent(dto::setEstadoPedido);
            return dto;
        }).collect(Collectors.toList());

        if (isAsesor) {
            // advisor RBAC could further strip fields here if needed
        }

        return new PageImpl<>(dtos, pageable, sujetos.getTotalElements());
    }

    private PacienteResponseDTO mapToDto(Sujeto sujeto, Contacto contacto) {
        PacienteResponseDTO dto = new PacienteResponseDTO();
        dto.setIdSujeto(sujeto.getIdSujeto());
        dto.setNombre(sujeto.getNombre());
        dto.setApellidoPaterno(sujeto.getApellidoPaterno());
        dto.setApellidoMaterno(sujeto.getApellidoMaterno());
        dto.setCurp(sujeto.getCurp());
        dto.setFechaNacimiento(sujeto.getFechaNacimiento());
        dto.setGenero(sujeto.getGenero() != null ? String.valueOf(sujeto.getGenero()) : null);
        dto.setIdEstatus(sujeto.getIdEstatus());
        if (contacto != null) {
            dto.setCorreo(contacto.getCorreo());
            dto.setTelefonoCelular(contacto.getTelefonoCelular());
        }
        // estatusClinicoGeneral left null for now — could be derived from Examen/Resultados
        return dto;
    }
}
