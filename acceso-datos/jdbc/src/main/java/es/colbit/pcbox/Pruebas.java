package es.colbit.pcbox;

import java.sql.Connection;
import java.sql.SQLException;

/** Ejecuta todas las comprobaciones del laboratorio seguidas. */
public class Pruebas {

    public static void main(String[] args) {
        ConsultasProducto consultas = new ConsultasProducto();
        try {
            System.out.println("--- 1. Conexion ---");
            try (Connection con = Conexion.getConexion()) {
                System.out.println("Conectado a la base de datos " + con.getCatalog());
                System.out.println("Servidor " + con.getMetaData().getDatabaseProductName() + " "
                        + con.getMetaData().getDatabaseProductVersion());
            }

            System.out.println("\n--- 2. Todos los productos ---");
            comprobar(consultas.listarTodos() == 12);

            System.out.println("\n--- 3. Producto con id 5 ---");
            comprobar(consultas.buscarPorId(5) == 1);

            System.out.println("\n--- 4. Nombre que contiene portatil ---");
            comprobar(consultas.buscarPorNombre("portatil") == 2);

            System.out.println("\n--- 5. Productos con su categoria (JOIN) ---");
            comprobar(consultas.listarConCategoria() == 12);

            System.out.println("\n--- 6. Busqueda sin resultados (id 999) ---");
            comprobar(consultas.buscarPorId(999) == 0);

            System.out.println("\n--- 7. Intento de inyeccion SQL ---");
            comprobar(consultas.buscarPorNombre("' OR '1'='1") == 0);
        } catch (SQLException e) {
            System.out.println("ERROR " + e.getMessage());
            return;
        }

        System.out.println("\n--- 8. Error de conexion (puerto que no existe) ---");
        try (Connection con = Conexion.getConexion("jdbc:mysql://localhost:3999/pcbox")) {
            comprobar(false);
        } catch (SQLException e) {
            System.out.println("Error controlado. No se ha podido conectar (SQLState " + e.getSQLState() + ")");
            comprobar(true);
        }
    }

    private static void comprobar(boolean bien) {
        System.out.println(bien ? "=> CORRECTO" : "=> FALLO");
    }
}
