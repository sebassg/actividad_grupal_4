package com.actividad.grupal4.punto1;

import javax.swing.*;
import java.awt.*;

public class PruebaExcepcionesGUI extends JFrame {

    private JTextField campoDividendo;
    private JTextField campoDivisor;
    private JTextArea areaSalida;

    public PruebaExcepcionesGUI() {
        setTitle("Punto 1 - División con manejo de excepciones");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        JLabel labelDividendo = new JLabel("Dividendo:");
        labelDividendo.setBounds(20, 20, 120, 25);
        contenedor.add(labelDividendo);

        campoDividendo = new JTextField();
        campoDividendo.setBounds(150, 20, 220, 25);
        contenedor.add(campoDividendo);

        JLabel labelDivisor = new JLabel("Divisor:");
        labelDivisor.setBounds(20, 55, 120, 25);
        contenedor.add(labelDivisor);

        campoDivisor = new JTextField();
        campoDivisor.setBounds(150, 55, 220, 25);
        contenedor.add(campoDivisor);

        JButton botonDividir = new JButton("Dividir");
        botonDividir.setBounds(100, 95, 110, 30);
        contenedor.add(botonDividir);

        JButton botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setBounds(220, 95, 110, 30);
        contenedor.add(botonLimpiar);

        areaSalida = new JTextArea();
        areaSalida.setEditable(false);
        areaSalida.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaSalida);
        scroll.setBounds(20, 140, 370, 140);
        contenedor.add(scroll);

        botonDividir.addActionListener(evento -> dividir());
        botonLimpiar.addActionListener(evento -> limpiar());
    }

    private void dividir() {
        areaSalida.setText("");
        try {
            double dividendo = Double.parseDouble(campoDividendo.getText().trim());
            double divisor = Double.parseDouble(campoDivisor.getText().trim());
            PruebaExcepciones.dividir(dividendo, divisor, mensaje -> areaSalida.append(mensaje + "\n"));
        } catch (NumberFormatException ex) {
            areaSalida.setText("El dividendo y el divisor deben ser numéricos.");
        }
    }

    private void limpiar() {
        campoDividendo.setText("");
        campoDivisor.setText("");
        areaSalida.setText("");
    }
}
