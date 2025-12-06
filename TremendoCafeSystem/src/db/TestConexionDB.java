package db;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConexionDB {
    public static void main(String[] args) {

        Connection conn = null;

        try {
            conn = ConexionDB.getConexion(); 

            if (conn != null) {
                System.out.println("Conexión exitosa a la base de datos");
            } else {
                System.out.println("No se pudo conectar a la base de datos");
            }

        } catch (Exception e) {
            System.out.println("Error al conectar: " + e.getMessage());
            e.printStackTrace();

        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
