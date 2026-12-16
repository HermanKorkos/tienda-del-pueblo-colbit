package es.colbit.pcbox.modelo;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** Una fila de la tabla productos. Muchos productos son de una categoria. */
@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = false, unique = true, length = 20)
    private String referencia;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;

    @Column(nullable = false)
    private int stock;

    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    private Categoria categoria;

    /** JPA necesita un constructor vacio. */
    public Producto() {
    }

    public Producto(String referencia, String nombre, BigDecimal precio, int stock, Categoria categoria) {
        this.referencia = referencia;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    /** Regla de negocio. No se puede vender mas de lo que hay. */
    public void restarStock(int cantidad) {
        if (cantidad > stock) {
            throw new IllegalArgumentException("No hay stock de " + nombre + ". Quedan " + stock);
        }
        stock = stock - cantidad;
    }

    public int getId() {
        return id;
    }

    public String getReferencia() {
        return referencia;
    }

    public String getNombre() {
        return nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return id + " | " + referencia + " | " + nombre + " | " + precio + " euros | stock " + stock
                + " | " + categoria.getNombre();
    }
}
