package ui.admin;

import javax.swing.*;
import java.awt.event.ActionEvent;
import gestionDB.EmpleadoBD;

public class AgregarEmpleado extends JFrame {

    private JTextField txtNombre;
    private JTextField txtCodigo;
    private JTextField txtUsuario;
    private JTextField txtContrasena;

    private EmpleadoBD empleadoBD = new EmpleadoBD();

    public AgregarEmpleado() {
        setTitle("Agregar Empleado");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setLayout(null);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 30, 120, 20);
        getContentPane().add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(150, 30, 200, 20);
        getContentPane().add(txtNombre);

        JLabel lblCodigo = new JLabel("Código Generado:");
        lblCodigo.setBounds(30, 70, 120, 20);
        getContentPane().add(lblCodigo);

        txtCodigo = new JTextField();
        txtCodigo.setBounds(150, 70, 200, 20);
        txtCodigo.setEditable(false);
        getContentPane().add(txtCodigo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30, 110, 120, 20);
        getContentPane().add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 110, 200, 20);
        txtUsuario.setEditable(false);
        getContentPane().add(txtUsuario);

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(30, 150, 120, 20);
        getContentPane().add(lblContrasena);

        txtContrasena = new JTextField();
        txtContrasena.setBounds(150, 150, 200, 20);
        txtContrasena.setEditable(false);
        getContentPane().add(txtContrasena);

        JButton btnGenerar = new JButton("Generar Datos");
        btnGenerar.setBounds(60, 200, 130, 25);
        getContentPane().add(btnGenerar);

        JButton btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(220, 200, 130, 25);
        getContentPane().add(btnGuardar);

        // BOTÓN GENERAR DATOS
        btnGenerar.addActionListener((ActionEvent e) -> {
            String nombre = txtNombre.getText().trim();

            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Ingresa el nombre primero.");
                return;
            }

            // Generar código
            String codigo = empleadoBD.generarCodigoEmpleado();// error aqui- The method generarCodigoEmpleado() is undefined for the type EmpleadoBD
            txtCodigo.setText(codigo);

            // Generar usuario (nombre sin espacios en minúsculas)
            txtUsuario.setText(nombre.toLowerCase().replace(" ", ""));

            // Contraseña igual al código
            txtContrasena.setText(codigo);
        });

        // BOTÓN GUARDAR
        btnGuardar.addActionListener((ActionEvent e) -> {
            if (txtCodigo.getText().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Primero genera los datos.");
                return;
            }

            boolean creado = empleadoBD.crearEmpleadoConDatos(// error aqui- The method crearEmpleadoConDatos(String, String, String, String) is undefined for the type EmpleadoBD
                    txtCodigo.getText(),
                    txtNombre.getText(),
                    txtUsuario.getText(),
                    txtContrasena.getText()
            );

            if (creado) {
                JOptionPane.showMessageDialog(null, "Empleado registrado correctamente.");
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Error al registrar empleado.");
            }
        });
    }
}


