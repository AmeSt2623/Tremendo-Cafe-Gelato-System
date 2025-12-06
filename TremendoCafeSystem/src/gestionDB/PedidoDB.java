package gestionDB;

import java.sql.*;
import java.util.List;
import datos.ItemCarrito;

public class PedidoDB {

    private final String url = "jdbc:mysql://localhost:3306/tremendo_cafe";
    private final String user = "root"; 
    private final String password = ""; 

    public PedidoDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    // Guarda un pedido y devuelve el id generado
    public int guardarPedido(String nombreCliente, List<ItemCarrito> items, double total) {
        int idPedido = -1;

        try (Connection con = DriverManager.getConnection(url, user, password)) {
            con.setAutoCommit(false); // transacción

            // Insertar pedido
            String sqlPedido = "INSERT INTO pedidos (codigo_pedido, nombre_cliente, estado, total, creado_en) VALUES (?, ?, 'PENDIENTE', ?, NOW())";
            try (PreparedStatement ps = con.prepareStatement(sqlPedido, Statement.RETURN_GENERATED_KEYS)) {
                String codigo = "PED" + System.currentTimeMillis();
                ps.setString(1, codigo);
                ps.setString(2, nombreCliente);
                ps.setDouble(3, total);
                ps.executeUpdate();

                ResultSet rs = ps.getGeneratedKeys();
                if (rs.next()) {
                    idPedido = rs.getInt(1);
                }
            }

            // Insertar items del pedido
            String sqlItem = "INSERT INTO items_pedido (id_pedido, nombre_producto, tamano, tipo_leche, notas, precio) VALUES (?, ?, ?, ?, ?, ?)";
            try (PreparedStatement psItem = con.prepareStatement(sqlItem)) {
                for (ItemCarrito item : items) {
                    psItem.setInt(1, idPedido);
                    psItem.setString(2, item.getNombre());
                    psItem.setString(3, item.getTamano());
                    psItem.setString(4, item.getTipoLeche());
                    psItem.setString(5, item.getNotas());
                    psItem.setDouble(6, item.getPrecio());
                    psItem.addBatch();
                }
                psItem.executeBatch();
            }

            con.commit(); // confirma toda la transacción

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return idPedido;
    }
}


