package ui.admin;

import java.awt.EventQueue;
import javax.swing.*;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.sql.*;

import db.ConexionDB; 
import  gestionDB.AdminBD;

public class AdminLogin extends JFrame {

    private JPanel contentPane;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                AdminLogin frame = new AdminLogin();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public AdminLogin() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Login Administrador");
        lblTitulo.setFont(new Font("Constantia", Font.PLAIN, 20));
        lblTitulo.setBounds(110, 10, 250, 30);
        contentPane.add(lblTitulo);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(90, 70, 80, 20);
        contentPane.add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(160, 70, 150, 20);
        contentPane.add(txtUsuario);

        JLabel lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(70, 110, 80, 20);
        contentPane.add(lblPass);

        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 110, 150, 20);
        contentPane.add(txtPassword);

        JButton btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(170, 160, 100, 25);
        contentPane.add(btnEntrar);

        btnEntrar.addActionListener((ActionEvent e) -> {
            String usuario = txtUsuario.getText();
            String pass = new String(txtPassword.getPassword());

            if (AdminBD.loginAdmin(usuario, pass)) {
                JOptionPane.showMessageDialog(null, "Bienvenido Admin");
                new AdminMenu().setVisible(true);
                dispose();
            } else {
                JOptionPane.showMessageDialog(null, "Usuario o contraseña incorrectos");
            }
        });
    }
}

