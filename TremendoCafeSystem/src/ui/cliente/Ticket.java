package ui.cliente;

import java.awt.*;
import javax.swing.*;

public class Ticket extends JFrame {

    private static final long serialVersionUID = 1L;

    public Ticket(int numeroPedido, double total) {
        setTitle("Ticket de Pedido - Tremendo Café");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setBounds(150, 150, 400, 250);
        setLayout(new BorderLayout(10, 10));

        JLabel lblGracias = new JLabel("<html><center>¡Gracias por tu pedido!<br/>Número de pedido: <b>" 
                                       + numeroPedido + "</b><br/>Total: $" + String.format("%.2f", total) + "</center></html>",
                                       SwingConstants.CENTER);
        lblGracias.setFont(new Font("Arial", Font.PLAIN, 16));
        add(lblGracias, BorderLayout.CENTER);

        JButton btnCerrar = new JButton("Cerrar");
        btnCerrar.addActionListener(e -> dispose());
        add(btnCerrar, BorderLayout.SOUTH);
    }
}
