package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Log_Auditoria")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LogAuditoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Log")
    private Integer idLog;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sujeto")
    private Sujeto sujeto;

    @Column(name = "Tabla_Afectada", length = 50)
    private String tablaAfectada;

    @Column(name = "Registro_ID")
    private Integer registroId;

    @Column(length = 20)
    private String accion;

    @Column(name = "Datos_Antiguos", columnDefinition = "JSON")
    private String datosAntiguos;

    @Column(name = "Datos_Nuevos", columnDefinition = "JSON")
    private String datosNuevos;

    @Column(name = "IP_Origen", length = 45)
    private String ipOrigen;

    @Column(name = "Fecha")
    private LocalDateTime fecha;
}
