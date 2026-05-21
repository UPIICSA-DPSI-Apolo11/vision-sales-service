package upiicsa.dev.ServicioOptometria.domain.model;

import java.time.LocalDateTime;

public class EstadoUsuario {
    private Integer idEstadoUsuario;
    private Integer idSujeto;
    private EstadoAsesorEnum estado;
    private LocalDateTime fechaActualizacion;

    public EstadoUsuario(Integer idEstadoUsuario, Integer idSujeto, EstadoAsesorEnum estado, LocalDateTime fechaActualizacion) {
        this.idEstadoUsuario = idEstadoUsuario;
        this.idSujeto = idSujeto;
        this.estado = estado;
        this.fechaActualizacion = fechaActualizacion;
    }

    // Getters y Setters
    public Integer getIdEstadoUsuario() { return idEstadoUsuario; }
    public void setIdEstadoUsuario(Integer idEstadoUsuario) { this.idEstadoUsuario = idEstadoUsuario; }

    public Integer getIdSujeto() { return idSujeto; }
    public void setIdSujeto(Integer idSujeto) { this.idSujeto = idSujeto; }

    public EstadoAsesorEnum getEstado() { return estado; }
    public void setEstado(EstadoAsesorEnum estado) { this.estado = estado; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}