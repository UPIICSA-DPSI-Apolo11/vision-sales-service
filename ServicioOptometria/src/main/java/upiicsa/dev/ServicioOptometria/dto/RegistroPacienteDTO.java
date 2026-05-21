package upiicsa.dev.ServicioOptometria.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.time.Period;

public class RegistroPacienteDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String nombre;

    @NotBlank(message = "El apellido paterno es obligatorio")
    private String apellidoPaterno;

    @NotBlank(message = "El apellido materno es obligatorio")
    private String apellidoMaterno;

    @NotNull(message = "La fecha de nacimiento es obligatoria")
    @Past(message = "La fecha de nacimiento no puede ser una fecha futura")
    private LocalDate fechaNacimiento;

    @NotNull(message = "El género es obligatorio")
    private Character genero;

    @NotBlank(message = "El CURP es obligatorio")
    @Pattern(regexp = "^[A-Z]{4}\\d{6}[HM][A-Z]{2}[B-DF-HJ-NP-TV-Z]{3}[A-Z0-9]\\d$",
            message = "El CURP no tiene un formato válido")
    private String curp;

    // Quitamos el @Pattern de aquí. La validación se hará completa en el método isRfcValidoSegunEdad()
    private String rfc;

    @NotBlank(message = "El teléfono es obligatorio")
    @Pattern(regexp = "^[0-9]{10}$", message = "El teléfono debe tener 10 dígitos")
    private String telefono;

    @NotBlank(message = "El correo es obligatorio")
    @Email(message = "Correo inválido")
    private String correo;

    // --- Validaciones Personalizadas ---

    @AssertTrue(message = "El RFC es obligatorio para mayores de edad y, si se proporciona, debe tener un formato oficial")
    public boolean isRfcValidoSegunEdad() {
        // 1. Si no hay fecha de nacimiento, dejamos que @NotNull marque el error arriba
        if (fechaNacimiento == null) {
            return true;
        }

        // 2. Calculamos la edad exacta
        boolean esMayorDeEdad = Period.between(fechaNacimiento, LocalDate.now()).getYears() >= 18;

        // 3. Revisamos si el RFC viene nulo o completamente vacío
        if (rfc == null || rfc.trim().isEmpty()) {
            // Si es menor de edad, es válido no tener RFC.
            // Si es mayor de edad, marcamos error (retorna false) porque lo exiges.
            return !esMayorDeEdad;
        }

        // 4. Si sí se escribió un RFC (sin importar la edad), DEBE cumplir con la estructura
        // Usamos toUpperCase() por si el usuario lo mandó en minúsculas
        return java.util.regex.Pattern.matches("^([A-ZÑ&]{3,4})\\d{6}([A-Z0-9]{3})$", rfc.toUpperCase());
    }

    // --- Getters y Setters ---

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getApellidoPaterno() { return apellidoPaterno; }
    public void setApellidoPaterno(String apellidoPaterno) { this.apellidoPaterno = apellidoPaterno; }

    public String getApellidoMaterno() { return apellidoMaterno; }
    public void setApellidoMaterno(String apellidoMaterno) { this.apellidoMaterno = apellidoMaterno; }

    public LocalDate getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(LocalDate fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public Character getGenero() { return genero; }
    public void setGenero(Character genero) { this.genero = genero; }

    public String getCurp() { return curp; }
    public void setCurp(String curp) { this.curp = curp; }

    public String getRfc() { return rfc; }
    public void setRfc(String rfc) { this.rfc = rfc; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }
}