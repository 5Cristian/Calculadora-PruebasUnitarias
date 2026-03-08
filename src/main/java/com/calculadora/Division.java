package com.calculadora;

/** Implementa la división de dos números controlando división por cero. */
public final class Division implements Operacion {

    @Override
    public String nombre() {
        return "division";
    }

    @Override
    public double calcular(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("No se puede dividir entre cero");
        }
        return a / b;
    }
}