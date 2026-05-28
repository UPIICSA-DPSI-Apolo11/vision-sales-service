package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Orden_Trabajo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrdenTrabajo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Orden")
    private Integer idOrden;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Venta", nullable = false)
    private VentaEncabezado venta;

    @Column(name = "ID_Examen", nullable = false)
    private Integer idExamen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Tecnico")
    private Sujeto tecnico;

    @Column(name = "Estado_Taller", length = 20, nullable = false)
    private String estadoTaller;

    @Column(name = "Prioridad")
    private Integer prioridad;

    @Column(name = "Fecha_Inicio")
    private LocalDateTime fechaInicio;

    @Column(name = "Fecha_Termino")
    private LocalDateTime fechaTermino;

    @Column(name = "Fecha_Entrega")
    private LocalDateTime fechaEntrega;

    @Column(name = "Comentarios", columnDefinition = "TEXT")
    private String comentarios;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;
}
