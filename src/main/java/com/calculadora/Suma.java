package com.calculadora;

/** Implementa la suma de dos números. */
public final class Suma implements Operacion {

    @Override
    public String nombre() {
        return "suma";
    }

    @Override
    public double calcular(double a, double b) {
        return a + b;
    }
}