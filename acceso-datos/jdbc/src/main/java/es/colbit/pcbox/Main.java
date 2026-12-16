package es.colbit.pcbox;

import java.sql.SQLException;
import java.util.Scanner;

/** Menu para consultar los productos de PCBox. */
public class Main {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        ConsultasProducto consultas = new ConsultasProducto();
        String opcion = "";

        while (!opcion.equals("5")) {
            System.out.println("\n1. Todos los productos");
            System.out.println("2. Buscar por id");
            System.out.println("3. Buscar por nombre");
            System.out.println("4. Productos con su categoria");
            System.out.println("5. Salir");
            System.out.print("Opcion ");
            opcion = teclado.nextLine().trim();
            try {
                switch (opcion) {
                    case "1" -> consultas.listarTodos();
                    case "2" -> {
                        System.out.print("Id ");
                        consultas.buscarPorId(Integer.parseInt(teclado.nextLine().trim()));
                    }
                    case "3" -> {
                        System.out.print("Nombre ");
                        consultas.buscarPorNombre(teclado.nextLine().trim());
                    }
                    case "4" -> consultas.listarConCategoria();
                    case "5" -> System.out.println("Hasta pronto");
                    default -> System.out.println("Esa opcion no existe");
                }
            } catch (NumberFormatException e) {
                System.out.println("El id tiene que ser un numero");
            } catch (SQLException e) {
                System.out.println("Error con la base de datos. " + e.getMessage());
            }
        }
        teclado.close();
    }
}
