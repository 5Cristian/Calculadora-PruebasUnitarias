package com.calculadora;

/** Implementa la multiplicación de dos números. */
public final class Multiplicacion implements Operacion {

    @Override
    public String nombre() {
        return "multiplicacion";
    }

    @Override
    public double calcular(double a, double b) {
        return a * b;
    }
}