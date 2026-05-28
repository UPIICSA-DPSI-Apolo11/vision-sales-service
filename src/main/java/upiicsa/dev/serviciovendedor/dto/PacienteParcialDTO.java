package upiicsa.dev.serviciovendedor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PacienteParcialDTO {
    
    @JsonProperty("id_paciente")
    private Long idPaciente;
    
    @JsonProperty("nombre_paciente")
    private String nombrePaciente;
    
    @JsonProperty("apellido_paterno")
    private String apellidoPaterno;
    
    @JsonProperty("apellido_materno")
    private String apellidoMaterno;
    
    // Recomendaciones del optometrista
    @JsonProperty("recomendaciones_optometrista")
    private Map<String, Object> recomendacionesOptometrista;
    
    // Especificaciones técnicas para fabricar lentes
    @JsonProperty("especificaciones_lentes")
    private Map<String, Object> especificacionesLentes;
    
    // Estado
    @JsonProperty("estado_asignacion")
    private String estadoAsignacion;
    
    @JsonProperty("nombre_optometrista_asignado")
    private String nombreOptometristaAsignado;
}
