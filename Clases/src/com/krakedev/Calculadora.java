package com.krakedev;

public class Calculadora {
	private int valor1;
	private int valor2;

	public int sumar (int valor1, int valor2) {
		int resultado;
		resultado = valor1 + valor2;
		return resultado;
	}

	public int restar (int valor1, int valor2) {
		int resultado;
		resultado = valor1 - valor2;
		return resultado;
	}

	public double multiplicar(double valor1, double valor2) {
        double producto = valor1 * valor2;
        return producto;
    }

	public double dividir(double dividendo, double divisor) {
        double cociente = dividendo / divisor;
        return cociente;
    }

	public double promediar(double valor1, double valor2, double valor3) {
        double suma = valor1 + valor2 + valor3;
        double promedio = suma / 3;
        return promedio;
    }

	public void mostrarResultado() {
        System.out.println("Ahorita no joven, Sali al almuerzo. Regreso en 15 minutos");
    }

	public int getValor1() {
		return valor1;
	}

	public void setValor1(int valor1) {
		this.valor1 = valor1;
	}

	public int getValor2() {
		return valor2;
	}

	public void setValor2(int valor2) {
		this.valor2 = valor2;
	}
}

