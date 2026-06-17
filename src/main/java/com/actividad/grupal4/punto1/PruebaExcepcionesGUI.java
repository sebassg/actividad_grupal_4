package com.actividad.grupal4.punto1;

import javax.swing.*;
import java.awt.*;

public class PruebaExcepcionesGUI extends JFrame {

    private final JTextArea areaSalida;

    public PruebaExcepcionesGUI() {
        setTitle("Punto 1 - Prueba de Excepciones");
        setSize(480, 360);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));

        JScrollPane scroll = new JScrollPane(areaSalida);

        JButton botonEjecutar = new JButton("Ejecutar");
        JButton botonLimpiar = new JButton("Limpiar");

        botonEjecutar.addActionListener(evento -> {
            areaSalida.setText("");
            PruebaExcepciones.ejecutar(mensaje -> areaSalida.append(mensaje + "\n"));
        });

        botonLimpiar.addActionListener(evento -> areaSalida.setText(""));

        JPanel panelBotones = new JPanel();
        panelBotones.add(botonEjecutar);
        panelBotones.add(botonLimpiar);

        Container contenedor = getContentPane();
        contenedor.setLayout(new BorderLayout());
        contenedor.add(scroll, BorderLayout.CENTER);
        contenedor.add(panelBotones, BorderLayout.SOUTH);
    }
}
