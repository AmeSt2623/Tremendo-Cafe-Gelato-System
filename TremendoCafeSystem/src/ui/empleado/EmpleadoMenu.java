package ui.empleado;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;

import gestionDB.EmpleadoBD;
import datos.Empleado;

public class EmpleadoMenu extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    private Empleado empleado;  //Se guarda el empleado logeado

    /**
     * Constructor que recibe al empleado
     */
    public EmpleadoMenu(Empleado empleado) {
        this.empleado = empleado;

        setTitle("Menú empleado - " + empleado.getNombre());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 610, 440);

        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblTitulo = new JLabel("Menú del empleado");
        lblTitulo.setBounds(10, 0, 150, 20);
        contentPane.add(lblTitulo);

        JLabel lblBienvenida = new JLabel("Bienvenido: " + empleado.getNombre());
        lblBienvenida.setBounds(224, 0, 200, 20);
        contentPane.add(lblBienvenida);
        
        
        JButton btnSalida = new JButton("Registrar salida");
        btnSalida.setBounds(477, 367, 107, 23);
        contentPane.add(btnSalida);

        btnSalida.addActionListener(e -> {

            EmpleadoBD bd = new EmpleadoBD(); 
            boolean ok = bd.registrarSalida(empleado.getId());//error-Type mismatch: cannot convert from void to boolean

            if (ok) {
                JOptionPane.showMessageDialog(null,
                        "Salida registrada correctamente.\n¡Hasta luego, " + empleado.getNombre() + "!");

                // Regresa al menú principal al dar ok
                ui.Inicio inicio = new ui.Inicio();
                inicio.setVisible(true);
                dispose();
            }else {
                JOptionPane.showMessageDialog(null,
                        "No tienes una entrada registrada hoy o ya registraste tu salida.",
                        "No se puede registrar salida",
                        JOptionPane.ERROR_MESSAGE);
            }
        });


        // Aquí luego podrás agregar botones como:
        // - Registrar salida
        // - Ver asistencia
        // - Cerrar sesión
    }

    /**
     * Constructor vacío (solo para pruebas)
     */
    public EmpleadoMenu() {
        this(new Empleado()); // Evita errores si alguien llama al constructor vacío
    }
}

