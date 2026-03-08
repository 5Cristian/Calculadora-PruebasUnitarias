package com.calculadora;

/** Contrato para cualquier operación aritmética de dos operandos. */
public interface Operacion {
    String nombre();

    double calcular(double a, double b);
}