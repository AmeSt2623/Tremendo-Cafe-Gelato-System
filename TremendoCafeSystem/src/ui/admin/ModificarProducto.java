package ui.admin;

import javax.swing.*;
import gestionDB.ProductoBD;
import datos.Producto;

public class ModificarProducto extends JFrame {

    private JTextField txtId, txtNombre, txtPrecio, txtDescripcion;
    private JComboBox<String> cbCategoria;
    private ProductoBD productoBD = new ProductoBD();
    private Producto productoActual;

    public ModificarProducto() {

        setTitle("Modificar Producto");
        setSize(450, 350);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblId = new JLabel("ID del producto:");
        lblId.setBounds(30, 20, 120, 20);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(150, 20, 100, 20);
        add(txtId);

        JButton btnCargar = new JButton("Cargar Datos");
        btnCargar.setBounds(270, 20, 130, 25);
        add(btnCargar);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 60, 120, 20);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 60, 250, 20);
        add(txtNombre);

        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(30, 100, 120, 20);
        add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(150, 100, 250, 20);
        add(txtPrecio);

        JLabel lblCat = new JLabel("Categoría:");
        lblCat.setBounds(30, 140, 120, 20);
        add(lblCat);

        cbCategoria = new JComboBox<>(new String[]{"FRIO", "CALIENTE"});
        cbCategoria.setBounds(150, 140, 250, 20);
        add(cbCategoria);

        JLabel lblDesc = new JLabel("Descripción:");
        lblDesc.setBounds(30, 180, 120, 20);
        add(lblDesc);

        txtDescripcion = new JTextField();
        txtDescripcion.setBounds(150, 180, 250, 20);
        add(txtDescripcion);

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.setBounds(150, 230, 150, 30);
        add(btnGuardar);

        // ---------- Accion de cargar ----------
        btnCargar.addActionListener(e -> {
            int id;
            try {
                id = Integer.parseInt(txtId.getText());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.");
                return;
            }

            productoActual = productoBD.obtenerProductoPorId(id);
            if (productoActual == null) {
                JOptionPane.showMessageDialog(this, "Producto no encontrado.");
                return;
            }

            // Llenar campos con los datos existentes
            txtNombre.setText(productoActual.getNombre());
            txtPrecio.setText(String.valueOf(productoActual.getPrecio()));
            cbCategoria.setSelectedItem(productoActual.getCategoria());
            txtDescripcion.setText(productoActual.getDescripcion());
        });

        // ---------- Accion de guardar ----------
        btnGuardar.addActionListener(e -> {
            if (productoActual == null) {
                JOptionPane.showMessageDialog(this, "Primero carga un producto.");
                return;
            }

            try {
                productoActual.setNombre(txtNombre.getText());
                productoActual.setPrecio(Double.parseDouble(txtPrecio.getText()));
                productoActual.setCategoria(cbCategoria.getSelectedItem().toString());
                productoActual.setDescripcion(txtDescripcion.getText());

                // Código no se toca
                if (productoBD.modificarProducto(productoActual)) {
                    JOptionPane.showMessageDialog(this, "Producto modificado correctamente.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al modificar el producto.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Precio inválido.");
            }
        });
    }
}





