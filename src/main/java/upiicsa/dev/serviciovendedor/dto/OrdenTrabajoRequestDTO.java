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
public class OrdenTrabajoRequestDTO {
    @JsonProperty("id_venta")
    private Integer idVenta;

    @JsonProperty("id_examen")
    private Integer idExamen;

    @JsonProperty("id_tecnico")
    private Integer idTecnico;

    @JsonProperty("prioridad")
    private Integer prioridad;

    @JsonProperty("comentarios")
    private String comentarios;
}
