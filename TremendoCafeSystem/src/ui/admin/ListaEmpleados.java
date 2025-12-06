package ui.admin;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import gestionDB.EmpleadoBD;
import datos.Empleado;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class ListaEmpleados extends JFrame {

    private JTable tabla;
    private EmpleadoBD empleadoBD = new EmpleadoBD();

    public ListaEmpleados() {
        setTitle("Lista de Empleados");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        // Crear tabla con modelo vacío 
        tabla = new JTable();
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // Cargar datos desde la BD
        cargarEmpleados();
    }

    private void cargarEmpleados() {

        List<Empleado> lista = new ArrayList<>();
        try {
            lista = empleadoBD.obtenerEmpleados();
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar empleados.");
            return;
        }

        String[] columnas = {"ID", "Código", "Nombre", "Rol", "Usuario"};
        DefaultTableModel modelo = new DefaultTableModel(columnas, 0);

        for (Empleado e : lista) {
            modelo.addRow(new Object[]{
                    e.getId(),
                    e.getCodigoEmpleado(),
                    e.getNombre(),
                    e.getRol(),
                    e.getUsuario()
            });
        }

        tabla.setModel(modelo);
        //boton para regresar al menu de administrador
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> {
            dispose(); 
            new AdminMenu().setVisible(true);
        });

        add(btnRegresar, BorderLayout.NORTH);

    
    }
}

