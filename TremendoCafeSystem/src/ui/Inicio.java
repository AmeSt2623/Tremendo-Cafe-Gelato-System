package ui;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import ui.admin.AdminLogin;
import ui.cliente.ClienteMenu;
import ui.empleado.EmpleadoLogin;
import javax.swing.ImageIcon;
import java.awt.Color;
import java.awt.Toolkit;



public class Inicio extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Inicio frame = new Inicio();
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
	public Inicio() {
		setIconImage(Toolkit.getDefaultToolkit().getImage("C:\\Users\\ameri_m4ke3r\\Downloads\\taza-de-cafe.png"));
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 612, 441);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(199, 147, 112));
		panel.setBounds(0, 0, 595, 401);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblBienvenidatTremendo = new JLabel("Seleccione su Usuario");
		lblBienvenidatTremendo.setForeground(new Color(255, 255, 255));
		lblBienvenidatTremendo.setFont(new Font("Franklin Gothic Demi Cond", Font.PLAIN, 22));
		lblBienvenidatTremendo.setBounds(206, 107, 200, 26);
		panel.add(lblBienvenidatTremendo);
		
		//botones
		JButton btnNewButton = new JButton("Administrador");
		btnNewButton.setFont(new Font("Beauty and the Dutch", Font.PLAIN, 15));
		btnNewButton.setBounds(40, 188, 131, 23);
		panel.add(btnNewButton);
		
		btnNewButton.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {

		        // ABRIR LA VENTANA DEL ADMIN
		        AdminLogin admin = new AdminLogin();
		        admin.setVisible(true);

		        // CERRAR ESTA VENTANA
		        dispose();
		    }
		});
		
		JButton btnNewButton_1 = new JButton("Empleado");
		btnNewButton_1.setFont(new Font("Beauty and the Dutch", Font.PLAIN, 15));
		btnNewButton_1.setBounds(243, 188, 131, 23);
		panel.add(btnNewButton_1);
		
		btnNewButton_1.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        EmpleadoLogin emp = new EmpleadoLogin();
		        emp.setVisible(true);
		        dispose();
		    }
		});
		
		JButton btnNewButton_2 = new JButton("Cliente");
		btnNewButton_2.setFont(new Font("Beauty and the Dutch", Font.PLAIN, 15));
		btnNewButton_2.setBounds(435, 188, 131, 23);
		panel.add(btnNewButton_2);
		
		JLabel lblNewLabel = new JLabel("Bienvenido a");
		lblNewLabel.setForeground(new Color(255, 255, 255));
		lblNewLabel.setFont(new Font("Script MT Bold", Font.PLAIN, 18));
		lblNewLabel.setBounds(248, 28, 93, 26);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Tremendo Cafe & Gelato");
		lblNewLabel_1.setForeground(new Color(255, 255, 255));
		lblNewLabel_1.setFont(new Font("Darling", Font.PLAIN, 34));
		lblNewLabel_1.setBounds(144, 48, 301, 58);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("");
		lblNewLabel_2.setIcon(new ImageIcon("C:\\Users\\ameri_m4ke3r\\Downloads\\Brown Backgrounds.jpg"));
		lblNewLabel_2.setBounds(0, 0, 595, 401);
		panel.add(lblNewLabel_2);
		
		btnNewButton_2.addActionListener(new ActionListener() {
		    public void actionPerformed(ActionEvent e) {
		        ClienteMenu cli = new ClienteMenu();
		        cli.setVisible(true);
		        dispose();
		    }
		});
	}
}
