package upiicsa.dev.serviciovendedor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SujetoResponseDTO {
    @JsonProperty("id_sujeto")
    private Integer idSujeto;

    @JsonProperty("nombre")
    private String nombre;

    @JsonProperty("apellido_paterno")
    private String apellidoPaterno;

    @JsonProperty("apellido_materno")
    private String apellidoMaterno;

    @JsonProperty("curp")
    private String curp;

    @JsonProperty("fecha_nacimiento")
    private String fechaNacimiento;

    @JsonProperty("genero")
    private String genero;

    @JsonProperty("id_estatus")
    private Integer idEstatus;
}
