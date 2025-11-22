package Policomida;



import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import java.awt.Color;






public class VentanaPrincipal extends JFrame {



    public VentanaPrincipal() {

        setTitle("POLICOMIDA");

        setSize(340, 630);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.white);



        // === BOTÓN CARRITO (icono superior izquierdo) ===

        ImageIcon iconoCarrito = new ImageIcon("src/Policomida/logo_carrito.png");

        Image imgCarrito = iconoCarrito.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

        JButton btnCarrito = new JButton(new ImageIcon(imgCarrito));

        btnCarrito.setBounds(25, 25, 40, 40);

        btnCarrito.setBackground(Color.WHITE);

        btnCarrito.setBorderPainted(false);

        btnCarrito.setFocusPainted(false);

        add(btnCarrito);



        // === TÍTULO ===

        JLabel lblTitulo = new JLabel("POLICOMIDA", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        lblTitulo.setForeground(new Color(0, 0, 255));

        lblTitulo.setBounds(60, 30, 200, 40);

        add(lblTitulo);



        // === BOTÓN SALIR (icono superior derecho) ===

        ImageIcon iconoCerrar = new ImageIcon("src/Policomida/logo_salir.png");

        Image imgCerrar = iconoCerrar.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);

        JButton btnCerrar = new JButton(new ImageIcon(imgCerrar));

        btnCerrar.setBounds(270, 35, 30, 30);

        btnCerrar.setBackground(Color.WHITE);

        btnCerrar.setBorderPainted(false);

        btnCerrar.setFocusPainted(false);

        add(btnCerrar);



        // === LOGO CENTRAL ===

        ImageIcon logo = new ImageIcon("src/Policomida/logo_policomida.png");

        Image img = logo.getImage().getScaledInstance(160, 160, Image.SCALE_SMOOTH);

        JLabel lblLogo = new JLabel(new ImageIcon(img));

        lblLogo.setBounds(70, 130, 180, 180);

        add(lblLogo);



        // === BOTONES PRINCIPALES ===

        JButton btnAlimentos = new JButton("Alimentos");

        btnAlimentos.setBackground(new Color(0, 153, 255));

        btnAlimentos.setForeground(Color.WHITE);

        btnAlimentos.setFont(new Font("Arial", Font.BOLD, 14));

        btnAlimentos.setBounds(75, 350, 150, 40);

        add(btnAlimentos);



        JButton btnBebidas = new JButton("Bebidas");

        btnBebidas.setBackground(new Color(0, 153, 255));

        btnBebidas.setForeground(Color.WHITE);

        btnBebidas.setFont(new Font("Arial", Font.BOLD, 14));

        btnBebidas.setBounds(75, 410, 150, 40);

        add(btnBebidas);



        // === PIE DE PÁGINA ===

        JLabel lblPie = new JLabel("Bienvenido a POLICOMIDA", SwingConstants.CENTER);

        lblPie.setFont(new Font("Arial", Font.PLAIN, 12));

        lblPie.setForeground(Color.GRAY);

        lblPie.setBounds(25, 580, 250, 30);

        add(lblPie);



        // === ACCIONES ===

        btnAlimentos.addActionListener(e -> {

            new Alimentos().setVisible(true);

            dispose();

        });



        btnBebidas.addActionListener(e -> {

            new Bebidas().setVisible(true);

            dispose();

        });



        btnCarrito.addActionListener(e -> {

            new Carrito().setVisible(true);

            dispose();

        });



        btnCerrar.addActionListener(e -> System.exit(0));

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));

    }

}