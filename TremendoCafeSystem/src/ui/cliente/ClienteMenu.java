package ui.cliente;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import gestionDB.ProductoBD;
import datos.Producto;
import datos.ItemCarrito;

public class ClienteMenu extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JPanel panelFrio;
    private JPanel panelCaliente;
    private List<ItemCarrito> carrito; // Carrito del cliente

    public ClienteMenu() {
        carrito = new ArrayList<>(); // Inicializamos el carrito

        setTitle("Menú Cliente - Tremendo Café");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 600, 500);

        contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout(10, 10));
        setContentPane(contentPane);

        JLabel lblTitulo = new JLabel("Menú de Productos", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));
        contentPane.add(lblTitulo, BorderLayout.NORTH);

        // Panel principal con las categorías
        JPanel panelCategorias = new JPanel();
        panelCategorias.setLayout(new GridLayout(2, 1, 10, 10));
        contentPane.add(panelCategorias, BorderLayout.CENTER);

        // Panel FRÍOS con scroll
        panelFrio = new JPanel();
        panelFrio.setLayout(new BoxLayout(panelFrio, BoxLayout.Y_AXIS));
        JScrollPane scrollFrio = new JScrollPane(panelFrio);
        scrollFrio.setBorder(BorderFactory.createTitledBorder("Fríos"));
        panelCategorias.add(scrollFrio);

        // Panel CALIENTES con scroll
        panelCaliente = new JPanel();
        panelCaliente.setLayout(new BoxLayout(panelCaliente, BoxLayout.Y_AXIS));
        JScrollPane scrollCaliente = new JScrollPane(panelCaliente);
        scrollCaliente.setBorder(BorderFactory.createTitledBorder("Calientes"));
        panelCategorias.add(scrollCaliente);

        // Botón para abrir el carrito
        JButton btnCarrito = new JButton("Ver Carrito");
        btnCarrito.addActionListener(e -> {
            Carrito carritoVentana = new Carrito(carrito, "Cliente"); // Nombre ficticio
            carritoVentana.setVisible(true);
        });
        contentPane.add(btnCarrito, BorderLayout.SOUTH);

        // Cargar productos desde la base de datos
        cargarProductos();
    }

    private void cargarProductos() {
        ProductoBD bd = new ProductoBD();
        List<Producto> lista = bd.obtenerProductos();

        for (Producto p : lista) {
            JPanel productoPanel = new JPanel();
            productoPanel.setLayout(new BorderLayout(5, 5));
            productoPanel.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

            JLabel lblNombre = new JLabel("<html><b>" + p.getNombre() + "</b><br/>" + p.getDescripcion() + "</html>");
            lblNombre.setPreferredSize(new Dimension(350, 50));
            productoPanel.add(lblNombre, BorderLayout.CENTER);

            JButton btnAgregar = new JButton("Agregar");
            btnAgregar.addActionListener(e -> {
                Especificaciones spec = new Especificaciones(p, carrito);
                spec.setVisible(true);
            });
            productoPanel.add(btnAgregar, BorderLayout.EAST);

            if (p.getCategoria().equalsIgnoreCase("FRIO")) {
                panelFrio.add(productoPanel);
            } else {
                panelCaliente.add(productoPanel);
            }
        }

        panelFrio.revalidate();
        panelCaliente.revalidate();
    }
}
