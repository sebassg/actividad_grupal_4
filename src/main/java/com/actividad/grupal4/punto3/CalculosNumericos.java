package com.actividad.grupal4.punto3;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.function.Consumer;

public class CalculosNumericos {

    static void calcularLogaritmoNeperiano(double valor, Consumer<String> salida) {
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
            }
            double resultado = Math.log(valor);
            salida.accept("Resultado = " + resultado);
        } catch (ArithmeticException e) {
            salida.accept("El valor debe ser un número positivo para calcular el logaritmo");
        } catch (InputMismatchException e) {
            salida.accept("El valor debe ser numérico para calcular el logaritmo");
        }
    }

    static void calcularRaizCuadrada(double valor, Consumer<String> salida) {
        try {
            if (valor < 0) {
                throw new ArithmeticException("El valor debe ser un número positivo");
            }
            double resultado = Math.sqrt(valor);
            salida.accept("Resultado = " + resultado);
        } catch (ArithmeticException e) {
            salida.accept("El valor debe ser un número positivo para calcular la raíz cuadrada");
        } catch (InputMismatchException e) {
            salida.accept("El valor debe ser numérico para calcular la raíz cuadrada");
        }
    }

    public static void main(String[] args) {
        System.out.print("Valor numérico = ");
        Scanner teclado = new Scanner(System.in);
        double valor = teclado.nextDouble();
        calcularLogaritmoNeperiano(valor, System.out::println);
        calcularRaizCuadrada(valor, System.out::println);
    }
}
