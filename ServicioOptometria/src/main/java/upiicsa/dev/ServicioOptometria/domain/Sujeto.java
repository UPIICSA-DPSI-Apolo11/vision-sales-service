package upiicsa.dev.ServicioOptometria.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.sql.Timestamp;

@Entity
@Table(name = "Sujeto")
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Sujeto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Sujeto")
    private Integer idSujeto;

    @Column(name = "Nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "Apellido_Paterno", nullable = false, length = 100)
    private String apellidoPaterno;

    @Column(name = "Apellido_Materno", length = 100)
    private String apellidoMaterno;

    @Column(name = "CURP", unique = true, length = 18)
    private String curp;

    @Column(name = "Fecha_Nacimiento")
    private LocalDate fechaNacimiento;

    @Column(name = "Genero", length = 1)
    private Character genero;

    @Column(name = "ID_Estatus")
    private Integer idEstatus;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private Timestamp fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private Timestamp fechaModificacion;
}
