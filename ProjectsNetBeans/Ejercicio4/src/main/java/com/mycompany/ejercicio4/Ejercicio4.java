package com.mycompany.ejercicio4;

import java.util.Scanner;

/**
 * @author Maria Celeste Diaz Guartatanga
 */
public class Ejercicio4 {
    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            int[] numeros = new int[20];
            int cantPares = 0, cantImpares = 0;
            int sumaPares = 0, sumaImpares = 0;
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Ingrese el numero entero #" + (i + 1) + ": ");
                numeros[i] = teclado.nextInt();
                
                if (numeros[i] % 2 == 0) {
                    cantPares++;
                    sumaPares += numeros[i];
                } else {
                    cantImpares++;
                    sumaImpares += numeros[i];
                }
            }   System.out.println("\nCantidad de numeros pares: " + cantPares);
            System.out.println("Suma de los pares: " + sumaPares);
            System.out.println("Cantidad de numeros impares: " + cantImpares);
            System.out.println("Suma de los impares: " + sumaImpares);
        }
    }
}