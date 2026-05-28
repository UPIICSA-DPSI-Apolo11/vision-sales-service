package upiicsa.dev.serviciovendedor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class VentaRequestDTO {
    @JsonProperty("id_sujeto_paciente")
    private Integer idSujetoPaciente;

    @JsonProperty("id_sujeto_asesor")
    private Integer idSuetoAsesor;

    @JsonProperty("id_asignacion")
    private Integer idAsignacion;

    @JsonProperty("total_venta")
    private BigDecimal totalVenta;

    @JsonProperty("monto_pagado")
    private BigDecimal montoPagado;

    @JsonProperty("estado_pago")
    private String estadoPago;
}
