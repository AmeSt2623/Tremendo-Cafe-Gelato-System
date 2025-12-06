package ui.admin;

import javax.swing.*;
import gestionDB.EmpleadoBD;

public class EliminarEmpleado extends JFrame {

    private JTextField txtId;
    private EmpleadoBD empleadoBD = new EmpleadoBD();

    public EliminarEmpleado() {
        setTitle("Eliminar Empleado");
        setSize(300, 160);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lbl = new JLabel("ID del empleado:");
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

                if (empleadoBD.eliminarEmpleado(id)) {
                    JOptionPane.showMessageDialog(this, "Empleado eliminado.");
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

