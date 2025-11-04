package com.scalian.main.service;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Tests de Calculadora con JUnit 5")
class CalculadoraTest {

    Calculadora calc;

    @BeforeEach
    void setUp() { calc = new Calculadora(); }

    @Nested
    @DisplayName("sumar()")
    class Sumar {

        @Test
        void suma_basica() {
            assertAll(
                    () -> assertEquals(5, calc.sumar(2, 3)),
                    () -> assertEquals(0, calc.sumar(-2, 2)),
                    () -> assertNotEquals(6, calc.sumar(2, 3))
            );
        }

        @ParameterizedTest(name = "{0} + {1} = {2}")
        @CsvSource({
                "1 , 2 , 3",
                "2, 3, 5",
                "-4, 10, 6",
                "0, 0, 0"
        })
        void suma_parametrizada(int a, int b, int esperado) {
            assertEquals(esperado, calc.sumar(a, b));
        }
    }

    @Nested
    @DisplayName("dividir()")
    class Dividir {

        @Test
        void division_entera() {
            assertAll(
                    () -> assertEquals(2, calc.dividir(6, 3)),
                    () -> assertEquals(0, calc.dividir(1, 2))
            );
        }

        @Test
        void division_por_cero_lanza() {
            assertThrows(ArithmeticException.class, () -> calc.dividir(1, 0));
        }
    }

    @Nested
    @DisplayName("factorial()")
    class Factorial {

        @Test
        void factorial_basico() {
            assertAll(
                    () -> assertEquals(1, calc.factorial(0)),
                    () -> assertEquals(1, calc.factorial(1)),
                    () -> assertEquals(120, calc.factorial(5))
            );
        }

        @Test
        void factorial_negativo_lanza() {
            assertThrows(IllegalArgumentException.class, () -> calc.factorial(-1));
        }
    }
}
