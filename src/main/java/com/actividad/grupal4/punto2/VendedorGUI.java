package com.actividad.grupal4.punto2;

import javax.swing.*;
import java.awt.*;

public class VendedorGUI extends JFrame {

    private JTextField campoNombre, campoApellidos, campoEdad;
    private JTextArea areaResultado;

    public VendedorGUI() {
        setTitle("Punto 2 - Vendedor");
        setSize(420, 380);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        JLabel labelNombre = new JLabel("Nombre:");
        labelNombre.setBounds(20, 20, 90, 25);
        contenedor.add(labelNombre);

        campoNombre = new JTextField();
        campoNombre.setBounds(120, 20, 250, 25);
        contenedor.add(campoNombre);

        JLabel labelApellidos = new JLabel("Apellidos:");
        labelApellidos.setBounds(20, 55, 90, 25);
        contenedor.add(labelApellidos);

        campoApellidos = new JTextField();
        campoApellidos.setBounds(120, 55, 250, 25);
        contenedor.add(campoApellidos);

        JLabel labelEdad = new JLabel("Edad:");
        labelEdad.setBounds(20, 90, 90, 25);
        contenedor.add(labelEdad);

        campoEdad = new JTextField();
        campoEdad.setBounds(120, 90, 250, 25);
        contenedor.add(campoEdad);

        JButton botonVerificar = new JButton("Verificar");
        botonVerificar.setBounds(100, 130, 110, 30);
        contenedor.add(botonVerificar);

        JButton botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setBounds(220, 130, 110, 30);
        contenedor.add(botonLimpiar);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 175, 370, 150);
        contenedor.add(scroll);

        botonVerificar.addActionListener(evento -> verificar());
        botonLimpiar.addActionListener(evento -> limpiar());
    }

    private void verificar() {
        try {
            String nombre = campoNombre.getText();
            String apellidos = campoApellidos.getText();
            int edad = Integer.parseInt(campoEdad.getText().trim());

            Vendedor vendedor = new Vendedor(nombre, apellidos);
            vendedor.verificarEdad(edad);
            areaResultado.setText(vendedor.toString());
        } catch (NumberFormatException ex) {
            areaResultado.setText("La edad debe ser un número entero.");
        } catch (IllegalArgumentException ex) {
            areaResultado.setText(ex.getMessage());
        }
    }

    private void limpiar() {
        campoNombre.setText("");
        campoApellidos.setText("");
        campoEdad.setText("");
        areaResultado.setText("");
    }
}
