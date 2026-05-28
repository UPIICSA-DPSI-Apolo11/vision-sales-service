package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "Venta_Detalle")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_VentaDetalle")
    private Integer idVentaDetalle;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Venta", nullable = false)
    private VentaEncabezado venta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Producto", nullable = false)
    private Producto producto;

    @Column(nullable = false)
    private Integer cantidad;

    @Column(name = "Precio_Unitario", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal precioUnitario;

    @Column(columnDefinition = "DECIMAL(10,2)")
    private BigDecimal subtotal;
}
