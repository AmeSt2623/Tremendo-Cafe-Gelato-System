package ui.cliente;

import java.awt.*;
import javax.swing.*;
import datos.Producto;
import datos.ItemCarrito;
import java.util.List;

public class Especificaciones extends JFrame {

    private static final long serialVersionUID = 1L;
    private Producto producto;
    private JComboBox<String> comboTamaño;
    private JComboBox<String> comboLeche;
    private JTextField txtNotas;
    private List<ItemCarrito> carrito; // referencia al carrito actual

    public Especificaciones(Producto p, List<ItemCarrito> carrito) {
        this.producto = p;
        this.carrito = carrito;

        setTitle("Especificaciones - " + p.getNombre());
        setSize(400, 300);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(5, 2, 5, 5));

        add(new JLabel("Producto: " + p.getNombre()));
        add(new JLabel(""));

        add(new JLabel("Tamaño:"));
        comboTamaño = new JComboBox<>(new String[]{"Chico", "Mediano", "Grande"});
        add(comboTamaño);

        add(new JLabel("Tipo de leche:"));
        comboLeche = new JComboBox<>(new String[]{"Entera", "Deslactosada"});
        add(comboLeche);

        add(new JLabel("Notas adicionales:"));
        txtNotas = new JTextField();
        add(txtNotas);

        JButton btnAgregar = new JButton("Agregar al carrito");
        add(btnAgregar);

        btnAgregar.addActionListener(e -> {
            String tamaño = (String) comboTamaño.getSelectedItem();
            String leche = (String) comboLeche.getSelectedItem();
            String notas = txtNotas.getText();

            double precioFinal = calcularPrecio(tamaño);

            ItemCarrito item = new ItemCarrito(producto.getNombre(), tamaño, leche, notas, precioFinal);//error- The constructor ItemCarrito(String, String, String, String, double) is undefined
            carrito.add(item);

            JOptionPane.showMessageDialog(this, "Producto agregado al carrito!");
            dispose();
        });
    }

    private double calcularPrecio(String tamaño) {
        double precio = producto.getPrecio();
        switch (tamaño) {
            case "Mediano": precio *= 1.2; break;
            case "Grande": precio *= 1.5; break;
        }
        return Math.round(precio * 100.0) / 100.0; 
    }
}




