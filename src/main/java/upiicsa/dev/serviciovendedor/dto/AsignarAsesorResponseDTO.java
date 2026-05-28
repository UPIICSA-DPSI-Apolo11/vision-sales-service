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
public class AsignarAsesorResponseDTO {
    
    @JsonProperty("exito")
    private Boolean exito;
    
    @JsonProperty("id_asesor")
    private Long idAsesor;
    
    @JsonProperty("nombre_asesor")
    private String nombreAsesor;
    
    @JsonProperty("apellido_asesor")
    private String apellidoAsesor;
    
    @JsonProperty("mensaje")
    private String mensaje;
}
