package upiicsa.dev.ServicioOptometria.api.asesor.dto;

import java.time.LocalDateTime;

public class EstadoAsesorResponse {
    private Integer idEstadoUsuario;
    private Integer idSujeto;
    private String estado;
    private LocalDateTime fechaActualizacion;
    private String mensaje;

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

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }
}