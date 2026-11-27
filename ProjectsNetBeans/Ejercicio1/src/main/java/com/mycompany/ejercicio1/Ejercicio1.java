package com.mycompany.ejercicio1;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio1 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] numeros = new int[10];
            
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el numero entero para la posicion " + i + ": ");
                numeros[i] = teclado.nextInt();
            }
            
            System.out.println("\n--- Valores almacenados ---");
            for (int i = 0; i < numeros.length; i++) {
                System.out.println("Posicion " + i + ": " + numeros[i]);
            }
        }
    }
}
