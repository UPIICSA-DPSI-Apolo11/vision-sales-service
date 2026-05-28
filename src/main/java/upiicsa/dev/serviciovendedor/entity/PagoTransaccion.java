package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Pago_Transaccion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PagoTransaccion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Pago")
    private Integer idPago;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Venta", nullable = false)
    private VentaEncabezado venta;

    @Column(name = "Metodo_Pago", nullable = false, length = 20)
    private String metodoPago;

    @Column(nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal monto;

    @Column(name = "Referencia_Voucher", length = 100)
    private String referenciaVoucher;

    @Column(name = "Fecha_Transaccion")
    private LocalDateTime fechaTransaccion;
}
