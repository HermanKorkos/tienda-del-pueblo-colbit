package es.colbit.pcbox.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/** Crea una sola fabrica para todo el programa y reparte EntityManager. */
public class JPAUtil {

    private static final String FICHERO = "../../servidor/config.properties";
    private static EntityManagerFactory fabrica;

    public static EntityManager getEntityManager() {
        if (fabrica == null) {
            fabrica = crearFabrica();
        }
        return fabrica.createEntityManager();
    }

    public static void cerrar() {
        if (fabrica != null) {
            fabrica.close();
        }
    }

    private static EntityManagerFactory crearFabrica() {
        Properties datos = new Properties();
        try (FileInputStream fichero = new FileInputStream(FICHERO)) {
            datos.load(fichero);
        } catch (IOException e) {
            throw new IllegalStateException("Falta el fichero " + FICHERO + ". Hay que copiar config.example.properties");
        }
        Map<String, String> conexion = new HashMap<>();
        conexion.put("jakarta.persistence.jdbc.url", datos.getProperty("db.url"));
        conexion.put("jakarta.persistence.jdbc.user", datos.getProperty("db.usuario"));
        conexion.put("jakarta.persistence.jdbc.password", datos.getProperty("db.password"));
        return Persistence.createEntityManagerFactory("pcbox", conexion);
    }
}
