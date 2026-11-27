package com.mycompany.ejercicio2;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio2 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            double[] reales = new double[10];
            double suma = 0;
            
            for (int i = 0; i < reales.length; i++) {
                System.out.print("Ingrese el numero real #" + (i + 1) + ": ");
                reales[i] = teclado.nextDouble();
                suma += reales[i];
            }
            
            double promedio = suma / reales.length;
            
            System.out.println("\nSuma total: " + suma);
            System.out.println("Promedio: " + promedio);
        }
    }
}