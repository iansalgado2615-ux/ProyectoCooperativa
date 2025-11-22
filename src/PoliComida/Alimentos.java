package Policomida;



import javax.swing.*;

import java.awt.*;



public class Alimentos extends JFrame {



    public Alimentos() {

        setTitle("Alimentos - POLICOMIDA");

        setSize(320, 600);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.WHITE);



        JLabel lblTitulo = new JLabel("ALIMENTOS", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));

        lblTitulo.setForeground(new Color(0, 0, 255));

        lblTitulo.setBounds(25, 30, 250, 30);

        add(lblTitulo);



        JTextField txtBuscar = new JTextField("Buscar alimentos");

        txtBuscar.setBounds(40, 80, 180, 30);

        add(txtBuscar);



        JButton btnBuscar = new JButton("🔍");

        btnBuscar.setBounds(225, 80, 35, 30);

        btnBuscar.setBackground(new Color(0, 153, 255));

        btnBuscar.setForeground(Color.WHITE);

        add(btnBuscar);



        JPanel panelProductos = new JPanel();

        panelProductos.setLayout(new GridLayout(0, 1, 5, 10));

        panelProductos.setBackground(Color.WHITE);



        JScrollPane scroll = new JScrollPane(panelProductos);

        scroll.setBounds(30, 130, 250, 340);

        scroll.setBorder(null);

        add(scroll);



        // Agregar productos

        agregarProducto(panelProductos, "Hamburguesa", 45.00);

        agregarProducto(panelProductos, "Papas Fritas", 30.00);

        agregarProducto(panelProductos, "Hot Dog", 35.00);

        agregarProducto(panelProductos, "Pizza Individual", 50.00);

        agregarProducto(panelProductos, "Taco", 20.00);

        agregarProducto(panelProductos, "Sandwich", 40.00);



        JButton btnRegresar = new JButton("Regresar");

        btnRegresar.setBounds(80, 520, 150, 35);

        btnRegresar.setBackground(new Color(255, 102, 102));

        btnRegresar.setForeground(Color.WHITE);

        btnRegresar.setFont(new Font("Arial", Font.BOLD, 14));

        add(btnRegresar);



        btnRegresar.addActionListener(e -> {

            // Aquí asumo que tienes una clase VentanaPrincipal para volver

            new VentanaPrincipal().setVisible(true);

            dispose();

        });

    }



    private void agregarProducto(JPanel panel, String nombre, double precio) {

        JPanel contenedor = new JPanel(new BorderLayout());

        contenedor.setBackground(new Color(245, 245, 245));

        contenedor.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));



        JLabel lblNombre = new JLabel(nombre);

        lblNombre.setFont(new Font("Arial", Font.BOLD, 14));



        JLabel lblPrecio = new JLabel(String.format("$%.2f", precio));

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



        // Acción para abrir personalizar pedido al dar clic en +

        btnAgregar.addActionListener(e -> {

            Producto producto = new Producto(nombre, precio);

            new PersonalizarPedido(producto).setVisible(true);

            dispose();

        });



        contenedor.add(panelTexto, BorderLayout.CENTER);

        contenedor.add(btnAgregar, BorderLayout.EAST);



        panel.add(contenedor);

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Alimentos alimentos = new Alimentos();

            alimentos.setVisible(true);

        });

    }

}
