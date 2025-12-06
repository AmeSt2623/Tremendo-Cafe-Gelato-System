package ui.admin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import gestionDB.ProductoBD;
import datos.Producto;

public class AgregarProducto extends JFrame {

    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtDescripcion;
    private JComboBox<String> cbCategoria;

    private ProductoBD productoBD = new ProductoBD();

    public AgregarProducto() {
        setTitle("Agregar Producto");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(null);

        // ------- Nombre --------
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 120, 20);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 30, 200, 20);
        add(txtNombre);

        // ------- Precio --------
        JLabel lblPrecio = new JLabel("Precio:");
        lblPrecio.setBounds(30, 70, 120, 20);
        add(lblPrecio);

        txtPrecio = new JTextField();
        txtPrecio.setBounds(150, 70, 200, 20);
        add(txtPrecio);

        // ------- Categoría --------
        JLabel lblCategoria = new JLabel("Categoría:");
        lblCategoria.setBounds(30, 110, 120, 20);
        add(lblCategoria);

        cbCategoria = new JComboBox<>(new String[]{"FRIO", "CALIENTE"});
        cbCategoria.setBounds(150, 110, 200, 20);
        add(cbCategoria);

        // ------- Descripción --------
        JLabel lblDescripcion = new JLabel("Descripción:");
        lblDescripcion.setBounds(30, 150, 120, 20);
        add(lblDescripcion);

        txtDescripcion = new JTextField();
        txtDescripcion.setBounds(150, 150, 200, 20);
        add(txtDescripcion);

        // ------- BOTÓN GUARDAR --------
        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(150, 210, 130, 30);
        add(btnGuardar);

        btnGuardar.addActionListener((ActionEvent e) -> {

            String nombre = txtNombre.getText().trim();
            String precioStr = txtPrecio.getText().trim();
            String categoria = cbCategoria.getSelectedItem().toString();
            String descripcion = txtDescripcion.getText().trim();

            if (nombre.isEmpty() || precioStr.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Completa nombre y precio.");
                return;
            }

            double precio;

            try {
                precio = Double.parseDouble(precioStr);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "El precio debe ser número.");
                return;
            }

            // Generar código automático
            String codigo = productoBD.generarCodigoProducto();

            // Crear el producto completo
            Producto p = new Producto();
            p.setCodigoProducto(codigo);
            p.setNombre(nombre);
            p.setCategoria(categoria);
            p.setDescripcion(descripcion);
            p.setPrecio(precio);

            boolean ok = productoBD.agregarProducto(p);

            if (ok) {
                JOptionPane.showMessageDialog(null,
                        "Producto agregado correctamente.\nCódigo: " + codigo);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar.");
            }
        });
    }
}



