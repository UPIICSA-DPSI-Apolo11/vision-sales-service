package upiicsa.dev.ServicioOptometria.Controller;

import upiicsa.dev.ServicioOptometria.domain.RegistroDePaciente;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Timestamp;
import java.util.List;
import java.util.Date;

@RestController
public class RegistroDePacienteRestController {

    @GetMapping("/registro")
    public List<RegistroDePaciente> getListaRegistroDePaciente() {
        return List.of(
                new RegistroDePaciente(
                        1,
                        "Juan",
                        "Perez",
                        "Gomez",
                        "PEPJ800101HDFRRL09",
                        new Date(80, 0, 1),
                        'M',
                        1,
                        "Admin",
                        new Timestamp(System.currentTimeMillis()),
                        "Admin",
                        new Timestamp(System.currentTimeMillis())
                )
        );
    }
}