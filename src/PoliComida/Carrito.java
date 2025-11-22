package Policomida;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Carrito extends JFrame {

    private JPanel panelProductos;
    private JLabel lblTotal;

   
    public Carrito() {
        setTitle("Carrito - POLICOMIDA");
        setSize(300, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("CARRITO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(0, 0, 255));
        lblTitulo.setBounds(25, 30, 250, 30);
        add(lblTitulo);

        JLabel lblProducto = new JLabel("Producto");
        lblProducto.setFont(new Font("Arial", Font.BOLD, 14));
        lblProducto.setBounds(40, 80, 100, 30);
        add(lblProducto);

        JLabel lblPrecio = new JLabel("Precio");
        lblPrecio.setFont(new Font("Arial", Font.BOLD, 14));
        lblPrecio.setBounds(180, 80, 60, 30);
        add(lblPrecio);

        panelProductos = new JPanel();
        panelProductos.setLayout(new BoxLayout(panelProductos, BoxLayout.Y_AXIS));
        panelProductos.setBounds(40, 110, 220, 300);
        panelProductos.setBackground(Color.WHITE);
        JScrollPane scroll = new JScrollPane(panelProductos);
        scroll.setBounds(40, 110, 220, 300);
        scroll.setBorder(null);
        add(scroll);

        JSeparator sep = new JSeparator();
        sep.setBounds(30, 420, 240, 2);
        add(sep);

        lblTotal = new JLabel("Total: $0.00", SwingConstants.RIGHT);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblTotal.setForeground(new Color(0, 0, 255));
        lblTotal.setBounds(120, 430, 130, 30);
        add(lblTotal);

        JButton btnConfirmar = new JButton("Confirmar Pago");
        btnConfirmar.setBounds(70, 480, 160, 40);
        btnConfirmar.setBackground(new Color(0, 153, 255));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnConfirmar);

        JButton btnSeguir = new JButton("Seguir Comprando");
        btnSeguir.setBounds(60, 530, 180, 40);
        btnSeguir.setBackground(new Color(0, 153, 255));
        btnSeguir.setForeground(Color.WHITE);
        btnSeguir.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnSeguir);

        JButton btnRegresar = new JButton("Regresar");
        btnRegresar.setBounds(80, 580, 140, 40);
        btnRegresar.setBackground(new Color(255, 102, 102));
        btnRegresar.setForeground(Color.WHITE);
        btnRegresar.setFont(new Font("Arial", Font.BOLD, 14));
        add(btnRegresar);

        // Cargar productos del carrito desde la base de datos
        cargarProductosDelCarrito();

        // Acciones botones
        btnConfirmar.addActionListener(e -> {
            Object[] options = {"Pago con Tarjeta", "Pago en Efectivo"};
            int opcion = JOptionPane.showOptionDialog(this, "Selecciona método de pago:",
                    "Método de Pago",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null, options, options[0]);

            if (opcion == 0) {
                new PagoTarjeta().setVisible(true);
                dispose();
            } else if (opcion == 1) {
                new PagoEfectivo().setVisible(true);
                dispose();
            }
        });

        btnSeguir.addActionListener(e -> {
            new VentanaPrincipal().setVisible(true);
            dispose();
        });

        btnRegresar.addActionListener(e -> {
            new VentanaPrincipal().setVisible(true);
            dispose();
        });
    }

    private void cargarProductosDelCarrito() {
        panelProductos.removeAll();
        List<Producto> productos = obtenerProductosDelCarrito();
        double total = 0;

        for (Producto p : productos) {
            JLabel lblItem = new JLabel(p.getNombre() + " ........... $" + p.getPrecio());
            lblItem.setFont(new Font("Arial", Font.PLAIN, 14));
            panelProductos.add(lblItem);
            total += p.getPrecio();
        }
        panelProductos.revalidate();
        panelProductos.repaint();

        lblTotal.setText(String.format("Total: $%.2f", total));
    }

    private List<Producto> obtenerProductosDelCarrito() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT producto, precio FROM dbo.[Carrito]";  // Aquí el esquema y tabla exacta

        try (Connection conn = Conexion.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                String nombre = rs.getString("producto");
                double precio = rs.getDouble("precio");
                lista.add(new Producto(nombre, precio));
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error al cargar productos del Carrito: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
        return lista;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Carrito().setVisible(true));
    }
}

