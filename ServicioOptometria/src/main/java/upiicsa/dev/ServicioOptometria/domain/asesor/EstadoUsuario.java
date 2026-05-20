package upiicsa.dev.ServicioOptometria.domain.asesor;

import java.time.LocalDateTime;

public class EstadoUsuario {
    private Integer idEstadoUsuario;
    private Integer idSujeto;
    private EstadoAsesor estado;
    private LocalDateTime fechaActualizacion;

    public EstadoUsuario() {
    }

    public EstadoUsuario(Integer idEstadoUsuario, Integer idSujeto, EstadoAsesor estado, LocalDateTime fechaActualizacion) {
        this.idEstadoUsuario = idEstadoUsuario;
        this.idSujeto = idSujeto;
        this.estado = estado;
        this.fechaActualizacion = fechaActualizacion;
    }

    public Integer getIdEstadoUsuario() {
        return idEstadoUsuario;
    }

    public void setIdEstadoUsuario(Integer idEstadoUsuario) {
        this.idEstadoUsuario = idEstadoUsuario;
    }

    public Integer getIdSujeto() {
        return idSujeto;
    }

    public void setIdSujeto(Integer idSujeto) {
        this.idSujeto = idSujeto;
    }

    public EstadoAsesor getEstado() {
        return estado;
    }

    public void setEstado(EstadoAsesor estado) {
        this.estado = estado;
    }

    public LocalDateTime getFechaActualizacion() {
        return fechaActualizacion;
    }

    public void setFechaActualizacion(LocalDateTime fechaActualizacion) {
        this.fechaActualizacion = fechaActualizacion;
    }
}