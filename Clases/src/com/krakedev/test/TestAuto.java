package com.krakedev.test;

import com.krakedev.Auto;

public class TestAuto {

	public static void main(String[] args) {

		 // Instanciar dos autos con constructor con parámetros
        Auto auto1 = new Auto("Toyota", 2020, 15000.50);
        Auto auto2 = new Auto("Chevrolet", 2018, 12000.75);

        // Mostrar valores en consola
        System.out.println("=== AUTO 1 ===");
        System.out.println("Marca: " + auto1.getMarca());
        System.out.println("Año: " + auto1.getAnio());
        System.out.println("Precio: " + auto1.getPrecio());

        System.out.println("\n=== AUTO 2 ===");
        System.out.println("Marca: " + auto2.getMarca());
        System.out.println("Año: " + auto2.getAnio());
        System.out.println("Precio: " + auto2.getPrecio());

	}

}