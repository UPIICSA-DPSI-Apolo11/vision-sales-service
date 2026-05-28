package upiicsa.dev.serviciovendedor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AsignarAsesorRequestDTO {
    
    @JsonProperty("id_paciente")
    private Long idPaciente;
    
    @JsonProperty("nombre_paciente")
    private String nombrePaciente;
    
    @JsonProperty("apellido_paciente")
    private String apellidoPaciente;
    
    @JsonProperty("curp_paciente")
    private String curpPaciente;
    
    @JsonProperty("genero")
    private String genero;
    
    @JsonProperty("fecha_asignacion")
    private String fechaAsignacion;
    
    @JsonProperty("motivo")
    private String motivo;
    
    @JsonProperty("creado_por")
    private String creadoPor;
}
