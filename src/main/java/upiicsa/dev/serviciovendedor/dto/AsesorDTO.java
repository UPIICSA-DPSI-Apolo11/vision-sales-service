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
public class AsesorDTO {
    
    @JsonProperty("id_sujeto")
    private Long idSujeto;
    
    @JsonProperty("nombre")
    private String nombre;
    
    @JsonProperty("apellido_paterno")
    private String apellidoPaterno;
    
    @JsonProperty("apellido_materno")
    private String apellidoMaterno;
    
    @JsonProperty("estado")
    private String estado;
}
