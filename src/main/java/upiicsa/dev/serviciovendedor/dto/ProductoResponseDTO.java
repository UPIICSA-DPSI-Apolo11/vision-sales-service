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
public class ProductoResponseDTO {
    @JsonProperty("id_producto")
    private Integer idProducto;

    @JsonProperty("codigo_folio")
    private String codigoFolio;

    @JsonProperty("nombre_modelo")
    private String nombreModelo;

    @JsonProperty("marca")
    private String marca;

    @JsonProperty("categoria")
    private String categoria;

    @JsonProperty("precio_costo")
    private Double precioCosto;

    @JsonProperty("precio_venta")
    private Double precioVenta;

    @JsonProperty("descripcion")
    private String descripcion;

    @JsonProperty("id_estatus")
    private Integer idEstatus;
}
