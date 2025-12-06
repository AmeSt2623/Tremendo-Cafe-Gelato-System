package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {

    private static final String URL = "jdbc:mysql://localhost:3306/tremendo_cafe?useSSL=false&serverTimezone=UTC";
    private static final String USER = "tremendo_user";
    private static final String PASSWORD = "Ameb110307";

    public static Connection getConexion() {   // ← nombre corregido
        try {
            return DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
