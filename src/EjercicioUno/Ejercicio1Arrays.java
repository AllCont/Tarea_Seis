package EjercicioUno;

import java.util.Scanner;

public class Ejercicio1Arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[10];
        System.out.println("=== Ejercicio 1 – Arrays ===");
        System.out.println("Ingresa 10 números enteros.\n");

        int i = 0;
        while (i < numeros.length) {
            System.out.print("Número " + (i + 1) + ": ");
            if (sc.hasNextInt()) {
                numeros[i] = sc.nextInt();
                i++;
            } else {
                String invalido = sc.next();
                System.out.println("Entrada inválida: \"" + invalido + "\". Intenta de nuevo con un entero.");
            }
        }
        sc.close();

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        long suma = 0;

        for (int n : numeros) {
            if (n > max) max = n;
            if (n < min) min = n;
            suma += n;
        }

        double promedio = suma / (double) numeros.length;

        System.out.println("\n=== Resultados ===");
        System.out.println("Mayor: " + max);
        System.out.println("Menor: " + min);
        System.out.printf("Promedio: %.2f%n", promedio);
    }
}
