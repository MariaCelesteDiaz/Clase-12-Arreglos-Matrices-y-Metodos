package com.mycompany.ejercicio3;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio3 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] numeros = new int[15];
            
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el numero entero para la posicion " + i + ": ");
                numeros[i] = teclado.nextInt();
            }
            
            int mayor = numeros[0];
            int menor = numeros[0];
            int posMayor = 0;
            int posMenor = 0;
            
            for (int i = 1; i < numeros.length; i++) {
                if (numeros[i] > mayor) {
                    mayor = numeros[i];
                    posMayor = i;
                }
                if (numeros[i] < menor) {
                    menor = numeros[i];
                    posMenor = i;
                }
            }
            
            System.out.println("\nNumero mayor: " + mayor + " (Posicion: " + posMayor + ")");
            System.out.println("Numero menor: " + menor + " (Posicion: " + posMenor + ")");
        }
    }
}