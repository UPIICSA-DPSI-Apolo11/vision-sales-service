package upiicsa.dev.serviciovendedor.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import upiicsa.dev.serviciovendedor.dto.VentaRequestDTO;
import upiicsa.dev.serviciovendedor.dto.VentaResponseDTO;
import upiicsa.dev.serviciovendedor.service.VentaService;

import java.util.List;

@RestController
@RequestMapping("/ventas")
@RequiredArgsConstructor
@Tag(name = "Ventas", description = "Operaciones para gestionar ventas")
public class VentaController {
    private final VentaService ventaService;

    @PostMapping
    @Operation(summary = "Crear nueva venta", description = "Registra una nueva venta en el sistema")
    @ApiResponse(responseCode = "201", description = "Venta creada exitosamente")
    public ResponseEntity<VentaResponseDTO> crear(@RequestBody VentaRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ventaService.crear(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener venta por ID", description = "Recupera una venta específica")
    @ApiResponse(responseCode = "200", description = "Venta encontrada")
    public ResponseEntity<VentaResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(ventaService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Obtener todas las ventas", description = "Recupera la lista completa de ventas")
    @ApiResponse(responseCode = "200", description = "Lista de ventas")
    public ResponseEntity<List<VentaResponseDTO>> obtenerTodas() {
        return ResponseEntity.ok(ventaService.obtenerTodas());
    }

    @GetMapping("/paciente/{idPaciente}")
    @Operation(summary = "Ventas por paciente", description = "Obtiene todas las ventas de un paciente")
    public ResponseEntity<List<VentaResponseDTO>> obtenerPorPaciente(@PathVariable Integer idPaciente) {
        return ResponseEntity.ok(ventaService.obtenerPorPaciente(idPaciente));
    }

    @GetMapping("/asesor/{idAsesor}")
    @Operation(summary = "Ventas por asesor", description = "Obtiene todas las ventas realizadas por un asesor")
    public ResponseEntity<List<VentaResponseDTO>> obtenerPorAsesor(@PathVariable Integer idAsesor) {
        return ResponseEntity.ok(ventaService.obtenerPorAsesor(idAsesor));
    }

    @GetMapping("/estado/{estadoPago}")
    @Operation(summary = "Ventas por estado de pago", description = "Obtiene ventas filtradas por estado de pago")
    public ResponseEntity<List<VentaResponseDTO>> obtenerPorEstadoPago(@PathVariable String estadoPago) {
        return ResponseEntity.ok(ventaService.obtenerPorEstadoPago(estadoPago));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar venta", description = "Actualiza los datos de una venta existente")
    @ApiResponse(responseCode = "200", description = "Venta actualizada")
    public ResponseEntity<VentaResponseDTO> actualizar(@PathVariable Integer id, @RequestBody VentaRequestDTO request) {
        return ResponseEntity.ok(ventaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar venta", description = "Elimina una venta del sistema")
    @ApiResponse(responseCode = "204", description = "Venta eliminada")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        ventaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
