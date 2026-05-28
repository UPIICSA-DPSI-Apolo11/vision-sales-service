package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Credenciales")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Credenciales {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Credencial")
    private Integer idCredencial;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Sujeto", unique = true)
    private Sujeto sujeto;

    @Column(nullable = false, unique = true, length = 50)
    private String username;

    @Column(name = "Password_Hash", nullable = false, columnDefinition = "TEXT")
    private String passwordHash;

    @Column(length = 100)
    private String salt;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private LocalDateTime fechaModificacion;
}
