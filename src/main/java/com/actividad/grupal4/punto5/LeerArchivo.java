package com.actividad.grupal4.punto5;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.function.Consumer;

public class LeerArchivo {

    static void leer(String nombreArchivo, Consumer<String> salida) {
        FileInputStream archivo;
        InputStreamReader conversor;
        BufferedReader filtro;
        String linea;
        try {
            archivo = new FileInputStream(nombreArchivo);
            conversor = new InputStreamReader(archivo);
            filtro = new BufferedReader(conversor);
            linea = filtro.readLine();
            while (linea != null) {
                salida.accept(linea);
                linea = filtro.readLine();
            }
            filtro.close();
        } catch (IOException e) {
            salida.accept("No se pudo leer el archivo.");
        }
    }

    public static void main(String[] args) {
        String nombreArchivo = "C:/prueba.txt";
        leer(nombreArchivo, System.out::println);
    }
}
