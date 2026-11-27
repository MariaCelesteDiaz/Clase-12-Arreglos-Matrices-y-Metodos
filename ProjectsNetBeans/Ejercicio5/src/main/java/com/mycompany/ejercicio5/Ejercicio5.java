package com.mycompany.ejercicio5;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio5 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] arreglo = new int[12];
            int valor;
            
            for (int i = 0; i < arreglo.length; i++) {
                do {
                    System.out.print("Ingrese un numero positivo para la posicion " + i + ": ");
                    valor = teclado.nextInt();
                } while (valor <= 0);
                
                arreglo[i] = valor + i;
            }
            
            System.out.println("\n--- Arreglo modificado ---");
            for (int i = 0; i < arreglo.length; i++) {
                System.out.println("Posicion " + i + ": " + arreglo[i]);
            }
        }
    }
}