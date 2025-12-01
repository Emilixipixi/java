package com.krakedev.test;

import com.krakedev.Cuenta;

public class TestCuenta {
    public static void main(String[] args) {
        // Creo el objeto Cuenta y lo referencio con cuenta1
        Cuenta cuenta1 = new Cuenta("03476");
        // Coloco un valor de saldo en la cuenta1
        cuenta1.setSaldo(675);
        
        // Creo el objeto Cuenta y lo referencio con cuenta2
        Cuenta cuenta2 = new Cuenta("03476", "C", 98);
        
        // Creo el objeto Cuenta y lo referencio con cuenta3
        Cuenta cuenta3 = new Cuenta("03476");
        // Modifico el tipo de cuenta
        cuenta3.setTipo("C");
        
        // Imprimo cuenta1, cuenta2 y cuenta3
        System.out.println("--------Valores Iniciales---------");
        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();
        
        System.out.println("--------Valores modificados---------");
        // Modificar el saldo de la cuenta1 a 444
        cuenta1.setSaldo(444);
        // Modificar el saldo de la cuenta3 a 567
        cuenta3.setSaldo(567);
        // Modificar el tipo de la cuenta2 a D
        cuenta2.setTipo("D");
        // Imprimir los nuevos valores de cuenta1, cuenta2 y cuenta3
        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();
        
        // Crear una cuenta4 utilizando el constructor que recibe el Id
        Cuenta cuenta4 = new Cuenta("0987");
        cuenta4.setSaldo(10);
        
        // Crear una cuenta5 utilizando el constructor que recibe los tres parámetros
        Cuenta cuenta5 = new Cuenta("0557", "C", 10);
        
        // Crear una cuenta6 utilizando cualquier constructor
        Cuenta cuenta6 = new Cuenta("0666");
        
        // Imprimir los valores de cuenta4, cuenta5 y cuenta6
        System.out.println("--------Cuentas 4, 5 y 6---------");
        cuenta4.imprimirConMiEstilo();
        cuenta5.imprimirConMiEstilo();
        cuenta6.imprimirConMiEstilo();
    }
}