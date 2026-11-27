package com.mycompany.ejercicio10;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio10 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[3][5];
            
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print("Ingrese el valor para [" + i + "][" + j + "]: ");
                    int numero = teclado.nextInt();
                    matriz[i][j] = numero + (i * j);
                }
            }
            
            System.out.println("\n--- Matriz resultante (3x5) ---");
            for (int[] matriz1 : matriz) {
                for (int j = 0; j < matriz1.length; j++) {
                    System.out.print(matriz1[j] + "\t");
                }
                System.out.println();
            }
        }
    }
}