package Policomida;



import javax.swing.*;

import java.awt.*;



public class Bebidas extends JFrame {



    public Bebidas() {

        setTitle("Bebidas - POLICOMIDA");

        setSize(320, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);



        JLabel lblTitulo = new JLabel("BEBIDAS", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        lblTitulo.setForeground(new Color(0, 0, 255));

        lblTitulo.setBounds(25, 30, 250, 30);

        add(lblTitulo);



        JTextField txtBuscar = new JTextField("Buscar bebidas");

        txtBuscar.setBounds(40, 80, 180, 30);

        add(txtBuscar);



        JButton btnBuscar = new JButton("🔍");

        btnBuscar.setBounds(225, 80, 35, 30);

        btnBuscar.setBackground(new Color(0, 153, 255));

        btnBuscar.setForeground(Color.WHITE);

        add(btnBuscar);



        JPanel panelProductos = new JPanel(new GridLayout(0, 1, 5, 10));

        panelProductos.setBackground(Color.WHITE);



        JScrollPane scroll = new JScrollPane(panelProductos);

        scroll.setBounds(30, 130, 250, 300);

        scroll.setBorder(null);

        add(scroll);



        // === PRODUCTOS ===

        agregarProducto(panelProductos, "Agua Natural", "$15.00");

        agregarProducto(panelProductos, "Coca-Cola", "$25.00");

        agregarProducto(panelProductos, "Jugo de Naranja", "$20.00");

        agregarProducto(panelProductos, "Café Caliente", "$18.00");

        agregarProducto(panelProductos, "Té Helado", "$22.00");



        // === BOTÓN REGRESAR ===

        JButton btnRegresar = new JButton("Regresar");

        btnRegresar.setBounds(80, 450, 150, 35);

        btnRegresar.setBackground(new Color(255, 102, 102));

        btnRegresar.setForeground(Color.WHITE);

        btnRegresar.setFont(new Font("Arial", Font.BOLD, 14));

        add(btnRegresar);



        btnRegresar.addActionListener(e -> {

            new VentanaPrincipal().setVisible(true);

            dispose();

        });

    }



    // === MÉTODO PARA AGREGAR PRODUCTOS ===

    private void agregarProducto(JPanel panel, String nombre, String precio) {

        JPanel contenedor = new JPanel(new BorderLayout());

        contenedor.setBackground(new Color(245, 245, 245));

        contenedor.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));



        JLabel lblNombre = new JLabel(nombre);

        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));



        JLabel lblPrecio = new JLabel(precio);

        lblPrecio.setFont(new Font("Arial", Font.PLAIN, 13));

        lblPrecio.setForeground(new Color(0, 128, 0));



        JPanel panelTexto = new JPanel(new GridLayout(2, 1));

        panelTexto.setBackground(new Color(245, 245, 245));

        panelTexto.add(lblNombre);

        panelTexto.add(lblPrecio);



        JButton btnAgregar = new JButton("+");

        btnAgregar.setFont(new Font("Arial", Font.BOLD, 16));

        btnAgregar.setBackground(new Color(0, 153, 255));

        btnAgregar.setForeground(Color.WHITE);

        btnAgregar.setFocusPainted(false);

        btnAgregar.setPreferredSize(new Dimension(50, 40));



        btnAgregar.addActionListener(e -> {

            double precioNum = Double.parseDouble(precio.replace("$", "").replace(",", ""));

            Producto p = new Producto(nombre, precioNum);

            CarritoDatos.agregarProducto(p);

            // Abrir carrito actualizado

            new Carrito().setVisible(true);

            dispose();

        });



        contenedor.add(panelTexto, BorderLayout.CENTER);

        contenedor.add(btnAgregar, BorderLayout.EAST);

        panel.add(contenedor);

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new Bebidas().setVisible(true));

    }

}

