package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "Venta_Encabezado")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaEncabezado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Venta")
    private Integer idVenta;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sujeto_Paciente", nullable = false)
    private Sujeto sujetoPaciente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sujeto_Asesor", nullable = false)
    private Sujeto suetoAsesor;

    @Column(name = "ID_Asignacion")
    private Integer idAsignacion;

    @Column(name = "Total_Venta", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private BigDecimal totalVenta;

    @Column(name = "Monto_Pagado", columnDefinition = "DECIMAL(10,2)")
    private BigDecimal montoPagado;

    @Column(name = "Saldo_Pendiente", columnDefinition = "DECIMAL(10,2)")
    private BigDecimal saldoPendiente;

    @Column(name = "Estado_Pago", length = 20)
    private String estadoPago;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;
}
