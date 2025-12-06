package ui.admin;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JButton;

import ui.Inicio;

public class AdminMenu extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            try {
                AdminMenu frame = new AdminMenu();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }

    public AdminMenu() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 450, 300);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        setContentPane(contentPane);
        contentPane.setLayout(null);

        JLabel lblNewLabel = new JLabel("Menú de Administrador");
        lblNewLabel.setBounds(150, 10, 200, 20);
        contentPane.add(lblNewLabel);

        // productos

        JButton btnAgregarProducto = new JButton("Agregar Producto");
        btnAgregarProducto.setBounds(31, 68, 140, 26);
        contentPane.add(btnAgregarProducto);

        btnAgregarProducto.addActionListener(e -> {
            new AgregarProducto().setVisible(true);
        });

        JButton btnModificarProducto = new JButton("Modificar Producto");
        btnModificarProducto.setBounds(31, 102, 140, 23);
        contentPane.add(btnModificarProducto);

        
        btnModificarProducto.addActionListener(e -> {
            new ModificarProducto().setVisible(true);
        });

        JButton btnEliminarProducto = new JButton("Eliminar Producto");
        btnEliminarProducto.setBounds(31, 136, 140, 23);
        contentPane.add(btnEliminarProducto);

        
        btnEliminarProducto.addActionListener(e -> {
            new EliminarProducto().setVisible(true);
            
        });
        
        JButton btnListaProd = new JButton("Ver productos");
        btnListaProd.setBounds(31, 170, 140, 20);
        getContentPane().add(btnListaProd);

        btnListaProd.addActionListener(e -> {
            new ListaProductos().setVisible(true);
        });


        // empleados

        JButton btnAgregarEmpleado = new JButton("Agregar Empleado");
        btnAgregarEmpleado.setBounds(262, 68, 140, 23);
        contentPane.add(btnAgregarEmpleado);
        btnAgregarEmpleado.addActionListener(e -> new AgregarEmpleado().setVisible(true));

        JButton btnModificarEmpleado = new JButton("Modificar Empleado");
        btnModificarEmpleado.setBounds(262, 102, 140, 23);
        contentPane.add(btnModificarEmpleado);
        btnModificarEmpleado.addActionListener(e -> new ModificarEmpleado().setVisible(true));

        JButton btnEliminarEmpleado = new JButton("Eliminar Empleado");
        btnEliminarEmpleado.setBounds(262, 136, 140, 23);
        contentPane.add(btnEliminarEmpleado);
        btnEliminarEmpleado.addActionListener(e -> new EliminarEmpleado().setVisible(true));
        
        JButton btnVerEmpleados = new JButton("Ver Empleados");
        btnVerEmpleados.setBounds(262, 170, 140, 26);
        getContentPane().add(btnVerEmpleados);

        btnVerEmpleados.addActionListener(e -> new ListaEmpleados().setVisible(true));


        // cerrar secion

        JButton btnCerrar = new JButton("Cerrar Sesión");
        btnCerrar.setBounds(152, 206, 132, 23);
        contentPane.add(btnCerrar);

        btnCerrar.addActionListener(e -> {
            new Inicio().setVisible(true);
            dispose();
        });

        JLabel lblProductos = new JLabel("Productos");
        lblProductos.setBounds(72, 44, 100, 14);
        contentPane.add(lblProductos);

        JLabel lblEmpleados = new JLabel("Empleados");
        lblEmpleados.setBounds(299, 44, 100, 14);
        contentPane.add(lblEmpleados);
    }
}

