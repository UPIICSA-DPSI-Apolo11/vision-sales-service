package upiicsa.dev.ServicioOptometria;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.Test;
import upiicsa.dev.ServicioOptometria.api.pacientes.dto.RegistroPacienteDTO;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertTrue;

class RegistroPacienteDTOValidationTest {

    private final ValidatorFactory validatorFactory = Validation.buildDefaultValidatorFactory();
    private final Validator validator = validatorFactory.getValidator();

    @Test
    void permiteRFCVacioParaMenorDeEdad() {
        RegistroPacienteDTO dto = crearBase();
        dto.setFechaNacimiento(LocalDate.now().minusYears(10));
        dto.setRfc("");

        Set<ConstraintViolation<RegistroPacienteDTO>> violations = validator.validate(dto);

        assertTrue(violations.isEmpty(), () -> "No se esperaban errores, pero hubo: " + violations);
    }

    @Test
    void rechazaRFCVacioParaMayorDeEdad() {
        RegistroPacienteDTO dto = crearBase();
        dto.setFechaNacimiento(LocalDate.now().minusYears(25));
        dto.setRfc("");

        Set<ConstraintViolation<RegistroPacienteDTO>> violations = validator.validate(dto);

        assertTrue(violations.stream().anyMatch(violation -> "rfcValidoSegunEdad".equals(violation.getPropertyPath().toString())),
                () -> "Se esperaba un error por RFC obligatorio en mayores de edad, pero hubo: " + violations);
    }

    private RegistroPacienteDTO crearBase() {
        RegistroPacienteDTO dto = new RegistroPacienteDTO();
        dto.setNombre("Juan");
        dto.setApellidoPaterno("Perez");
        dto.setApellidoMaterno("Lopez");
        dto.setGenero('M');
        dto.setCurp("PEPJ010101HDFRRL09");
        dto.setTelefono("5512345678");
        dto.setCorreo("juan.perez@example.com");
        return dto;
    }
}