package upiicsa.dev.ServicioOptometria.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contacto {
    private Integer idContacto;
    private Sujeto sujeto;
    private String correo;
    private String telefonoCelular;

    private String creadoPor;
    private Timestamp fechaCreacion;
    private String modificadoPor;
    private Timestamp fechaModificacion;
}
