package upiicsa.dev.serviciovendedor.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.serviciovendedor.dto.InventarioRequestDTO;
import upiicsa.dev.serviciovendedor.dto.InventarioResponseDTO;
import upiicsa.dev.serviciovendedor.entity.Inventario;
import upiicsa.dev.serviciovendedor.repository.InventarioRepository;
import upiicsa.dev.serviciovendedor.repository.ProductoRepository;
import upiicsa.dev.serviciovendedor.repository.EstadoCatalogoRepository;
import upiicsa.dev.serviciovendedor.service.InventarioService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventarioServiceImpl implements InventarioService {
    private final InventarioRepository inventarioRepository;
    private final ProductoRepository productoRepository;
    private final EstadoCatalogoRepository estadoCatalogoRepository;

    @Override
    public InventarioResponseDTO crear(InventarioRequestDTO request) {
        Inventario inventario = Inventario.builder()
                .producto(productoRepository.findById(request.getIdProducto())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado")))
                .stockActual(request.getStockActual())
                .stockMinimo(request.getStockMinimo())
                .ubicacion(request.getUbicacion())
                .creadoPor("SYSTEM")
                .fechaCreacion(LocalDateTime.now())
                .build();

        if (request.getIdEstatus() != null) {
            inventario.setEstado(estadoCatalogoRepository.findById(request.getIdEstatus()).orElse(null));
        }

        Inventario saved = inventarioRepository.save(inventario);
        return mapToResponseDTO(saved);
    }

    @Override
    public InventarioResponseDTO obtenerPorId(Integer id) {
        return inventarioRepository.findById(id)
                .map(this::mapToResponseDTO)
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
    }

    @Override
    public List<InventarioResponseDTO> obtenerTodos() {
        return inventarioRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public InventarioResponseDTO actualizar(Integer id, InventarioRequestDTO request) {
        Inventario inventario = inventarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));

        inventario.setStockActual(request.getStockActual());
        inventario.setStockMinimo(request.getStockMinimo());
        inventario.setUbicacion(request.getUbicacion());
        inventario.setModificadoPor("SYSTEM");
        inventario.setFechaModificacion(LocalDateTime.now());

        Inventario updated = inventarioRepository.save(inventario);
        return mapToResponseDTO(updated);
    }

    @Override
    public void eliminar(Integer id) {
        inventarioRepository.deleteById(id);
    }

    @Override
    public InventarioResponseDTO obtenerPorProducto(Integer idProducto) {
        return inventarioRepository.findByProductoIdProducto(idProducto)
                .map(this::mapToResponseDTO)
                .orElseThrow(() -> new RuntimeException("Inventario no encontrado"));
    }

    @Override
    public List<InventarioResponseDTO> obtenerBajoStock() {
        return inventarioRepository.findByStockActualLessThan(1000).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private InventarioResponseDTO mapToResponseDTO(Inventario inventario) {
        return InventarioResponseDTO.builder()
                .idInventario(inventario.getIdInventario())
                .idProducto(inventario.getProducto().getIdProducto())
                .stockActual(inventario.getStockActual())
                .stockMinimo(inventario.getStockMinimo())
                .ubicacion(inventario.getUbicacion())
                .idEstatus(inventario.getEstado() != null ? inventario.getEstado().getIdEstatus() : null)
                .build();
    }
}
