package EjercicioDos;

import java.util.Random;

public class Ejercicio2Matricez {
    public static void main(String[] args) {
        System.out.println(" – Matrices (3x3)- solo del 1 al 9 \n");
        int[][] matriz = new int[3][3];
        int[] sumaFilas = new int[3];
        int[] sumaColumnas = new int[3];

        Random rnd = new Random();

       
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                matriz[i][j] = rnd.nextInt(9) + 1; // 1..9
                sumaFilas[i] += matriz[i][j];
                sumaColumnas[j] += matriz[i][j];
            }
        }

      
        imprimirLineaSeparadora(3);
        for (int i = 0; i < 3; i++) {
            System.out.print("|");
            for (int j = 0; j < 3; j++) {
                System.out.printf(" %2d |", matriz[i][j]);
            }
            System.out.printf("  <= Suma fila %d: %d%n", i + 1, sumaFilas[i]);
            imprimirLineaSeparadora(3);
        }

       
        System.out.print("Suma columnas:  ");
        for (int j = 0; j < 3; j++) {
            System.out.printf("[%d]=%d  ", j + 1, sumaColumnas[j]);
        }
        System.out.println();
    }

    private static void imprimirLineaSeparadora(int columnas) {
        for (int c = 0; c < columnas; c++) {
        
        }
    }
}