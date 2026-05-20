package upiicsa.dev.ServicioOptometria.infrastructure.persistence.asesor.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "Estado_Usuario")
public class EstadoUsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Estado_Usuario")
    private Integer idEstadoUsuario;

    @Column(name = "ID_Sujeto", nullable = false)
    private Integer idSujeto;

    @Column(name = "Estado", nullable = false, length = 20)
    private String estado;

    @Column(name = "Fecha_Actualizacion")
    private LocalDateTime fechaActualizacion;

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
}