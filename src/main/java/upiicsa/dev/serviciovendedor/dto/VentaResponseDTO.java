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
public class VentaResponseDTO {
    @JsonProperty("id_venta")
    private Integer idVenta;

    @JsonProperty("id_sujeto_paciente")
    private Integer idSujetoPaciente;

    @JsonProperty("id_sujeto_asesor")
    private Integer idSuetoAsesor;

    @JsonProperty("total_venta")
    private BigDecimal totalVenta;

    @JsonProperty("monto_pagado")
    private BigDecimal montoPagado;

    @JsonProperty("saldo_pendiente")
    private BigDecimal saldoPendiente;

    @JsonProperty("estado_pago")
    private String estadoPago;

    @JsonProperty("fecha_creacion")
    private String fechaCreacion;
}
