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
public class OrdenTrabajoResponseDTO {
    @JsonProperty("id_orden")
    private Integer idOrden;

    @JsonProperty("id_venta")
    private Integer idVenta;

    @JsonProperty("id_examen")
    private Integer idExamen;

    @JsonProperty("id_tecnico")
    private Integer idTecnico;

    @JsonProperty("estado_taller")
    private String estadoTaller;

    @JsonProperty("prioridad")
    private Integer prioridad;

    @JsonProperty("fecha_inicio")
    private String fechaInicio;

    @JsonProperty("fecha_termino")
    private String fechaTermino;

    @JsonProperty("fecha_entrega")
    private String fechaEntrega;

    @JsonProperty("comentarios")
    private String comentarios;

    @JsonProperty("fecha_creacion")
    private String fechaCreacion;
}
