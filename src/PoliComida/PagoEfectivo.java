package Policomida;



import java.awt.*;

import java.awt.event.*;

import javax.swing.*;

import java.io.*;

import java.awt.image.BufferedImage;

import javax.imageio.ImageIO;



// Librerías Barcode4J

import org.krysalis.barcode4j.impl.code128.Code128Bean;

import org.krysalis.barcode4j.output.bitmap.BitmapCanvasProvider;

import org.krysalis.barcode4j.HumanReadablePlacement;



public class PagoEfectivo extends JFrame {



    private JLabel lblCodigo;



    public PagoEfectivo() {

        setTitle("Pago en Efectivo");

        setSize(340, 500);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(null);

        getContentPane().setBackground(Color.white);



        JLabel lblTitulo = new JLabel("PAGO EN EFECTIVO", SwingConstants.CENTER);

        lblTitulo.setFont(new Font("Arial", Font.BOLD, 20));

        lblTitulo.setForeground(new Color(0, 0, 255));

        lblTitulo.setBounds(40, 20, 250, 30);

        add(lblTitulo);



        JLabel lblIndicacion = new JLabel("<html>Confirma tu pago en efectivo para generar el código de barras.</html>", SwingConstants.CENTER);

        lblIndicacion.setFont(new Font("Arial", Font.PLAIN, 14));

        lblIndicacion.setBounds(30, 70, 270, 50);

        add(lblIndicacion);



        JButton btnConfirmar = new JButton("Confirmar Pago");

        btnConfirmar.setBackground(new Color(0, 153, 255));

        btnConfirmar.setForeground(Color.WHITE);

        btnConfirmar.setFont(new Font("Arial", Font.BOLD, 14));

        btnConfirmar.setBounds(90, 140, 150, 40);

        add(btnConfirmar);



        lblCodigo = new JLabel("", SwingConstants.CENTER);

        lblCodigo.setBounds(40, 200, 250, 200);

        add(lblCodigo);



        JLabel lblResultado = new JLabel("", SwingConstants.CENTER);

        lblResultado.setFont(new Font("Arial", Font.PLAIN, 13));

        lblResultado.setBounds(30, 420, 270, 30);

        add(lblResultado);



        // Acción del botón

        btnConfirmar.addActionListener(new ActionListener() {

            public void actionPerformed(ActionEvent e) {

                try {

                    String ruta = generarCodigoBarras();

                    // Mostrar la imagen generada

                    ImageIcon icono = new ImageIcon(ImageIO.read(new File(ruta)));

                    Image imagenEscalada = icono.getImage().getScaledInstance(250, 80, Image.SCALE_SMOOTH);

                    lblCodigo.setIcon(new ImageIcon(imagenEscalada));

                    lblResultado.setText("✔ Código generado correctamente.");

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(null, "Error al generar el código: " + ex.getMessage());

                }

            }

        });

    }



    // Método para generar el código de barras con texto legible

    private String generarCodigoBarras() throws IOException {

        String codigo = "POLICOMIDA-" + System.currentTimeMillis();



        Code128Bean bean = new Code128Bean();

        bean.setModuleWidth(0.3);

        bean.setBarHeight(15);

        bean.setFontName("Arial");

        bean.setFontSize(4.0);

        bean.setMsgPosition(HumanReadablePlacement.HRP_BOTTOM);



        File outputFile = new File("codigo_barras.png");

        try (OutputStream out = new FileOutputStream(outputFile)) {

            BitmapCanvasProvider canvas = new BitmapCanvasProvider(

                out, "image/png", 300, BufferedImage.TYPE_BYTE_BINARY, false, 0);

            bean.generateBarcode(canvas, codigo);

            canvas.finish();

        }



        return outputFile.getAbsolutePath();

    }



    public static void main(String[] args) {

        PagoEfectivo ventana = new PagoEfectivo();

        ventana.setVisible(true);

    }

}