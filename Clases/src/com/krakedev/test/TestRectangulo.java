package com.krakedev.test;

import com.krakedev.Rectangulo;

public class TestRectangulo {

	public static void main(String[] args) {
		Rectangulo r1 = new Rectangulo(0, 0, 10, 5);
		Rectangulo r2 = new Rectangulo(8, 3, 0, 0);

		double areaR1;
		int areaR2;

		areaR1 = r1.calcularPerimetro();
		areaR2 = r2.calcularArea();

		System.out.println("El Perimetro de r1: " + areaR1);
		System.out.println("El Area de r2: " + areaR2);
	}

}