package gestionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import db.ConexionDB; // ← IMPORT CORRECTO

public class AdminBD {

    public static boolean loginAdmin(String usuario, String contrasena) {

        String sql = "SELECT * FROM empleados WHERE usuario = ? AND contrasena = ? AND rol = 'ADMIN'";

        try (Connection conn = ConexionDB.getConexion();   // ← CORREGIDO
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            return rs.next(); // Si encontró al admin → true

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

