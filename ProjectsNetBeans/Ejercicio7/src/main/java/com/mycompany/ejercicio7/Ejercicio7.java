package com.mycompany.ejercicio7;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio7 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[4][4];
            int sumaTotal = 0;
            
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                    matriz[i][j] = teclado.nextInt();
                    sumaTotal += matriz[i][j];
                }
            }
            
            System.out.println("\nSuma total de todos los elementos: " + sumaTotal);
        }
    }
}