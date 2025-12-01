package com.krakedev.test;

import com.krakedev.Cuadrado;

public class TestCuadrado {

	public static void main(String[] args) {
        // Crear un cuadrado
        Cuadrado cuadrado = new Cuadrado();

        // Asignar un lado
        cuadrado.setLado(3);

        // Calcular el área
        double area = cuadrado.calcularArea();
        System.out.println("Área del cuadrado: " + area);

        // Calcular el perímetro
        double perimetro = cuadrado.calcularPerimetro();
        System.out.println("Perímetro del cuadrado: " + perimetro);

	}

}