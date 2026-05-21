package upiicsa.dev.ServicioOptometria.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Entity
@Table(name = "Contacto")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Contacto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Contacto")
    private Integer idContacto;

    @ManyToOne
    @JoinColumn(name = "ID_Sujeto", nullable = false)
    private Sujeto sujeto;

    @Column(name = "Correo", length = 150)
    private String correo;

    @Column(name = "Telefono_Celular", length = 20)
    private String telefonoCelular;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private Timestamp fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private Timestamp fechaModificacion;
}
