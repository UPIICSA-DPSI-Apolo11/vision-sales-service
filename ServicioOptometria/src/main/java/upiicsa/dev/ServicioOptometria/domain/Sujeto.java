package upiicsa.dev.ServicioOptometria.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sujeto {

    private Integer idSujeto;
    private String nombre;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String curp;
    private LocalDate fechaNacimiento;
    private Character genero;
    private Integer idEstatus;
    private String creadoPor;
    private Timestamp fechaCreacion;
    private String modificadoPor;
    private Timestamp fechaModificacion;
}
