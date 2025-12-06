package ui.empleado;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JOptionPane;
import javax.swing.border.EmptyBorder;

import datos.Empleado;
import gestionDB.EmpleadoBD;
import ui.Inicio;

public class EmpleadoLogin extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTextField txtUsuario;
    private JPasswordField txtContrasena;

    /**
     * Launch the application.
     */
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            public void run() {
                try {
                    EmpleadoLogin frame = new EmpleadoLogin();
                    frame.setVisible(true);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }

    /**
     * Create the frame.
     */
    public EmpleadoLogin() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 614, 445);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Iniciar sesión como empleado");
        lblTitulo.setBounds(238, 11, 200, 14);
        contentPane.add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(166, 89, 80, 20);
        contentPane.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(256, 89, 150, 20);
        contentPane.add(txtUsuario);
        txtUsuario.setColumns(10);

        JLabel lblContrasena = new JLabel("Contraseña:");
        lblContrasena.setBounds(157, 162, 80, 20);
        contentPane.add(lblContrasena);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(256, 162, 150, 20);
        contentPane.add(txtContrasena);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(282, 231, 100, 25);
        contentPane.add(btnEntrar);

     // Acción del botón ENTRAR
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String usuario = txtUsuario.getText();
                String contrasena = new String(txtContrasena.getPassword());

                EmpleadoBD bd = new EmpleadoBD();
                Empleado emp = bd.loginEmpleado(usuario, contrasena);

                if (emp != null) {
                	
                	// Valida que no haya registrado ya su entrada y salida hoy
                	if (bd.asistenciaCompletaHoy(emp.getId())) {
                	    JOptionPane.showMessageDialog(null, "Ya registraste tu entrada y salida el día de hoy.\nNos vemos mañana, " + emp.getNombre() + "!");
                	    return; 
                	}


                    if (emp.getRol().equals("ADMIN")) {
                        JOptionPane.showMessageDialog(null,
                                "Este usuario pertenece al ADMINISTRADOR. Usa el login de administrador.");
                        return;
                    }

                    // Registra entrada en la tabla asistencia
                    bd.registrarEntrada(emp.getId(), emp.getNombre());

                    JOptionPane.showMessageDialog(null,
                            "Bienvenido/a " + emp.getNombre() + 
                            "\nTu entrada ha sido registrada.");

                    // Pasar el empleado al menú
                    EmpleadoMenu menu = new EmpleadoMenu(emp);
                    menu.setVisible(true);
                    dispose();
                }
                else {
                    JOptionPane.showMessageDialog(null,
                            "Usuario o contraseña incorrectos, Intentalo otra vez",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });



        JButton btnVolver = new JButton("Volver");
        btnVolver.setBounds(10, 372, 89, 23);
        contentPane.add(btnVolver);

        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Inicio inicio = new Inicio();
                inicio.setVisible(true);
                dispose();
            }
        });
    }
}
