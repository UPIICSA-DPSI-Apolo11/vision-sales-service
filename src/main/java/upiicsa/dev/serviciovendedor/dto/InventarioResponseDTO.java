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
public class InventarioResponseDTO {
    @JsonProperty("id_inventario")
    private Integer idInventario;

    @JsonProperty("id_producto")
    private Integer idProducto;

    @JsonProperty("stock_actual")
    private Integer stockActual;

    @JsonProperty("stock_minimo")
    private Integer stockMinimo;

    @JsonProperty("ubicacion")
    private String ubicacion;

    @JsonProperty("id_estatus")
    private Integer idEstatus;
}
