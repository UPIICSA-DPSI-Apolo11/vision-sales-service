package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "Estado_Usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EstadoUsuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Estado_Usuario")
    private Integer idEstadoUsuario;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sujeto", nullable = false, unique = true)
    private Sujeto sujeto;

    @Column(nullable = false, length = 20)
    private String estado;

    @Column(name = "Fecha_Actualizacion")
    private LocalDateTime fechaActualizacion;
}
