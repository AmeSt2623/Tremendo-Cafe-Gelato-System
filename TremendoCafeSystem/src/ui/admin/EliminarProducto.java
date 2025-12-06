package ui.admin;

import javax.swing.*;
import gestionDB.ProductoBD;

public class EliminarProducto extends JFrame {

    private JTextField txtId;
    private ProductoBD productoBD = new ProductoBD();

    public EliminarProducto() {
        setTitle("Eliminar Producto");
        setSize(300, 160);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl = new JLabel("ID del producto:");
        lbl.setBounds(30, 20, 120, 20);
        add(lbl);

        txtId = new JTextField();
        txtId.setBounds(150, 20, 100, 20);
        add(txtId);

        JButton btnEliminar = new JButton("Eliminar");
        btnEliminar.setBounds(90, 60, 120, 30);
        add(btnEliminar);

        btnEliminar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());

                if (productoBD.eliminarProducto(id)) {
                    JOptionPane.showMessageDialog(this, "Producto eliminado.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al eliminar.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.");
            }
        });
    }
}

