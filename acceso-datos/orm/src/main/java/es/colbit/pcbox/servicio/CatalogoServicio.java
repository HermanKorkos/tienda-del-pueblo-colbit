package es.colbit.pcbox.servicio;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import es.colbit.pcbox.modelo.Categoria;
import es.colbit.pcbox.modelo.Producto;
import es.colbit.pcbox.repositorio.CategoriaRepositorio;
import es.colbit.pcbox.repositorio.ProductoRepositorio;

/** Reglas de la tienda. Comprueba los datos y despues llama a los repositorios. */
public class CatalogoServicio {

    private final ProductoRepositorio productos = new ProductoRepositorio();
    private final CategoriaRepositorio categorias = new CategoriaRepositorio();

    public List<Producto> listar() {
        return productos.listarTodos();
    }

    public long contar() {
        return productos.contar();
    }

    public List<Producto> buscarPorNombre(String texto) {
        return productos.buscarPorNombre(texto);
    }

    /** Devuelve el producto. Si no existe da error. */
    public Producto buscar(int id) {
        Producto producto = productos.buscarPorId(id);
        if (producto == null) {
            throw new IllegalArgumentException("No existe el producto " + id);
        }
        return producto;
    }

    /** Da de alta un producto y devuelve el id que le ha puesto la base de datos. */
    public int alta(String referencia, String nombre, BigDecimal precio, int stock, String nombreCategoria) {
        if (referencia.isBlank() || nombre.isBlank()) {
            throw new IllegalArgumentException("La referencia y el nombre son obligatorios");
        }
        comprobarPrecio(precio);
        if (stock < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo");
        }
        if (productos.buscarPorReferencia(referencia) != null) {
            throw new IllegalArgumentException("Ya existe la referencia " + referencia);
        }
        Producto producto = new Producto(referencia, nombre, precio, stock, buscarCategoria(nombreCategoria));
        productos.guardar(producto);
        return producto.getId();
    }

    public void cambiarPrecio(int id, BigDecimal precio) {
        comprobarPrecio(precio);
        Producto producto = buscar(id);
        producto.setPrecio(precio);
        productos.actualizar(producto);
    }

    public void cambiarCategoria(int id, String nombreCategoria) {
        Producto producto = buscar(id);
        producto.setCategoria(buscarCategoria(nombreCategoria));
        productos.actualizar(producto);
    }

    public void eliminar(int id) {
        if (!productos.eliminar(id)) {
            throw new IllegalArgumentException("No existe el producto " + id);
        }
    }

    /** Productos de una categoria, usando la relacion entre las dos entidades. */
    public List<Producto> productosDe(String nombreCategoria) {
        return buscarCategoria(nombreCategoria).getProductos();
    }

    /** Compra todos los productos del carrito o ninguno. */
    public void comprar(Map<Integer, Integer> carrito) {
        if (carrito.isEmpty()) {
            throw new IllegalArgumentException("El carrito esta vacio");
        }
        for (Integer cantidad : carrito.values()) {
            if (cantidad <= 0) {
                throw new IllegalArgumentException("La cantidad tiene que ser mayor que 0");
            }
        }
        productos.comprar(carrito);
    }

    private Categoria buscarCategoria(String nombre) {
        Categoria categoria = categorias.buscarPorNombre(nombre);
        if (categoria == null) {
            throw new IllegalArgumentException("No existe la categoria " + nombre);
        }
        return categoria;
    }

    private void comprobarPrecio(BigDecimal precio) {
        if (precio.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El precio tiene que ser mayor que 0");
        }
    }
}
