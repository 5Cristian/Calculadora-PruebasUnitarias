package com.calculadora;

/** Punto de entrada simple para demostrar la calculadora. */
public final class App {

    private App() {}

    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        double a = 10;
        double b = 5;
        System.out.println("Suma: " + calculadora.calcular("suma", a, b));
        System.out.println("Resta: " + calculadora.calcular("resta", a, b));
        System.out.println("Multiplicacion: " + calculadora.calcular("multiplicacion", a, b));
        System.out.println("Division: " + calculadora.calcular("division", a, b));
    }
}