package com.actividad.grupal4.punto5;

import javax.swing.*;
import java.awt.*;
import java.io.File;

public class LeerArchivoGUI extends JFrame {

    private JTextField campoRuta;
    private JTextArea areaContenido;

    public LeerArchivoGUI() {
        setTitle("Punto 5 - Leer Archivo");
        setSize(620, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        JLabel labelRuta = new JLabel("Ruta del archivo:");
        labelRuta.setBounds(20, 15, 120, 25);
        contenedor.add(labelRuta);

        campoRuta = new JTextField();
        campoRuta.setBounds(140, 15, 300, 25);
        contenedor.add(campoRuta);

        JButton botonExaminar = new JButton("Examinar...");
        botonExaminar.setBounds(450, 15, 110, 25);
        contenedor.add(botonExaminar);

        JButton botonLeer = new JButton("Leer archivo");
        botonLeer.setBounds(230, 50, 140, 30);
        contenedor.add(botonLeer);

        areaContenido = new JTextArea();
        areaContenido.setEditable(false);
        areaContenido.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaContenido);
        scroll.setBounds(20, 95, 560, 280);
        contenedor.add(scroll);

        botonExaminar.addActionListener(evento -> examinar());
        botonLeer.addActionListener(evento -> leerArchivo());
    }

    private void examinar() {
        JFileChooser selector = new JFileChooser();
        int seleccion = selector.showOpenDialog(this);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File archivo = selector.getSelectedFile();
            campoRuta.setText(archivo.getAbsolutePath());
        }
    }

    private void leerArchivo() {
        areaContenido.setText("");
        String ruta = campoRuta.getText().trim();
        LeerArchivo.leer(ruta, linea -> areaContenido.append(linea + "\n"));
    }
}
