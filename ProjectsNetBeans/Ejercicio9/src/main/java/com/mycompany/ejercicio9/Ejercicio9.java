package com.mycompany.ejercicio9;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio9 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[][] matriz = new int[5][5];
            
            for (int i = 0; i < matriz.length; i++) {
                for (int j = 0; j < matriz[i].length; j++) {
                    System.out.print("Ingrese el valor [" + i + "][" + j + "]: ");
                    matriz[i][j] = teclado.nextInt();
                }
            }
            
            int mayor = matriz[0][0];
            int menor = matriz[0][0];
            
            for (int[] matriz1 : matriz) {
                for (int j = 0; j < matriz1.length; j++) {
                    if (matriz1[j] > mayor) {
                        mayor = matriz1[j];
                    }
                    if (matriz1[j] < menor) {
                        menor = matriz1[j];
                    }
                }
            }
            
            System.out.println("\nMayor valor de la matriz: " + mayor);
            System.out.println("Menor valor de la matriz: " + menor);
        }
    }
}