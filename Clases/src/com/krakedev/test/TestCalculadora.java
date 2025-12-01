package com.krakedev.test;

import com.krakedev.Calculadora;

public class TestCalculadora {

    public static void main(String[] args) {
        Calculadora calcu;
        int resultadoSuma;
        int resultadoResta;

        // Crear objeto
        calcu = new Calculadora();

        // Prueba sumar y restar
        resultadoSuma = calcu.sumar(5, 3);
        resultadoResta = calcu.restar(10, 3);

        System.out.println("Resultado Suma: " + resultadoSuma);
        System.out.println("Resultado Resta: " + resultadoResta);

        // Prueba de multiplicar
        double resultMultiplicar = calcu.multiplicar(10, 5);
        System.out.println("Multiplicar= " + resultMultiplicar);

        // Prueba de dividir
        double resultDividir = calcu.dividir(10, 2);
        System.out.println("Dividir= " + resultDividir);

        // Prueba de promediar
        double resultPromediar = calcu.promediar(10, 8, 9);
        System.out.println("Promedio= " + resultPromediar);

        // Prueba de mostrarResultado
        calcu.mostrarResultado();
    }
}