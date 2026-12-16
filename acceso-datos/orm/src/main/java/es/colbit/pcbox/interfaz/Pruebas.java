package es.colbit.pcbox.interfaz;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import es.colbit.pcbox.modelo.Producto;
import es.colbit.pcbox.servicio.CatalogoServicio;
import es.colbit.pcbox.util.JPAUtil;

/**
 * Ejecuta todas las comprobaciones seguidas.
 * Usa dos productos de prueba y al acabar los borra, asi el catalogo se queda como estaba.
 */
public class Pruebas {

    private static final CatalogoServicio servicio = new CatalogoServicio();

    public static void main(String[] args) {
        long alEmpezar = servicio.contar();
        int teclado = 0;
        int raton = 0;
        try {
            titulo("1. READ, todos los productos");
            for (Producto producto : servicio.listar()) {
                System.out.println(producto);
            }
            comprobar(servicio.listar().size() == alEmpezar);

            titulo("2. CREATE, dos productos de prueba");
            teclado = servicio.alta("TEST-001", "Teclado de prueba", new BigDecimal("20.00"), 10, "Periféricos");
            raton = servicio.alta("TEST-002", "Raton de prueba", new BigDecimal("10.00"), 1, "Periféricos");
            System.out.println(servicio.buscar(teclado));
            System.out.println(servicio.buscar(raton));
            comprobar(servicio.contar() == alEmpezar + 2);

            titulo("3. UPDATE, cambiar el precio a 25");
            servicio.cambiarPrecio(teclado, new BigDecimal("25.00"));
            System.out.println(servicio.buscar(teclado));
            comprobar(servicio.buscar(teclado).getPrecio().compareTo(new BigDecimal("25.00")) == 0);

            titulo("4. Busqueda por nombre, de prueba");
            comprobar(servicio.buscarPorNombre("de prueba").size() == 2);

            titulo("5. Relacion, productos de Audio y cambio de categoria");
            for (Producto producto : servicio.productosDe("Audio")) {
                System.out.println(producto);
            }
            servicio.cambiarCategoria(raton, "Audio");
            comprobar(servicio.buscar(raton).getCategoria().getNombre().equals("Audio"));

            titulo("6. Transaccion correcta, 2 teclados y 1 raton");
            servicio.comprar(carrito(teclado, 2, raton, 1));
            System.out.println(servicio.buscar(teclado));
            System.out.println(servicio.buscar(raton));
            comprobar(servicio.buscar(teclado).getStock() == 8 && servicio.buscar(raton).getStock() == 0);

            titulo("7. Transaccion fallida, 3 teclados y 1 raton que ya no queda");
            System.out.println("ANTES   " + servicio.buscar(teclado));
            int carritoTeclado = teclado;
            int carritoRaton = raton;
            debeFallar(() -> servicio.comprar(carrito(carritoTeclado, 3, carritoRaton, 1)));
            System.out.println("DESPUES " + servicio.buscar(teclado));
            comprobar(servicio.buscar(teclado).getStock() == 8);

            titulo("8. Reglas de negocio, todo esto tiene que dar error");
            debeFallar(() -> servicio.alta("TEST-001", "Repetido", BigDecimal.TEN, 1, "Audio"));
            debeFallar(() -> servicio.alta("TEST-003", "Barato", new BigDecimal("-5"), 1, "Audio"));
            debeFallar(() -> servicio.alta("TEST-003", "Sin categoria", BigDecimal.TEN, 1, "Juguetes"));
            debeFallar(() -> servicio.buscar(99999));
            debeFallar(() -> servicio.eliminar(99999));
        } finally {
            titulo("9. DELETE, borrar los productos de prueba");
            if (teclado != 0) {
                servicio.eliminar(teclado);
            }
            if (raton != 0) {
                servicio.eliminar(raton);
            }
            comprobar(servicio.contar() == alEmpezar);
            JPAUtil.cerrar();
        }
    }

    private static Map<Integer, Integer> carrito(int id1, int cantidad1, int id2, int cantidad2) {
        Map<Integer, Integer> carrito = new LinkedHashMap<>();
        carrito.put(id1, cantidad1);
        carrito.put(id2, cantidad2);
        return carrito;
    }

    private static void debeFallar(Runnable accion) {
        try {
            accion.run();
            comprobar(false);
        } catch (IllegalArgumentException e) {
            System.out.println("Error controlado. " + e.getMessage());
            comprobar(true);
        }
    }

    private static void titulo(String texto) {
        System.out.println("\n--- " + texto + " ---");
    }

    private static void comprobar(boolean bien) {
        System.out.println(bien ? "=> CORRECTO" : "=> FALLO");
    }
}
