package upiicsa.dev.serviciovendedor.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import upiicsa.dev.serviciovendedor.dto.InventarioRequestDTO;
import upiicsa.dev.serviciovendedor.dto.InventarioResponseDTO;
import upiicsa.dev.serviciovendedor.service.InventarioService;

import java.util.List;

@RestController
@RequestMapping("/inventario")
@RequiredArgsConstructor
@Tag(name = "Inventario", description = "Operaciones para gestionar el inventario")
public class InventarioController {
    private final InventarioService inventarioService;

    @PostMapping
    @Operation(summary = "Crear registro de inventario", description = "Crea un nuevo registro de inventario para un producto")
    @ApiResponse(responseCode = "201", description = "Registro creado exitosamente")
    public ResponseEntity<InventarioResponseDTO> crear(@RequestBody InventarioRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(inventarioService.crear(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener inventario por ID", description = "Recupera un registro de inventario específico")
    @ApiResponse(responseCode = "200", description = "Registro encontrado")
    public ResponseEntity<InventarioResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(inventarioService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Obtener todo el inventario", description = "Recupera la lista completa de registros de inventario")
    @ApiResponse(responseCode = "200", description = "Lista de inventario")
    public ResponseEntity<List<InventarioResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(inventarioService.obtenerTodos());
    }

    @GetMapping("/producto/{idProducto}")
    @Operation(summary = "Inventario por producto", description = "Obtiene el registro de inventario de un producto específico")
    public ResponseEntity<InventarioResponseDTO> obtenerPorProducto(@PathVariable Integer idProducto) {
        return ResponseEntity.ok(inventarioService.obtenerPorProducto(idProducto));
    }

    @GetMapping("/bajo-stock")
    @Operation(summary = "Productos con bajo stock", description = "Obtiene productos con stock por debajo del mínimo")
    public ResponseEntity<List<InventarioResponseDTO>> obtenerBajoStock() {
        return ResponseEntity.ok(inventarioService.obtenerBajoStock());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar inventario", description = "Actualiza los datos de un registro de inventario")
    @ApiResponse(responseCode = "200", description = "Registro actualizado")
    public ResponseEntity<InventarioResponseDTO> actualizar(@PathVariable Integer id, @RequestBody InventarioRequestDTO request) {
        return ResponseEntity.ok(inventarioService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar registro de inventario", description = "Elimina un registro de inventario")
    @ApiResponse(responseCode = "204", description = "Registro eliminado")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        inventarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
