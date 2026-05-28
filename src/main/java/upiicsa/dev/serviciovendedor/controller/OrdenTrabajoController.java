package upiicsa.dev.serviciovendedor.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import upiicsa.dev.serviciovendedor.dto.OrdenTrabajoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.OrdenTrabajoResponseDTO;
import upiicsa.dev.serviciovendedor.service.OrdenTrabajoService;

import java.util.List;

@RestController
@RequestMapping("/ordenes-trabajo")
@RequiredArgsConstructor
@Tag(name = "Órdenes de Trabajo", description = "Operaciones para gestionar órdenes de trabajo del taller")
public class OrdenTrabajoController {
    private final OrdenTrabajoService ordenTrabajoService;

    @PostMapping
    @Operation(summary = "Crear nueva orden de trabajo", description = "Crea una nueva orden de trabajo - Estado inicial: PENDIENTE")
    @ApiResponse(responseCode = "201", description = "Orden creada exitosamente")
    public ResponseEntity<OrdenTrabajoResponseDTO> crear(@RequestBody OrdenTrabajoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ordenTrabajoService.crear(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener orden de trabajo por ID", description = "Recupera una orden de trabajo específica")
    @ApiResponse(responseCode = "200", description = "Orden encontrada")
    public ResponseEntity<OrdenTrabajoResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(ordenTrabajoService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Obtener todas las órdenes", description = "Recupera la lista completa de órdenes de trabajo")
    @ApiResponse(responseCode = "200", description = "Lista de órdenes")
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerTodas() {
        return ResponseEntity.ok(ordenTrabajoService.obtenerTodas());
    }

    @GetMapping("/estado/{estado}")
    @Operation(summary = "Órdenes por estado", description = "Obtiene órdenes filtradas por estado del taller")
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerPorEstado(@PathVariable String estado) {
        return ResponseEntity.ok(ordenTrabajoService.obtenerPorEstado(estado));
    }

    @GetMapping("/venta/{idVenta}")
    @Operation(summary = "Órdenes por venta", description = "Obtiene todas las órdenes de trabajo de una venta")
    public ResponseEntity<List<OrdenTrabajoResponseDTO>> obtenerPorVenta(@PathVariable Integer idVenta) {
        return ResponseEntity.ok(ordenTrabajoService.obtenerPorVenta(idVenta));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar orden de trabajo", description = "Actualiza los datos de una orden existente")
    @ApiResponse(responseCode = "200", description = "Orden actualizada")
    public ResponseEntity<OrdenTrabajoResponseDTO> actualizar(@PathVariable Integer id, @RequestBody OrdenTrabajoRequestDTO request) {
        return ResponseEntity.ok(ordenTrabajoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar orden de trabajo", description = "Elimina una orden de trabajo")
    @ApiResponse(responseCode = "204", description = "Orden eliminada")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        ordenTrabajoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
