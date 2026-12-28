package ec.edu.ups.carrito.models;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "DetalleCarrito",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"carrito_id", "producto_codigo"}))
public class DetalleCarrito implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "codigo")
    private Integer id;

    @Column(name = "cantidad", nullable = false)
    private Integer cantidad;

    @ManyToOne
    @JoinColumn(name = "carrito_id",
            referencedColumnName = "codigo",
            nullable = false)
    private Carrito carrito;

    @ManyToOne
    @JoinColumn(name = "producto_codigo",
            referencedColumnName = "codigo",
            nullable = false)
    private Producto producto;

    public DetalleCarrito() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Carrito getCarrito() {
        return carrito;
    }

    public void setCarrito(Carrito carrito) {
        this.carrito = carrito;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "DetalleCarrito{" +
                "id=" + id +
                ", cantidad=" + cantidad +
                ", carrito=" + carrito +
                ", producto=" + producto +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        DetalleCarrito that = (DetalleCarrito) o;
        return Objects.equals(id, that.id) && Objects.equals(cantidad, that.cantidad) && Objects.equals(carrito, that.carrito) && Objects.equals(producto, that.producto);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, cantidad, carrito, producto);
    }
}