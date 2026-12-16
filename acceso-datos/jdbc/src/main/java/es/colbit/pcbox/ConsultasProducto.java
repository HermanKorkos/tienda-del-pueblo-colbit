package es.colbit.pcbox;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/** Consultas sobre productos. Cada metodo muestra las filas y devuelve cuantas ha encontrado. */
public class ConsultasProducto {

    /** Muestra todos los productos. */
    public int listarTodos() throws SQLException {
        String sql = "SELECT * FROM productos ORDER BY id";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            return mostrar(ps);
        }
    }

    /** Muestra el producto que tiene ese id. */
    public int buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM productos WHERE id = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return mostrar(ps);
        }
    }

    /** Muestra los productos que tienen ese texto en el nombre. */
    public int buscarPorNombre(String texto) throws SQLException {
        String sql = "SELECT * FROM productos WHERE nombre LIKE ? ORDER BY nombre";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, "%" + texto + "%");
            return mostrar(ps);
        }
    }

    /** Muestra cada producto con el nombre de su categoria (JOIN). */
    public int listarConCategoria() throws SQLException {
        String sql = "SELECT p.nombre, p.precio, c.nombre AS categoria "
                + "FROM productos p JOIN categorias c ON p.categoria_id = c.id "
                + "ORDER BY c.nombre, p.nombre";
        int filas = 0;
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                filas++;
                System.out.println(rs.getString("categoria") + " | " + rs.getString("nombre")
                        + " | " + rs.getBigDecimal("precio") + " euros");
            }
        }
        return filas;
    }

    private int mostrar(PreparedStatement ps) throws SQLException {
        int filas = 0;
        try (ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                filas++;
                System.out.println(rs.getInt("id") + " | " + rs.getString("referencia") + " | "
                        + rs.getString("nombre") + " | " + rs.getBigDecimal("precio") + " euros | stock "
                        + rs.getInt("stock"));
            }
        }
        if (filas == 0) {
            System.out.println("No hay resultados");
        }
        return filas;
    }
}
