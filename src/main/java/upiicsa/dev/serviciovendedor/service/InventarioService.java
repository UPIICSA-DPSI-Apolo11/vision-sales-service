package upiicsa.dev.serviciovendedor.service;

import upiicsa.dev.serviciovendedor.dto.InventarioRequestDTO;
import upiicsa.dev.serviciovendedor.dto.InventarioResponseDTO;
import java.util.List;

public interface InventarioService {
    InventarioResponseDTO crear(InventarioRequestDTO request);
    InventarioResponseDTO obtenerPorId(Integer id);
    List<InventarioResponseDTO> obtenerTodos();
    InventarioResponseDTO actualizar(Integer id, InventarioRequestDTO request);
    void eliminar(Integer id);
    InventarioResponseDTO obtenerPorProducto(Integer idProducto);
    List<InventarioResponseDTO> obtenerBajoStock();
}
