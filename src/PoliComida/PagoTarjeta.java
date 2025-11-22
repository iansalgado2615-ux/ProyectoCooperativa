package Policomida;



import javax.swing.*;

import javax.swing.text.*;

import java.awt.*;

import java.sql.Connection;

import java.sql.PreparedStatement;

import java.sql.SQLException;



public class PagoTarjeta extends JFrame {



    public PagoTarjeta() {

        setTitle("Pago con Tarjeta");

        setSize(400, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        setLocationRelativeTo(null);



        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 22);

        Font fuenteTexto = new Font("Segoe UI", Font.PLAIN, 16);

        Font fuenteBoton = new Font("Segoe UI", Font.BOLD, 16);



        JLabel titulo = new JLabel("Pago con Tarjeta");

        titulo.setFont(fuenteTitulo);

        titulo.setBounds(100, 30, 250, 30);

        add(titulo);



        // === NOMBRE DEL TITULAR ===

        JLabel lblTitular = new JLabel("Nombre del titular:");

        lblTitular.setFont(fuenteTexto);

        lblTitular.setBounds(50, 110, 200, 25);

        add(lblTitular);



        JTextField txtTitular = new JTextField();

        txtTitular.setFont(fuenteTexto);

        txtTitular.setBounds(50, 140, 300, 35);

        add(txtTitular);



        // === NÚMERO DE TARJETA ===

        JLabel lblNumero = new JLabel("Número de tarjeta:");

        lblNumero.setFont(fuenteTexto);

        lblNumero.setBounds(50, 190, 200, 25);

        add(lblNumero);



        JTextField txtNumero = new JTextField();

        txtNumero.setFont(fuenteTexto);

        txtNumero.setBounds(50, 220, 300, 35);

        add(txtNumero);



        // Limitar número de tarjeta a 16 dígitos numéricos

        ((AbstractDocument) txtNumero.getDocument()).setDocumentFilter(new DocumentFilter() {

            @Override

            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)

                    throws BadLocationException {

                if (string != null && string.matches("\\d+") &&

                        fb.getDocument().getLength() + string.length() <= 16) {

                    super.insertString(fb, offset, string, attr);

                }

            }



            @Override

            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)

                    throws BadLocationException {

                if (text != null && text.matches("\\d+") &&

                        fb.getDocument().getLength() - length + text.length() <= 16) {

                    super.replace(fb, offset, length, text, attrs);

                }

            }

        });



        // === FECHA DE VENCIMIENTO ===

        JLabel lblFecha = new JLabel("Fecha de vencimiento:");

        lblFecha.setFont(fuenteTexto);

        lblFecha.setBounds(50, 270, 300, 25);

        add(lblFecha);



        String[] meses = {"01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12"};

        JComboBox<String> cmbMes = new JComboBox<>(meses);

        cmbMes.setFont(fuenteTexto);

        cmbMes.setBounds(50, 300, 80, 35);

        add(cmbMes);



        int anioActual = java.time.Year.now().getValue();

        String[] anios = new String[10];

        for (int i = 0; i < 10; i++) {

            anios[i] = String.valueOf(anioActual + i);

        }



        JComboBox<String> cmbAnio = new JComboBox<>(anios);

        cmbAnio.setFont(fuenteTexto);

        cmbAnio.setBounds(150, 300, 100, 35);

        add(cmbAnio);



        // === CVV ===

        JLabel lblCVV = new JLabel("CVV:");

        lblCVV.setFont(fuenteTexto);

        lblCVV.setBounds(270, 270, 100, 25);

        add(lblCVV);



        JTextField txtCVV = new JTextField();

        txtCVV.setFont(fuenteTexto);

        txtCVV.setBounds(270, 300, 80, 35);

        add(txtCVV);



        // Limitar CVV a 3 dígitos numéricos

        ((AbstractDocument) txtCVV.getDocument()).setDocumentFilter(new DocumentFilter() {

            @Override

            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr)

                    throws BadLocationException {

                if (string != null && string.matches("\\d+") &&

                        fb.getDocument().getLength() + string.length() <= 3) {

                    super.insertString(fb, offset, string, attr);

                }

            }



            @Override

            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs)

                    throws BadLocationException {

                if (text != null && text.matches("\\d+") &&

                        fb.getDocument().getLength() - length + text.length() <= 3) {

                    super.replace(fb, offset, length, text, attrs);

                }

            }

        });



        // === BOTONES ===

        JButton btnPagar = new JButton("Pagar");

        btnPagar.setFont(fuenteBoton);

        btnPagar.setBackground(new Color(0, 150, 0));

        btnPagar.setForeground(Color.WHITE);

        btnPagar.setBounds(60, 500, 120, 40);

        add(btnPagar);



        JButton btnCancelar = new JButton("Cancelar");

        btnCancelar.setFont(fuenteBoton);

        btnCancelar.setBackground(new Color(200, 0, 0));

        btnCancelar.setForeground(Color.WHITE);

        btnCancelar.setBounds(220, 500, 120, 40);

        add(btnCancelar);



        JButton btnRegresar = new JButton("Regresar");

        btnRegresar.setFont(fuenteBoton);

        btnRegresar.setBackground(new Color(255, 140, 0));

        btnRegresar.setForeground(Color.WHITE);

        btnRegresar.setBounds(140, 560, 120, 40);

        add(btnRegresar);



        // === VALIDACIÓN Y ACCIONES ===

        btnPagar.addActionListener(e -> {

            String titular = txtTitular.getText().trim();

            String numero = txtNumero.getText().trim();

            String cvv = txtCVV.getText().trim();



            if (titular.isEmpty() || numero.isEmpty() || cvv.isEmpty()) {

                JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.");

                return;

            }



            if (!numero.matches("\\d{16}")) {

                JOptionPane.showMessageDialog(this, "El número de tarjeta debe tener 16 dígitos numéricos.");

                return;

            }



            if (!cvv.matches("\\d{3}")) {

                JOptionPane.showMessageDialog(this, "El CVV debe tener 3 dígitos numéricos.");

                return;

            }



            String mes = (String) cmbMes.getSelectedItem();

            String anio = (String) cmbAnio.getSelectedItem();

            String fecha = mes + "/" + anio;



            // Insertar en la base de datos

            try (Connection conn = Conexion.getConexion()) {

                String sql = "INSERT INTO PagoTarjeta (Titular, NumeroTarjeta, FechaVencimiento, CVV) VALUES (?, ?, ?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {

                    ps.setString(1, titular);

                    ps.setString(2, numero);

                    ps.setString(3, fecha);

                    ps.setString(4, cvv);



                    int filas = ps.executeUpdate();

                    if (filas > 0) {

                        JOptionPane.showMessageDialog(this,

                                "Pago exitoso\n\nTitular: " + titular + "\nTarjeta: **** **** **** " + numero.substring(12)

                                + "\nVencimiento: " + fecha);



                        new ConfirmacionTarjeta().setVisible(true);

                        dispose();

                    } else {

                        JOptionPane.showMessageDialog(this, "Error al procesar el pago.");

                    }

                }

            } catch (SQLException ex) {

                JOptionPane.showMessageDialog(this, "Error al guardar la información del pago: " + ex.getMessage());

            }

        });



        btnCancelar.addActionListener(e -> {

            new Carrito().setVisible(true);

            dispose();

        });



        btnRegresar.addActionListener(e -> {

            new Carrito().setVisible(true);

            dispose();

        });

    }



    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new PagoTarjeta().setVisible(true));

    }

}

