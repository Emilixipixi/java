package com.krakedev.test;

import com.krakedev.Producto;

public class TestProducto {

	public static void main(String[] args) {
		// Crear 3 variables de tipo Producto
        Producto productoA;
        Producto productoB;
        Producto productoC;

        // Instanciar los 3 objetos con constructor con parámetros
        productoA = new Producto("Paracetamol", "Analgesico", 2.50, 30);
        productoB = new Producto("Ibuprofeno", "Antiinflamatorio", 3.10, 20);
        productoC = new Producto("Vitamina C", "Suplemento vitamínico", 1.75, 50);

        // Mostrar valores en pantalla
        System.out.println("=== PRODUCTO A ===");
        System.out.println("Nombre: " + productoA.getNombre());
        System.out.println("Descripción: " + productoA.getDescripcion());
        System.out.println("Precio: " + productoA.getPrecio());
        System.out.println("Stock Actual: " + productoA.getStockActual());

        System.out.println("\n=== PRODUCTO B ===");
        System.out.println("Nombre: " + productoB.getNombre());
        System.out.println("Descripción: " + productoB.getDescripcion());
        System.out.println("Precio: " + productoB.getPrecio());
        System.out.println("Stock Actual: " + productoB.getStockActual());

        System.out.println("\n=== PRODUCTO C ===");
        System.out.println("Nombre: " + productoC.getNombre());
        System.out.println("Descripción: " + productoC.getDescripcion());
        System.out.println("Precio: " + productoC.getPrecio());
        System.out.println("Stock Actual: " + productoC.getStockActual());
	}

}