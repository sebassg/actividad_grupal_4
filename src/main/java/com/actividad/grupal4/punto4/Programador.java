package com.actividad.grupal4.punto4;

public class Programador {

    String nombre;
    String apellidos;

    Programador(String nombre, String apellidos) {
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    @Override
    public String toString() {
        return nombre + " " + apellidos;
    }
}
