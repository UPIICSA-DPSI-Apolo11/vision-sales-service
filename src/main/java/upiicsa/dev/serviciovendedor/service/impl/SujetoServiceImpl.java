package upiicsa.dev.serviciovendedor.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.serviciovendedor.dto.SujetoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.SujetoResponseDTO;
import upiicsa.dev.serviciovendedor.entity.Sujeto;
import upiicsa.dev.serviciovendedor.repository.SujetoRepository;
import upiicsa.dev.serviciovendedor.repository.EstadoCatalogoRepository;
import upiicsa.dev.serviciovendedor.service.SujetoService;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SujetoServiceImpl implements SujetoService {
    private final SujetoRepository sujetoRepository;
    private final EstadoCatalogoRepository estadoCatalogoRepository;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE;

    @Override
    public SujetoResponseDTO crear(SujetoRequestDTO request) {
        Sujeto sujeto = Sujeto.builder()
                .nombre(request.getNombre())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .curp(request.getCurp())
                .fechaNacimiento(LocalDate.parse(request.getFechaNacimiento(), dateFormatter))
                .genero(request.getGenero())
                .creadoPor("SYSTEM")
                .fechaCreacion(LocalDateTime.now())
                .build();

        if (request.getIdEstatus() != null) {
            sujeto.setEstado(estadoCatalogoRepository.findById(request.getIdEstatus()).orElse(null));
        }

        Sujeto saved = sujetoRepository.save(sujeto);
        return mapToResponseDTO(saved);
    }

    @Override
    public SujetoResponseDTO obtenerPorId(Integer id) {
        return sujetoRepository.findById(id)
                .map(this::mapToResponseDTO)
                .orElseThrow(() -> new RuntimeException("Sujeto no encontrado"));
    }

    @Override
    public List<SujetoResponseDTO> obtenerTodos() {
        return sujetoRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public SujetoResponseDTO actualizar(Integer id, SujetoRequestDTO request) {
        Sujeto sujeto = sujetoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sujeto no encontrado"));

        sujeto.setNombre(request.getNombre());
        sujeto.setApellidoPaterno(request.getApellidoPaterno());
        sujeto.setApellidoMaterno(request.getApellidoMaterno());
        sujeto.setGenero(request.getGenero());
        sujeto.setModificadoPor("SYSTEM");
        sujeto.setFechaModificacion(LocalDateTime.now());

        Sujeto updated = sujetoRepository.save(sujeto);
        return mapToResponseDTO(updated);
    }

    @Override
    public void eliminar(Integer id) {
        sujetoRepository.deleteById(id);
    }

    @Override
    public Optional<Sujeto> obtenerPorCurp(String curp) {
        return sujetoRepository.findByCurp(curp);
    }

    private SujetoResponseDTO mapToResponseDTO(Sujeto sujeto) {
        return SujetoResponseDTO.builder()
                .idSujeto(sujeto.getIdSujeto())
                .nombre(sujeto.getNombre())
                .apellidoPaterno(sujeto.getApellidoPaterno())
                .apellidoMaterno(sujeto.getApellidoMaterno())
                .curp(sujeto.getCurp())
                .fechaNacimiento(sujeto.getFechaNacimiento() != null ? 
                    sujeto.getFechaNacimiento().format(dateFormatter) : null)
                .genero(sujeto.getGenero())
                .idEstatus(sujeto.getEstado() != null ? sujeto.getEstado().getIdEstatus() : null)
                .build();
    }
}
