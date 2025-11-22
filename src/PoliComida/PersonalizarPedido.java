package Policomida;



import javax.swing.*;

import java.awt.*;

import java.util.ArrayList;

import java.util.List;



public class PersonalizarPedido extends JFrame {



    private Producto productoBase;



    public PersonalizarPedido(Producto productoBase) {

        this.productoBase = productoBase;



        setTitle("Personalizar Pedido");

        setSize(400, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(null);

        setLocationRelativeTo(null);

        getContentPane().setBackground(Color.WHITE);



        Font fuenteTitulo = new Font("Segoe UI", Font.BOLD, 22);

        Font fuenteSubtitulo = new Font("Segoe UI", Font.PLAIN, 14);

        Font fuenteTexto = new Font("Segoe UI", Font.PLAIN, 16);

        Font fuenteBoton = new Font("Segoe UI", Font.BOLD, 16);



        JLabel titulo = new JLabel("Personaliza tu pedido");

        titulo.setFont(fuenteTitulo);

        titulo.setBounds(90, 20, 250, 30);

        add(titulo);



        JLabel subtitulo = new JLabel("Selecciona los ingredientes que desees");

        subtitulo.setFont(fuenteSubtitulo);

        subtitulo.setBounds(60, 50, 300, 20);

        add(subtitulo);



        JCheckBox jitomate = new JCheckBox("Jitomate");

        JCheckBox cebolla = new JCheckBox("Cebolla");

        JCheckBox lechuga = new JCheckBox("Lechuga");

        JCheckBox mayonesa = new JCheckBox("Mayonesa");

        JCheckBox mostaza = new JCheckBox("Mostaza");

        JCheckBox catsup = new JCheckBox("Catsup");

        JCheckBox aguacate = new JCheckBox("Aguacate");

        JCheckBox queso = new JCheckBox("Queso");

        JCheckBox tocino = new JCheckBox("Tocino");



        JCheckBox[] ingredientes = {

            jitomate, cebolla, lechuga, mayonesa,

            mostaza, catsup, aguacate, queso, tocino

        };



        int y = 100;

        for (JCheckBox check : ingredientes) {

            check.setFont(fuenteTexto);

            check.setBackground(Color.WHITE);

            check.setFocusPainted(false);

            check.setBounds(60, y, 200, 25);

            add(check);

            y += 40;

        }



        JButton confirmar = new JButton("Confirmar");

        confirmar.setFont(fuenteBoton);

        confirmar.setBackground(new Color(0, 150, 0));

        confirmar.setForeground(Color.WHITE);

        confirmar.setFocusPainted(false);

        confirmar.setBorderPainted(false);

        confirmar.setBounds(60, 500, 120, 40);

        add(confirmar);



        JButton cancelar = new JButton("Cancelar");

        cancelar.setFont(fuenteBoton);

        cancelar.setBackground(new Color(200, 0, 0));

        cancelar.setForeground(Color.WHITE);

        cancelar.setFocusPainted(false);

        cancelar.setBorderPainted(false);

        cancelar.setBounds(220, 500, 120, 40);

        add(cancelar);



        JButton btnRegresar = new JButton("Regresar");

        btnRegresar.setFont(fuenteBoton);

        btnRegresar.setBackground(new Color(255, 140, 0));

        btnRegresar.setForeground(Color.WHITE);

        btnRegresar.setFocusPainted(false);

        btnRegresar.setBorderPainted(false);

        btnRegresar.setBounds(140, 560, 120, 40);

        add(btnRegresar);



        confirmar.addActionListener(e -> {

            List<String> ingredientesSeleccionados = new ArrayList<>();

            for (JCheckBox check : ingredientes) {

                if (check.isSelected()) {

                    ingredientesSeleccionados.add(check.getText());

                }

            }

            Producto productoPersonalizado = new Producto(

                    productoBase.getNombre(),

                    productoBase.getPrecio(),

                    ingredientesSeleccionados

            );

            CarritoDatos.agregarProducto(productoPersonalizado);



            JOptionPane.showMessageDialog(this, "Tu pedido se ha personalizado y agregado al carrito.");

            new Carrito().setVisible(true);

            dispose();

        });



        cancelar.addActionListener(e -> {

            new Alimentos().setVisible(true);

            dispose();

        });



        btnRegresar.addActionListener(e -> {

            new Alimentos().setVisible(true);

            dispose();

        });

    }



    public static void main(String[] args) {

        // Prueba con un producto simple

        Producto p = new Producto("Hamburguesa", 45.00);

        SwingUtilities.invokeLater(() -> new PersonalizarPedido(p).setVisible(true));

    }

}

