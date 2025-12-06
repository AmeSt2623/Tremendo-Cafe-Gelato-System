package gestionDB;

import db.ConexionDB;
import datos.Producto;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoBD {

    // Obtener todos los productos
    public List<Producto> obtenerProductos() {
        List<Producto> lista = new ArrayList<>();

        String sql = "SELECT id, codigo_producto, nombre, categoria, descripcion, precio FROM productos";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Producto p = new Producto(
                    rs.getInt("id"),
                    rs.getString("codigo_producto"),
                    rs.getString("nombre"),
                    rs.getString("categoria"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio")
                );

                lista.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }


    // Obtener un producto por su ID (NECESARIO PARA MODIFICAR)
    public Producto obtenerProductoPorId(int id) {

        String sql = "SELECT * FROM productos WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Producto(
                    rs.getInt("id"),
                    rs.getString("codigo_producto"),
                    rs.getString("nombre"),
                    rs.getString("categoria"),
                    rs.getString("descripcion"),
                    rs.getDouble("precio")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }



    // Agregar Producto
    public boolean agregarProducto(Producto p) {

        String sql = "INSERT INTO productos (codigo_producto, nombre, categoria, descripcion, precio) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getCodigoProducto());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getCategoria());
            ps.setString(4, p.getDescripcion());
            ps.setDouble(5, p.getPrecio());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    // Generar código automático
    public String generarCodigoProducto() {

        String sql = "SELECT codigo_producto FROM productos ORDER BY id DESC LIMIT 1";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String ultimo = rs.getString("codigo_producto"); 
                int numero = Integer.parseInt(ultimo.substring(4)); 
                return String.format("PRD-%03d", numero + 1); 
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return "PRD-001";  
    }



    // Eliminar producto
    public boolean eliminarProducto(int id) {
        String sql = "DELETE FROM productos WHERE id = ?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }



    // Modificar producto (CORREGIDO)
    public boolean modificarProducto(Producto p) {

        String sql = "UPDATE productos SET codigo_producto=?, nombre=?, categoria=?, descripcion=?, precio=? "
                   + "WHERE id=?";

        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, p.getCodigoProducto());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getCategoria());
            ps.setString(4, p.getDescripcion());
            ps.setDouble(5, p.getPrecio());
            ps.setInt(6, p.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

}


