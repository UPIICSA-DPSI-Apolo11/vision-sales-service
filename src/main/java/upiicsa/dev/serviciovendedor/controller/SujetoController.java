package upiicsa.dev.serviciovendedor.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import upiicsa.dev.serviciovendedor.dto.SujetoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.SujetoResponseDTO;
import upiicsa.dev.serviciovendedor.service.SujetoService;

import java.util.List;

@RestController
@RequestMapping("/sujetos")
@RequiredArgsConstructor
@Tag(name = "Sujetos", description = "Operaciones para gestionar sujetos del sistema")
public class SujetoController {
    private final SujetoService sujetoService;

    @PostMapping
    @Operation(summary = "Crear nuevo sujeto", description = "Crea un nuevo registro de sujeto en el sistema")
    @ApiResponse(responseCode = "201", description = "Sujeto creado exitosamente")
    public ResponseEntity<SujetoResponseDTO> crear(@RequestBody SujetoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(sujetoService.crear(request));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener sujeto por ID", description = "Recupera un sujeto específico por su identificador")
    @ApiResponse(responseCode = "200", description = "Sujeto encontrado")
    public ResponseEntity<SujetoResponseDTO> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(sujetoService.obtenerPorId(id));
    }

    @GetMapping
    @Operation(summary = "Obtener todos los sujetos", description = "Recupera la lista completa de sujetos")
    @ApiResponse(responseCode = "200", description = "Lista de sujetos")
    public ResponseEntity<List<SujetoResponseDTO>> obtenerTodos() {
        return ResponseEntity.ok(sujetoService.obtenerTodos());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar sujeto", description = "Actualiza los datos de un sujeto existente")
    @ApiResponse(responseCode = "200", description = "Sujeto actualizado")
    public ResponseEntity<SujetoResponseDTO> actualizar(@PathVariable Integer id, @RequestBody SujetoRequestDTO request) {
        return ResponseEntity.ok(sujetoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar sujeto", description = "Elimina un sujeto del sistema")
    @ApiResponse(responseCode = "204", description = "Sujeto eliminado")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        sujetoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
