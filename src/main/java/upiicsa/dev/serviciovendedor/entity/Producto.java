package upiicsa.dev.serviciovendedor.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "Cat_Productos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID_Producto")
    private Integer idProducto;

    @Column(name = "Codigo_Folio", nullable = false, unique = true, length = 50)
    private String codigoFolio;

    @Column(name = "Nombre_Modelo", nullable = false, length = 100)
    private String nombreModelo;

    @Column(length = 50)
    private String marca;

    @Column(length = 50)
    private String categoria;

    @Column(name = "Precio_Costo", columnDefinition = "DECIMAL(10,2)")
    private Double precioCosto;

    @Column(name = "Precio_Venta", nullable = false, columnDefinition = "DECIMAL(10,2)")
    private Double precioVenta;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_Estatus")
    private EstadoCatalogo estado;

    @Column(name = "Creado_Por", length = 100)
    private String creadoPor;

    @Column(name = "Fecha_Creacion")
    private LocalDateTime fechaCreacion;

    @Column(name = "Modificado_Por", length = 100)
    private String modificadoPor;

    @Column(name = "Fecha_Modificacion")
    private LocalDateTime fechaModificacion;
}
