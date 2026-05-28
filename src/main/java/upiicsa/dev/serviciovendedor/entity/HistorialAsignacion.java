package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "Historial_Asignaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class HistorialAsignacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Historial")
    private Integer idHistorial;

    @Column(name = "ID_Paciente", nullable = false)
    private Integer idPaciente;

    @Column(name = "ID_Usuario_Asignado")
    private Integer idUsuarioAsignado;

    @Column(name = "Tipo_Asignacion", nullable = false, length = 50)
    private String tipoAsignacion;

    @Column(name = "Estado_Asignacion", nullable = false, length = 20)
    private String estadoAsignacion;

    @Column(name = "Fecha_Asignacion", nullable = false)
    private LocalDateTime fechaAsignacion;

    @Column(name = "Fecha_Finalizacion")
    private LocalDateTime fechaFinalizacion;

    @Column(name = "Rol_Usuario", length = 50)
    private String rolUsuario;

    @Column(columnDefinition = "TEXT")
    private String motivo;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;
}
