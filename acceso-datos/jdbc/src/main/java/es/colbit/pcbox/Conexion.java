package es.colbit.pcbox;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/** Abre las conexiones. Los datos estan en servidor/config.properties, que no se sube a GitHub. */
public class Conexion {

    private static final String FICHERO = "../../servidor/config.properties";

    /** Devuelve una conexion abierta. Quien la pide la cierra con try-with-resources. */
    public static Connection getConexion() throws SQLException {
        Properties datos = leerDatos();
        return getConexion(datos.getProperty("db.url"));
    }

    /** Igual que la anterior pero con otra URL, para probar que pasa si el servidor no responde. */
    public static Connection getConexion(String url) throws SQLException {
        Properties datos = leerDatos();
        return DriverManager.getConnection(url, datos.getProperty("db.usuario"), datos.getProperty("db.password"));
    }

    private static Properties leerDatos() throws SQLException {
        Properties datos = new Properties();
        try (FileInputStream fichero = new FileInputStream(FICHERO)) {
            datos.load(fichero);
        } catch (IOException e) {
            throw new SQLException("Falta el fichero " + FICHERO + ". Hay que copiar config.example.properties");
        }
        return datos;
    }
}
