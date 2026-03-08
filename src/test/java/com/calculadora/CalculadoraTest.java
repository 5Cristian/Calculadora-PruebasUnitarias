package com.calculadora;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CalculadoraTest {

    private Calculadora calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new Calculadora();
    }

    @Test
    void sumaFunciona() {
        // Arrange
        double a = 5;
        double b = 3;

        // Act
        double resultado = calculadora.calcular("suma", a, b);

        // Assert
        assertEquals(8, resultado);
    }

    @Test
    void restaFunciona() {
        double a = 5;
        double b = 3;

        double resultado = calculadora.calcular("resta", a, b);

        assertEquals(2, resultado);
    }

    @Test
    void multiplicacionFunciona() {
        double a = 5;
        double b = 3;

        double resultado = calculadora.calcular("multiplicacion", a, b);

        assertEquals(15, resultado);
    }

    @Test
    void divisionFunciona() {
        double a = 9;
        double b = 3;

        double resultado = calculadora.calcular("division", a, b);

        assertEquals(3, resultado);
    }

    @Test
    void divisionPorCeroLanzaExcepcion() {
        double a = 1;
        double b = 0;

        ArithmeticException ex = assertThrows(
                ArithmeticException.class,
                () -> calculadora.calcular("division", a, b));

        assertEquals("No se puede dividir entre cero", ex.getMessage());
    }

    @Test
    void normalizaNombreOperacion() {
        String operacion = "  SuMa  ";
        double a = 1;
        double b = 2;

        double resultado = calculadora.calcular(operacion, a, b);

        assertEquals(3, resultado);
    }

    @Test
    void errorCuandoOperacionNoExiste() {
        String operacionInexistente = "potencia";
        double a = 2;
        double b = 3;

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> calculadora.calcular(operacionInexistente, a, b));

        assertTrue(ex.getMessage().contains("potencia"));
    }

    @Test
    void sePuedeRegistrarOperacionNueva() {
        Operacion potencia = new Operacion() {
            @Override
            public String nombre() {
                return "potencia";
            }

            @Override
            public double calcular(double a, double b) {
                return Math.pow(a, b);
            }
        };

        calculadora.registrar(potencia);

        double resultado = calculadora.calcular("potencia", 2, 3);

        assertEquals(8, resultado);
    }
}