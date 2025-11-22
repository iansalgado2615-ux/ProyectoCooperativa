package Policomida;



import javax.swing.*;

import java.awt.*;

import java.util.Random;



public class ConfirmacionTarjeta extends JFrame {



    public ConfirmacionTarjeta() {

        setTitle("Confirmación de Pago - POLICOMIDA");

        setSize(300, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);



        // === Generar número de orden aleatorio ===

        String numeroOrden = generarNumeroOrden();



        JLabel lblTitulo = new JLabel("PAGO REALIZADO", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        lblTitulo.setForeground(new Color(0, 0, 255));

        lblTitulo.setBounds(25, 100, 250, 30);

        add(lblTitulo);



        JLabel lblMensaje = new JLabel("Tu pago se ha completado con éxito", SwingConstants.CENTER);

        lblMensaje.setFont(new Font("Arial", Font.PLAIN, 13));

        lblMensaje.setBounds(25, 140, 250, 20);

        add(lblMensaje);



        JLabel lblOrden = new JLabel("Número de orden: " + numeroOrden, SwingConstants.CENTER);

        lblOrden.setFont(new Font("Arial", Font.BOLD, 16));

        lblOrden.setForeground(new Color(0, 0, 255));

        lblOrden.setBounds(25, 180, 250, 30);

        add(lblOrden);



        JSeparator sep = new JSeparator();

        sep.setBounds(30, 230, 240, 2);

        add(sep);



        JLabel lblPregunta = new JLabel("¿Deseas realizar otra compra?", SwingConstants.CENTER);

        lblPregunta.setFont(new Font("Arial", Font.PLAIN, 14));

        lblPregunta.setBounds(25, 270, 250, 30);

        add(lblPregunta);



        JButton btnSi = new JButton("Sí");

        btnSi.setBounds(60, 320, 70, 40);

        btnSi.setBackground(new Color(0, 153, 255));

        btnSi.setForeground(Color.WHITE);

        btnSi.setFont(new Font("Arial", Font.BOLD, 14));

        add(btnSi);



        JButton btnSalir = new JButton("Salir");

        btnSalir.setBounds(160, 320, 80, 40);

        btnSalir.setBackground(new Color(255, 102, 102));

        btnSalir.setForeground(Color.WHITE);

        btnSalir.setFont(new Font("Arial", Font.BOLD, 14));

        add(btnSalir);



        JButton btnRegresar = new JButton("Regresar");

        btnRegresar.setBounds(100, 380, 100, 40);

        btnRegresar.setBackground(new Color(255, 140, 0));

        btnRegresar.setForeground(Color.WHITE);

        btnRegresar.setFont(new Font("Arial", Font.BOLD, 14));

        add(btnRegresar);



        JLabel lblGracias = new JLabel("¡Gracias por tu compra!", SwingConstants.CENTER);

        lblGracias.setFont(new Font("Arial", Font.ITALIC, 12));

        lblGracias.setForeground(Color.GRAY);

        lblGracias.setBounds(25, 500, 250, 20);

        add(lblGracias);



        // === ACCIONES ===

        btnSi.addActionListener(e -> {

            new VentanaPrincipal().setVisible(true);

            dispose();

        });



        btnSalir.addActionListener(e -> System.exit(0));



        btnRegresar.addActionListener(e -> {

            new Carrito().setVisible(true);

            dispose();

        });

    }



    // === MÉTODO PARA GENERAR NÚMERO DE ORDEN ===

    private String generarNumeroOrden() {

        Random random = new Random();

        int numero = 100000 + random.nextInt(900000); // genera un número de 6 dígitos

        return "ORD-" + numero;

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new ConfirmacionTarjeta().setVisible(true));

    }

}
