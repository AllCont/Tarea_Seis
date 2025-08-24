package EjercicioCuatro;

import java.util.Scanner;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

public class Ejercicio4Fibonacci {

   
    private static Map<Integer, BigInteger> memo = new HashMap<>();

    public static BigInteger fib(int n) {
        if (n < 0) throw new IllegalArgumentException("Índice negativo no permitido");
        if (n == 0) return BigInteger.ZERO;
        if (n == 1) return BigInteger.ONE;
        if (memo.containsKey(n)) return memo.get(n);
        BigInteger val = fib(n - 1).add(fib(n - 2));
        memo.put(n, val);
        return val;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Ejercicio 4 – Recursividad (Fibonacci) ===");
        System.out.print("¿Cuántos términos n quieres mostrar? (>=1, recomendado <= 500): ");
        Integer n = null;

        while (n == null) {
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                if (val <= 0) {
                    System.out.print("n debe ser >= 1. Intenta otra vez: ");
                } else if (val > 2000) {
                    System.out.print("n muy grande para recursión. Ingresa n <= 2000: ");
                } else {
                    n = val;
                }
            } else {
                String invalido = sc.next();
                System.out.print("Entrada inválida (" + invalido + "). Ingresa un entero: ");
            }
        }
        sc.close();

       
        System.out.println("Primeros " + n + " términos de Fibonacci:");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(fib(i));
            if (i < n - 1) sb.append(" ");
        }
        System.out.println(sb.toString());
    }
}
