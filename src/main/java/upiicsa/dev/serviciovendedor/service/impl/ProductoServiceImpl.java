package upiicsa.dev.serviciovendedor.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.serviciovendedor.dto.ProductoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.ProductoResponseDTO;
import upiicsa.dev.serviciovendedor.entity.Producto;
import upiicsa.dev.serviciovendedor.repository.ProductoRepository;
import upiicsa.dev.serviciovendedor.repository.EstadoCatalogoRepository;
import upiicsa.dev.serviciovendedor.service.ProductoService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductoServiceImpl implements ProductoService {
    private final ProductoRepository productoRepository;
    private final EstadoCatalogoRepository estadoCatalogoRepository;

    @Override
    public ProductoResponseDTO crear(ProductoRequestDTO request) {
        Producto producto = Producto.builder()
                .codigoFolio(request.getCodigoFolio())
                .nombreModelo(request.getNombreModelo())
                .marca(request.getMarca())
                .categoria(request.getCategoria())
                .precioCosto(request.getPrecioCosto())
                .precioVenta(request.getPrecioVenta())
                .descripcion(request.getDescripcion())
                .creadoPor("SYSTEM")
                .fechaCreacion(LocalDateTime.now())
                .build();

        if (request.getIdEstatus() != null) {
            producto.setEstado(estadoCatalogoRepository.findById(request.getIdEstatus()).orElse(null));
        }

        Producto saved = productoRepository.save(producto);
        return mapToResponseDTO(saved);
    }

    @Override
    public ProductoResponseDTO obtenerPorId(Integer id) {
        return productoRepository.findById(id)
                .map(this::mapToResponseDTO)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public List<ProductoResponseDTO> obtenerTodos() {
        return productoRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProductoResponseDTO actualizar(Integer id, ProductoRequestDTO request) {
        Producto producto = productoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

        producto.setNombreModelo(request.getNombreModelo());
        producto.setMarca(request.getMarca());
        producto.setCategoria(request.getCategoria());
        producto.setPrecioCosto(request.getPrecioCosto());
        producto.setPrecioVenta(request.getPrecioVenta());
        producto.setDescripcion(request.getDescripcion());
        producto.setModificadoPor("SYSTEM");
        producto.setFechaModificacion(LocalDateTime.now());

        Producto updated = productoRepository.save(producto);
        return mapToResponseDTO(updated);
    }

    @Override
    public void eliminar(Integer id) {
        productoRepository.deleteById(id);
    }

    @Override
    public List<ProductoResponseDTO> obtenerPorCategoria(String categoria) {
        return productoRepository.findByCategoria(categoria).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private ProductoResponseDTO mapToResponseDTO(Producto producto) {
        return ProductoResponseDTO.builder()
                .idProducto(producto.getIdProducto())
                .codigoFolio(producto.getCodigoFolio())
                .nombreModelo(producto.getNombreModelo())
                .marca(producto.getMarca())
                .categoria(producto.getCategoria())
                .precioCosto(producto.getPrecioCosto())
                .precioVenta(producto.getPrecioVenta())
                .descripcion(producto.getDescripcion())
                .idEstatus(producto.getEstado() != null ? producto.getEstado().getIdEstatus() : null)
                .build();
    }
}
