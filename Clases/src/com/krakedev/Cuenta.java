package com.krakedev;

public class Cuenta {
    // Atributos privados
    private String id;
    private String tipo;
    private double saldo;

    // Constructor que recibe solo el id
    public Cuenta(String id) {
        this.id = id;
        this.tipo = "A";
        this.saldo = 0.0;
    }

    // Constructor que recibe los tres atributos
    public Cuenta(String id, String tipo, double saldo) {
        this.id = id;
        this.tipo = tipo;
        this.saldo = saldo;
    }

    // Getter para id (sin setter para que sea inmutable)
    public String getId() {
        return id;
    }

    // Getter y Setter para tipo
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    // Getter y Setter para saldo
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    // Método imprimir con formato estándar
    public void imprimir() {
        System.out.println("********************");
        System.out.println("CUENTA");
        System.out.println("********************");
        System.out.println("Número de Cuenta: " + id);
        System.out.println("Tipo: " + tipo);
        System.out.println("Saldo: USD " + saldo);
        System.out.println("**********************");
    }

    // Método imprimirConMiEstilo con formato personalizado
    public void imprimirConMiEstilo() {
        System.out.println("┌─────────────────────────┐");
        System.out.println("│   INFORMACIÓN CUENTA    │");
        System.out.println("├─────────────────────────┤");
        System.out.println("│ Cuenta: " + String.format("%-15s", id) + "│");
        System.out.println("│ Tipo:   " + String.format("%-15s", tipo) + "│");
        System.out.println("│ Saldo:  USD " + String.format("%-8.2f", saldo) + "  │");
        System.out.println("└─────────────────────────┘");
    }
}