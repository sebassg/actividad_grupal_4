package com.actividad.grupal4.punto3;

import javax.swing.*;
import java.awt.*;

public class CalculosNumericosGUI extends JFrame {

    private JTextField campoValor;
    private JTextArea areaResultado;

    public CalculosNumericosGUI() {
        setTitle("Punto 3 - Cálculos Numéricos");
        setSize(420, 320);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        JLabel labelValor = new JLabel("Valor numérico:");
        labelValor.setBounds(20, 20, 120, 25);
        contenedor.add(labelValor);

        campoValor = new JTextField();
        campoValor.setBounds(150, 20, 220, 25);
        contenedor.add(campoValor);

        JButton botonCalcular = new JButton("Calcular");
        botonCalcular.setBounds(100, 60, 110, 30);
        contenedor.add(botonCalcular);

        JButton botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setBounds(220, 60, 110, 30);
        contenedor.add(botonLimpiar);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 105, 370, 150);
        contenedor.add(scroll);

        botonCalcular.addActionListener(evento -> calcular());
        botonLimpiar.addActionListener(evento -> limpiar());
    }

    private void calcular() {
        areaResultado.setText("");
        try {
            double valor = Double.parseDouble(campoValor.getText().trim());
            CalculosNumericos.calcularLogaritmoNeperiano(valor, mensaje -> areaResultado.append(mensaje + "\n"));
            CalculosNumericos.calcularRaizCuadrada(valor, mensaje -> areaResultado.append(mensaje + "\n"));
        } catch (NumberFormatException ex) {
            areaResultado.setText("El valor debe ser numérico.");
        }
    }

    private void limpiar() {
        campoValor.setText("");
        areaResultado.setText("");
    }
}
