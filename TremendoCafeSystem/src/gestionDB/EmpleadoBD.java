package gestionDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import java.sql.SQLException;
import datos.Empleado;
import db.ConexionDB;

public class EmpleadoBD {

   //login
    public String obtenerRolEmpleado (String usuario, String contrasena) {
        String sql = "SELECT rol FROM empleados WHERE usuario = ? AND contrasena = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getString("rol");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "NO";
    }

    
    public int obtenerUltimoCodigo() {
        String sql = "SELECT codigo_empleado FROM empleados ORDER BY id DESC LIMIT 1";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String codigo = rs.getString("codigo_empleado");
                String numero = codigo.substring(4);
                return Integer.parseInt(numero);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return 0;
    }

    
    public boolean crearEmpleado(String nombre) {

        int ultimo = obtenerUltimoCodigo();
        int nuevoNumero = ultimo + 1;

        String nuevoCodigo = String.format("EMP-%03d", nuevoNumero);
        String usuario = nombre.toLowerCase().replace(" ", "");
        String contrasena = nuevoCodigo;

        String sql = "INSERT INTO empleados (codigo_empleado, nombre, usuario, contrasena, rol) VALUES (?, ?, ?, ?, 'EMPLEADO')";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuevoCodigo);
            ps.setString(2, nombre);
            ps.setString(3, usuario);
            ps.setString(4, contrasena);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

  //Empleados
    public ResultSet obtenerTodosLosEmpleados() {
        String sql = "SELECT * FROM empleados";

        try {
            Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //genera codigo
    public String generarCodigoEmpleado() {

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement("SELECT codigo_empleado FROM empleados ORDER BY id DESC LIMIT 1");
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String codigo = rs.getString("codigo_empleado");
                if (codigo != null && codigo.startsWith("EMP-")) {
                    int n = Integer.parseInt(codigo.substring(4));
                    return String.format("EMP-%03d", n + 1);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return String.format("EMP-%03d", 1);
    }

    //Crear empleado
    public boolean crearEmpleadoConDatos(String codigo, String nombre, String usuario, String contrasena) {
        String sql = "INSERT INTO empleados (codigo_empleado, nombre, usuario, contrasena, rol) VALUES (?, ?, ?, ?, 'EMPLEADO')";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, codigo);
            ps.setString(2, nombre);
            ps.setString(3, usuario);
            ps.setString(4, contrasena);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //Buscar Empleado por codigo
    public ResultSet buscarEmpleadoPorCodigo(String codigo) {
        String sql = "SELECT * FROM empleados WHERE codigo_empleado = ?";

        try {
            Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, codigo);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //Buscar Empleado por id
    public ResultSet buscarEmpleadoPorId(int id) {
        String sql = "SELECT * FROM empleados WHERE id = ?";

        try {
            Connection conn = ConexionDB.getConexion();
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    //Eliminar empleado
    public boolean eliminarEmpleado(int id) {
        String sql = "DELETE FROM empleados WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

  //Modificar empleado
    public boolean modificarEmpleado(int id, String nombre, String usuario, String contrasena, String rol) {

        String sql = "UPDATE empleados SET nombre = ?, usuario = ?, contrasena = ?, rol = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, usuario);
            ps.setString(3, contrasena);
            ps.setString(4, rol);
            ps.setInt(5, id);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
     //lista de empleados
    public List<Empleado> obtenerEmpleados() {
        List<Empleado> lista = new ArrayList<>();

        String sql = "SELECT id, codigo_empleado, nombre, rol, usuario FROM empleados";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Empleado e = new Empleado( 
                    rs.getInt("id"),
                    rs.getString("codigo_empleado"),
                    rs.getString("nombre"),
                    rs.getString("rol"),
                    rs.getString("usuario")
                );
                lista.add(e);
            }

        } catch (SQLException ex) { 
            ex.printStackTrace();
        }

        return lista;
    }
    
    //Registro Nuevo al iniciar secion (hora de entrada)
    public void registrarEntrada(int empleadoId, String nombreEmpleado) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = ConexionDB.getConexion();

            String sql = "INSERT INTO asistencia (empleado_id, nombre_empleado, dia, hora_entrada) "
                       + "VALUES (?, ?, CURDATE(), CURTIME()) "
                       + "ON DUPLICATE KEY UPDATE hora_entrada = CURTIME()";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, empleadoId);
            ps.setString(2, nombreEmpleado);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }

 // Registrar salida
    
    public boolean registrarSalida(int empleadoId) {
        Connection conn = null;
        PreparedStatement ps = null;

        try {
            conn = ConexionDB.getConexion();

            // Validar si ya tiene salida registrada hoy
            String sqlCheck = "SELECT hora_salida FROM asistencia "
                            + "WHERE empleado_id = ? AND dia = CURDATE()";

            PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
            psCheck.setInt(1, empleadoId);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                // Ya existe un registro hoy → verificar si ya tiene salida
                if (rs.getTime("hora_salida") != null) {
                    return false; // Ya registró salida
                }
            } else {
                // No tiene entrada registrada hoy
                return false;
            }

            // Registrar salida
            String sql = "UPDATE asistencia SET hora_salida = CURTIME() "
                       + "WHERE empleado_id = ? AND dia = CURDATE()";

            ps = conn.prepareStatement(sql);
            ps.setInt(1, empleadoId);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;

        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) {}
            try { if (conn != null) conn.close(); } catch (Exception e) {}
        }
    }
    
 // Verifica si el empleado ya tiene entrada y salida registradas
    public boolean asistenciaCompletaHoy(int empleadoId) {

        String sql = "SELECT hora_entrada, hora_salida "
                   + "FROM asistencia WHERE empleado_id = ? AND dia = CURDATE()";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, empleadoId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String entrada = rs.getString("hora_entrada");
                String salida = rs.getString("hora_salida");

                
                return (entrada != null && salida != null);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false; // si no existe registro aún
    }




    
 // Login que retorna un objeto
    public Empleado loginEmpleado (String usuario, String contrasena) {

        String sql = "SELECT * FROM empleados WHERE usuario = ? AND contrasena = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, usuario);
            ps.setString(2, contrasena);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return new Empleado(
                    rs.getInt("id"),
                    rs.getString("codigo_empleado"),
                    rs.getString("nombre"),
                    rs.getString("usuario"),
                    rs.getString("contrasena"),
                    rs.getString("rol")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null; 
    }



}



