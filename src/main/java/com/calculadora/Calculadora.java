package com.calculadora;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/** Calculadora que registra operaciones por nombre y las ejecuta bajo demanda. */
public final class Calculadora {

    private final Map<String, Operacion> operaciones = new LinkedHashMap<>();

    public Calculadora() {
        registrar(new Suma());
        registrar(new Resta());
        registrar(new Multiplicacion());
        registrar(new Division());
    }

    /** Registra o reemplaza una operación disponible. */
    public void registrar(Operacion operacion) {
        operaciones.put(operacion.nombre(), operacion);
    }

    /** Devuelve los nombres de operaciones disponibles. */
    public Set<String> operacionesDisponibles() {
        return Collections.unmodifiableSet(operaciones.keySet());
    }

    /** Ejecuta la operación indicada con los operandos dados. */
    public double calcular(String nombreOperacion, double a, double b) {
        if (nombreOperacion == null) {
            throw new IllegalArgumentException("El nombre de la operación no puede ser nulo");
        }
        String normalizado = nombreOperacion.trim().toLowerCase(Locale.ROOT);
        Operacion operacion = operaciones.get(normalizado);
        if (operacion == null) {
            throw new IllegalArgumentException("Operación no soportada: " + nombreOperacion);
        }
        return operacion.calcular(a, b);
    }
}