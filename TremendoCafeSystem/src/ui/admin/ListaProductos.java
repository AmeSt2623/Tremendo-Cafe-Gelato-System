package ui.admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import gestionDB.ProductoBD;
import datos.Producto;
import java.util.List;

public class ListaProductos extends JFrame {

    private JTable tabla;
    private ProductoBD productoBD = new ProductoBD();

    public ListaProductos() {
        setTitle("Lista de Productos");
        setSize(700, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Modelo de tabla
        DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Código");
        modelo.addColumn("Nombre");
        modelo.addColumn("Categoría");
        modelo.addColumn("Descripción");
        modelo.addColumn("Precio");

        // Obtener productos de la BD
        List<Producto> lista = productoBD.obtenerProductos();

        for (Producto p : lista) {
            modelo.addRow(new Object[]{
                p.getId(),
                p.getCodigoProducto(),
                p.getNombre(),
                p.getCategoria(),
                p.getDescripcion(),
                p.getPrecio()
            });
        }

        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        add(scroll, BorderLayout.CENTER);
        
        // Botón regresar
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> {
            dispose();
            new AdminMenu().setVisible(true);
        });

        add(btnRegresar, BorderLayout.NORTH);
    }
    
    
}
