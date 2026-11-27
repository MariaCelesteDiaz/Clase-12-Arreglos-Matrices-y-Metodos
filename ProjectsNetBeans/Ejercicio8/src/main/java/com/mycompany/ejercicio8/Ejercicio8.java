package com.mycompany.ejercicio8;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio8 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[4][4];
            int sumaDiagonal = 0;
            
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                    matriz[i][j] = teclado.nextInt();
                }
            }
            
            System.out.print("\nElementos de la diagonal principal: ");
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    if (i == j) {
                        System.out.print(matriz[i][j] + " ");
                        sumaDiagonal += matriz[i][j];
                    }
                }
            }
            
            System.out.println("\nSuma de la diagonal principal: " + sumaDiagonal);
        }
    }
}