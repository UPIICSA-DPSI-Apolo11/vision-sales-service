package upiicsa.dev.serviciovendedor.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import upiicsa.dev.serviciovendedor.service.SalesLimboService;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("")
public class SalesLimboController {

    private final SalesLimboService salesLimboService;

    public SalesLimboController(SalesLimboService salesLimboService) {
        this.salesLimboService = salesLimboService;
    }

    /**
     * Obtener lista de asesores disponibles
     */
    @GetMapping("/asesores-disponibles")
    public ResponseEntity<?> obtenerAsesoresDisponibles() {
        try {
            log.info("Endpoint: asesores-disponibles");
            return ResponseEntity.ok(salesLimboService.obtenerAsesoresDisponibles());
        } catch (Exception e) {
            log.error("Error en asesores-disponibles", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(crearErrorResponse("Error al obtener asesores disponibles"));
        }
    }

    /**
     * Asignar asesor a paciente
     */
    @PostMapping("/asignar-asesor")
    public ResponseEntity<?> asignarAsesor(@RequestBody Map<String, Object> request) {
        try {
            log.info("Endpoint: asignar-asesor - Paciente: {}", request.get("idPaciente"));
            return ResponseEntity.ok(salesLimboService.asignarAsesor(request));
        } catch (Exception e) {
            log.error("Error en asignar-asesor", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(crearErrorResponse("Error al asignar asesor"));
        }
    }

    /**
     * Obtener examen del paciente (read-only para mostrar recomendaciones del optometrista)
     */
    @GetMapping("/examen-paciente/{idPaciente}")
    public ResponseEntity<?> obtenerExamenPaciente(@PathVariable Long idPaciente) {
        try {
            log.info("Endpoint: examen-paciente - ID: {}", idPaciente);
            return ResponseEntity.ok(salesLimboService.obtenerExamenPaciente(idPaciente));
        } catch (Exception e) {
            log.error("Error en examen-paciente", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(crearErrorResponse("Error al obtener examen"));
        }
    }

    /**
     * Actualizar estado de asesor
     */
    @PostMapping("/actualizar-estado-asesor")
    public ResponseEntity<?> actualizarEstadoAsesor(@RequestBody Map<String, Object> request) {
        try {
            if (!(request.get("idAsesor") instanceof Number idAsesorNumero)) {
                return ResponseEntity.badRequest()
                    .body(crearErrorResponse("Campo idAsesor es requerido y debe ser numérico"));
            }
            Long idAsesor = idAsesorNumero.longValue();
            String estado = (String) request.get("estado");

            if (estado == null || estado.isBlank()) {
                return ResponseEntity.badRequest()
                    .body(crearErrorResponse("Campo estado es requerido"));
            }
            
            log.info("Endpoint: actualizar-estado-asesor - ID: {}, Estado: {}", 
                idAsesor, estado);
            
            salesLimboService.actualizarEstadoAsesor(idAsesor, estado);
            
            Map<String, Object> response = new HashMap<>();
            response.put("exito", true);
            response.put("mensaje", "Estado actualizado exitosamente");
            
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Error en actualizar-estado-asesor", e);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(crearErrorResponse("Error al actualizar estado"));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "UP");
        response.put("service", "vision-sales-service");
        response.put("module", "asesor-ventas");
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.ok(response);
    }

    private Map<String, Object> crearErrorResponse(String mensaje) {
        Map<String, Object> response = new HashMap<>();
        response.put("exito", false);
        response.put("mensaje", mensaje);
        return response;
    }
}
