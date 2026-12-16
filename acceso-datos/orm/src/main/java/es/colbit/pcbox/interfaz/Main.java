package es.colbit.pcbox.interfaz;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import es.colbit.pcbox.modelo.Producto;
import es.colbit.pcbox.servicio.CatalogoServicio;
import es.colbit.pcbox.util.JPAUtil;

/** Menu de la tienda. Solo pide datos y muestra resultados. */
public class Main {

    private static final Scanner teclado = new Scanner(System.in);
    private static final CatalogoServicio servicio = new CatalogoServicio();

    public static void main(String[] args) {
        String opcion = "";
        while (!opcion.equals("0")) {
            System.out.println("\n1. Ver productos      2. Buscar por id       3. Buscar por nombre");
            System.out.println("4. Alta de producto   5. Cambiar precio      6. Cambiar categoria");
            System.out.println("7. Eliminar producto  8. Contar productos    9. Productos de una categoria");
            System.out.println("10. Comprar carrito   0. Salir");
            opcion = pedir("Opcion");
            try {
                hacer(opcion);
            } catch (NumberFormatException e) {
                System.out.println("Hay que escribir un numero");
            } catch (RuntimeException e) {
                System.out.println("Error. " + e.getMessage());
            }
        }
        JPAUtil.cerrar();
    }

    private static void hacer(String opcion) {
        switch (opcion) {
            case "1" -> mostrar(servicio.listar());
            case "2" -> System.out.println(servicio.buscar(pedirNumero("Id")));
            case "3" -> mostrar(servicio.buscarPorNombre(pedir("Nombre")));
            case "4" -> {
                int id = servicio.alta(pedir("Referencia"), pedir("Nombre"), new BigDecimal(pedir("Precio")),
                        pedirNumero("Stock"), pedir("Categoria"));
                System.out.println("Creado con el id " + id);
            }
            case "5" -> {
                servicio.cambiarPrecio(pedirNumero("Id"), new BigDecimal(pedir("Precio nuevo")));
                System.out.println("Precio cambiado");
            }
            case "6" -> {
                servicio.cambiarCategoria(pedirNumero("Id"), pedir("Categoria nueva"));
                System.out.println("Categoria cambiada");
            }
            case "7" -> {
                servicio.eliminar(pedirNumero("Id"));
                System.out.println("Producto eliminado");
            }
            case "8" -> System.out.println("Hay " + servicio.contar() + " productos");
            case "9" -> mostrar(servicio.productosDe(pedir("Categoria")));
            case "10" -> comprar();
            case "0" -> System.out.println("Hasta pronto");
            default -> System.out.println("Esa opcion no existe");
        }
    }

    private static void comprar() {
        Map<Integer, Integer> carrito = new LinkedHashMap<>();
        int id = pedirNumero("Id del producto (0 para terminar)");
        while (id != 0) {
            carrito.put(id, pedirNumero("Cantidad"));
            id = pedirNumero("Id del producto (0 para terminar)");
        }
        servicio.comprar(carrito);
        System.out.println("Compra hecha");
    }

    private static void mostrar(List<Producto> lista) {
        for (Producto producto : lista) {
            System.out.println(producto);
        }
        if (lista.isEmpty()) {
            System.out.println("No hay resultados");
        }
    }

    private static String pedir(String texto) {
        System.out.print(texto + " ");
        return teclado.nextLine().trim();
    }

    private static int pedirNumero(String texto) {
        return Integer.parseInt(pedir(texto));
    }
}
