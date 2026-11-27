package com.mycompany.ejercicio6;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio6 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[3][4];
            
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                    matriz[i][j] = teclado.nextInt();
                }
            }
            
            System.out.println("\n--- Matriz 3x4 ---");
            for (int[] matriz1 : matriz) {
                for (int j = 0; j < matriz1.length; j++) {
                    System.out.print(matriz1[j]);
                    if (j < matriz1.length - 1) {
                        System.out.print(" | ");
                    }
                }
                System.out.println();
            }
        }
    }
}