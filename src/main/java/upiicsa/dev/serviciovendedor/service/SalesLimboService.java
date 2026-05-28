package upiicsa.dev.serviciovendedor.service;

import java.util.Map;

public interface SalesLimboService {
    
    /**
     * Obtener lista de asesores de ventas disponibles
     */
    Map<String, Object> obtenerAsesoresDisponibles();
    
    /**
     * Asignar asesor a paciente
     */
    Map<String, Object> asignarAsesor(Map<String, Object> request);
    
    /**
     * Obtener datos del examen del paciente (read-only)
     */
    Map<String, Object> obtenerExamenPaciente(Long idPaciente);
    
    /**
     * Actualizar estado de asesor
     */
    void actualizarEstadoAsesor(Long idAsesor, String estado);
}
