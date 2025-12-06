package ui.admin;

import javax.swing.*;
import gestionDB.EmpleadoBD;

public class ModificarEmpleado extends JFrame {

    private JTextField txtId, txtNombre, txtUsuario, txtContrasena, txtRol;
    private EmpleadoBD empleadoBD = new EmpleadoBD();

    public ModificarEmpleado() {
        setTitle("Modificar Empleado");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(30, 20, 120, 20);
        add(lblId);

        txtId = new JTextField();
        txtId.setBounds(150, 20, 200, 20);
        add(txtId);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 60, 120, 20);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 60, 200, 20);
        add(txtNombre);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30, 100, 120, 20);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 100, 200, 20);
        add(txtUsuario);

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(30, 140, 120, 20);
        add(lblContrasena);

        txtContrasena = new JTextField();
        txtContrasena.setBounds(150, 140, 200, 20);
        add(txtContrasena);

        JLabel lblRol = new JLabel("Rol:");
        lblRol.setBounds(30, 180, 120, 20);
        add(lblRol);

        txtRol = new JTextField();
        txtRol.setBounds(150, 180, 200, 20);
        add(txtRol);

        JButton btnGuardar = new JButton("Guardar Cambios");
        btnGuardar.setBounds(120, 220, 150, 30);
        add(btnGuardar);

        btnGuardar.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                String nombre = txtNombre.getText();
                String usuario = txtUsuario.getText();
                String contrasena = txtContrasena.getText();
                String rol = txtRol.getText();

                if (empleadoBD.modificarEmpleado(id, nombre, usuario, contrasena, rol)) {
                    JOptionPane.showMessageDialog(this, "Empleado modificado.");
                    dispose();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al modificar.");
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "ID inválido.");
            }
        });
    }
}
