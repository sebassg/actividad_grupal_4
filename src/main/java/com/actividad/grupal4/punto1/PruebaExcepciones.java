package com.actividad.grupal4.punto1;

import java.util.Scanner;
import java.util.function.Consumer;

public class PruebaExcepciones {

    static void dividir(double dividendo, double divisor, Consumer<String> salida) {
        try {
            double resultado = dividendo / divisor;
            if (Double.isInfinite(resultado)) {
                throw new ArithmeticException("/ by zero");
            }
            salida.accept("Resultado = " + resultado);
        } catch (ArithmeticException e) {
            salida.accept("Error: no se puede dividir por cero");
        }
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.print("Dividendo = ");
        double dividendo = teclado.nextDouble();
        System.out.print("Divisor = ");
        double divisor = teclado.nextDouble();
        dividir(dividendo, divisor, System.out::println);
    }
}
