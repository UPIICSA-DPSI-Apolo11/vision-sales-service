package upiicsa.dev.serviciovendedor.service;

import upiicsa.dev.serviciovendedor.dto.ProductoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.ProductoResponseDTO;
import java.util.List;

public interface ProductoService {
    ProductoResponseDTO crear(ProductoRequestDTO request);
    ProductoResponseDTO obtenerPorId(Integer id);
    List<ProductoResponseDTO> obtenerTodos();
    ProductoResponseDTO actualizar(Integer id, ProductoRequestDTO request);
    void eliminar(Integer id);
    List<ProductoResponseDTO> obtenerPorCategoria(String categoria);
}
