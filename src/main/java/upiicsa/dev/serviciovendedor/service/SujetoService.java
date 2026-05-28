package upiicsa.dev.serviciovendedor.service;

import upiicsa.dev.serviciovendedor.dto.SujetoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.SujetoResponseDTO;
import upiicsa.dev.serviciovendedor.entity.Sujeto;
import java.util.List;
import java.util.Optional;

public interface SujetoService {
    SujetoResponseDTO crear(SujetoRequestDTO request);
    SujetoResponseDTO obtenerPorId(Integer id);
    List<SujetoResponseDTO> obtenerTodos();
    SujetoResponseDTO actualizar(Integer id, SujetoRequestDTO request);
    void eliminar(Integer id);
    Optional<Sujeto> obtenerPorCurp(String curp);
}
