package gestionDB;// Clase de pruebas 

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.ConexionDB;

public class TestBD {

    public static void main(String[] args) {

        try (Connection conn = ConexionDB.getConexion()) {

            if (conn == null) {
                System.out.println("No hay conexión con la BD");
                return;
            }

            System.out.println("Conexión OK. Probando SELECT...\n");

            String sql = "SELECT id, codigo_empleado, nombre, rol FROM empleados";
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                        rs.getInt("id") + " | " +
                        rs.getString("codigo_empleado") + " | " +
                        rs.getString("nombre") + " | " +
                        rs.getString("rol")
                );
            }

            System.out.println("\nFin de la prueba.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

