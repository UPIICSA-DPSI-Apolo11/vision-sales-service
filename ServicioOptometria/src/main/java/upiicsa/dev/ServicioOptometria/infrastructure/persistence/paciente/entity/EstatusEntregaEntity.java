package upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Estatus_Entrega")
public class EstatusEntregaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Estatus_Entrega")
    private Integer idEstatusEntrega;

    @Column(name = "ID_Venta")
    private Integer idVenta;

    @Column(name = "Estado")
    private String estado;

    @Column(name = "Fecha_Actualizacion")
    private LocalDateTime fechaActualizacion;

    public Integer getIdEstatusEntrega() {
        return idEstatusEntrega;
    }

    public void setIdEstatusEntrega(Integer idEstatusEntrega) {
        this.idEstatusEntrega = idEstatusEntrega;
    }

    public Integer getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(Integer idVenta) {
        this.idVenta = idVenta;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}
