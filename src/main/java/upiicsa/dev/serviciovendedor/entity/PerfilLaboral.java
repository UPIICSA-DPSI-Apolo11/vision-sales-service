package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Perfil_Laboral")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerfilLaboral {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Perfil")
    private Integer idPerfil;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sujeto", unique = true)
    private Sujeto sujeto;

    @Column(unique = true, length = 20)
    private String matricula;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Rol")
    private Rol rol;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sucursal")
    private Sucursal sucursal;

    @Column(name = "Fecha_Ingreso")
    private LocalDate fechaIngreso;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private LocalDateTime fechaModificacion;
}
