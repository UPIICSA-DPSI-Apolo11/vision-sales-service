package upiicsa.dev.serviciovendedor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExamenResumenDTO {
    
    @JsonProperty("id_examen")
    private Long idExamen;
    
    @JsonProperty("id_paciente")
    private Long idPaciente;
    
    @JsonProperty("tipo_examen")
    private String tipoExamen;
    
    @JsonProperty("fecha")
    private LocalDateTime fecha;
    
    // Lo que el optometrista recomienda (read-only)
    @JsonProperty("resultados")
    private Map<String, Object> resultados;
    
    // LO MÁS IMPORTANTE: Especificaciones para fabricar lentes
    @JsonProperty("especificaciones_lentes")
    private Map<String, Object> especificacionesLentes;
    
    @JsonProperty("optometrista_asignado")
    private String optometristaAsignado;
    
    @JsonProperty("fecha_creacion")
    private LocalDateTime fechaCreacion;
}
