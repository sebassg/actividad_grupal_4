package com.actividad.grupal4.punto4;

import javax.swing.*;
import java.awt.*;

public class EquipoMaratonProgramacionGUI extends JFrame {

    private JTextField campoNombreEquipo, campoUniversidad, campoLenguaje;
    private JTextField campoNombreProgramador, campoApellidosProgramador;
    private JTextArea areaResultado;

    private EquipoMaratonProgramacion equipoActual;

    public EquipoMaratonProgramacionGUI() {
        setTitle("Punto 4 - Equipo Maratón de Programación");
        setSize(480, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        Container contenedor = getContentPane();
        contenedor.setLayout(null);

        JLabel labelNombreEquipo = new JLabel("Nombre equipo:");
        labelNombreEquipo.setBounds(20, 15, 130, 25);
        contenedor.add(labelNombreEquipo);

        campoNombreEquipo = new JTextField();
        campoNombreEquipo.setBounds(160, 15, 290, 25);
        contenedor.add(campoNombreEquipo);

        JLabel labelUniversidad = new JLabel("Universidad:");
        labelUniversidad.setBounds(20, 50, 130, 25);
        contenedor.add(labelUniversidad);

        campoUniversidad = new JTextField();
        campoUniversidad.setBounds(160, 50, 290, 25);
        contenedor.add(campoUniversidad);

        JLabel labelLenguaje = new JLabel("Lenguaje:");
        labelLenguaje.setBounds(20, 85, 130, 25);
        contenedor.add(labelLenguaje);

        campoLenguaje = new JTextField();
        campoLenguaje.setBounds(160, 85, 290, 25);
        contenedor.add(campoLenguaje);

        JButton botonCrearEquipo = new JButton("Crear equipo");
        botonCrearEquipo.setBounds(160, 120, 150, 30);
        contenedor.add(botonCrearEquipo);

        JLabel labelNombreProgramador = new JLabel("Nombre integrante:");
        labelNombreProgramador.setBounds(20, 165, 130, 25);
        contenedor.add(labelNombreProgramador);

        campoNombreProgramador = new JTextField();
        campoNombreProgramador.setBounds(160, 165, 290, 25);
        contenedor.add(campoNombreProgramador);

        JLabel labelApellidosProgramador = new JLabel("Apellidos integrante:");
        labelApellidosProgramador.setBounds(20, 200, 130, 25);
        contenedor.add(labelApellidosProgramador);

        campoApellidosProgramador = new JTextField();
        campoApellidosProgramador.setBounds(160, 200, 290, 25);
        contenedor.add(campoApellidosProgramador);

        JButton botonAgregarProgramador = new JButton("Agregar programador");
        botonAgregarProgramador.setBounds(140, 235, 190, 30);
        contenedor.add(botonAgregarProgramador);

        areaResultado = new JTextArea();
        areaResultado.setEditable(false);
        areaResultado.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(areaResultado);
        scroll.setBounds(20, 280, 430, 160);
        contenedor.add(scroll);

        botonCrearEquipo.addActionListener(evento -> crearEquipo());
        botonAgregarProgramador.addActionListener(evento -> agregarProgramador());
    }

    private void crearEquipo() {
        String nombreEquipo = campoNombreEquipo.getText();
        String universidad = campoUniversidad.getText();
        String lenguaje = campoLenguaje.getText();

        equipoActual = new EquipoMaratonProgramacion(nombreEquipo, universidad, lenguaje);
        areaResultado.setText("Equipo creado: " + nombreEquipo + " (" + universidad + ", " + lenguaje + ")\n");
    }

    private void agregarProgramador() {
        if (equipoActual == null) {
            areaResultado.append("Primero crea el equipo.\n");
            return;
        }
        try {
            String nombre = campoNombreProgramador.getText();
            String apellidos = campoApellidosProgramador.getText();

            EquipoMaratonProgramacion.validarCampo(nombre);
            EquipoMaratonProgramacion.validarCampo(apellidos);

            Programador programador = new Programador(nombre, apellidos);
            equipoActual.anadir(programador);

            areaResultado.append("Programador agregado: " + programador + "\n");
            campoNombreProgramador.setText("");
            campoApellidosProgramador.setText("");
        } catch (Exception ex) {
            areaResultado.append(ex.getMessage() + "\n");
        }
    }
}
