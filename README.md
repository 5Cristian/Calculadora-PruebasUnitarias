# Calculadora

Implementación en Java de una calculadora orientada a objetos con las operaciones `Suma`, `Resta`, `Multiplicacion` y `Division`. Incluye pruebas unitarias con JUnit 5 y un `App` de ejemplo.

## Requisitos

- Java 17+
- Apache Maven 3.9+

## Uso rápido

```bash
mvn clean package
java -cp target/calculadora-0.1.0.jar com.calculadora.App
```

## Pruebas

```bash
mvn test
```

## Estructura

- `src/main/java/com/calculadora/` contiene las clases principales (`Calculadora`, `Operacion`, `Suma`, `Resta`, `Multiplicacion`, `Division`, `App`).
- `src/test/java/com/calculadora/CalculadoraTest.java` valida las operaciones básicas y la extensibilidad de la calculadora.