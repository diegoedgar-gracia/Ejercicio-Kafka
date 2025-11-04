package com.scalian.main.service;

public class Calculadora {

    public int sumar(int a, int b) {
        return a + b;
    }

    public int restar(int a, int b) {
        return a - b;
    }

    public int multiplicar(int a, int b) {
        return a * b;
    }

    public int dividir(int a, int b) {
        if (b == 0) throw new ArithmeticException("division by zero");
        return a / b;
    }

    /** Ejemplo para tests con límites */
    public long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n must be >= 0");
        long r = 1;
        for (int i = 2; i <= n; i++) r *= i;
        return r;
    }
}
