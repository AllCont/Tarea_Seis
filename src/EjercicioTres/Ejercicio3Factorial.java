package EjercicioTres;

import java.util.Scanner;
import java.math.BigInteger;

public class Ejercicio3Factorial {
    public static BigInteger factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("El factorial no está definido para números negativos.");
        if (n == 0 || n == 1) return BigInteger.ONE;
        return BigInteger.valueOf(n).multiply(factorial(n - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Ejercicio 3 – Recursividad (Factorial) ===");
        System.out.print("Ingresa un entero n (0 a 500 recomendado): ");
        Integer n = null;

        while (n == null) {
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                if (val < 0) {
                    System.out.print("Debe ser >= 0. Intenta otra vez: ");
                } else if (val > 1000) {
                    System.out.print("Valor grande para recursión. Ingresa n <= 1000: ");
                } else {
                    n = val;
                }
            } else {
                String invalido = sc.next();
                System.out.print("Entrada inválida (" + invalido + "). Ingresa un entero: ");
            }
        }
        sc.close();

        BigInteger resultado = factorial(n);
        System.out.println(n + "! = " + resultado);
    }
}
