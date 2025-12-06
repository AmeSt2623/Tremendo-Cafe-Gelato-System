package ui.cliente;

import java.awt.*;
import javax.swing.*;
import java.util.List;
import java.util.ArrayList;
import datos.ItemCarrito; 
import gestionDB.PedidoDB;

public class Carrito extends JFrame {

    private static final long serialVersionUID = 1L;
    private JPanel contentPane;
    private JTable tablaCarrito;
    private List<ItemCarrito> listaItems; 
    private double total;

    public Carrito(List<ItemCarrito> carritoItems, String clienteNombre) {
        this.listaItems = new ArrayList<>(carritoItems);
        this.total = calcularTotal();

        setTitle("Carrito - Tremendo Café");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(150, 150, 500, 400);
        contentPane = new JPanel();
        contentPane.setLayout(new BorderLayout(10, 10));
        setContentPane(contentPane);

        // Tabla del carrito
        String[] columnas = {"Producto", "Tamaño", "Leche", "Precio"};
        Object[][] datos = new Object[listaItems.size()][4];
        for (int i = 0; i < listaItems.size(); i++) {
            ItemCarrito item = listaItems.get(i);
            datos[i][0] = item.getNombre();
            datos[i][1] = item.getTamano();
            datos[i][2] = item.getTipoLeche();
            datos[i][3] = String.format("%.2f", item.getPrecio());
        }

        tablaCarrito = new JTable(datos, columnas);
        JScrollPane scroll = new JScrollPane(tablaCarrito);
        contentPane.add(scroll, BorderLayout.CENTER);

        // Panel de botones
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 10));

        // Botón Pagar
        JButton btnPagar = new JButton("Pagar");
        btnPagar.addActionListener(e -> {
            PedidoDB pedidoDB = new PedidoDB(); 
            int numeroPedido = pedidoDB.guardarPedido(clienteNombre, listaItems, total);

            Ticket ticket = new Ticket(numeroPedido, total);
            ticket.setVisible(true);

            listaItems.clear();
            dispose(); 
        });
        panelBotones.add(btnPagar);

        // Botón Regresar
        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.addActionListener(e -> {
            ClienteMenu menu = new ClienteMenu(); 
            menu.setVisible(true);
            dispose(); 
        });
        panelBotones.add(btnRegresar);

        contentPane.add(panelBotones, BorderLayout.SOUTH);
    }

    private double calcularTotal() {
        double suma = 0;
        for (ItemCarrito item : listaItems) {
            suma += item.getPrecio();
        }
        return suma;
    }
}



