package com.calculadora;

/** Implementa la resta de dos números. */
public final class Resta implements Operacion {

    @Override
    public String nombre() {
        return "resta";
    }

    @Override
    public double calcular(double a, double b) {
        return a - b;
    }
}