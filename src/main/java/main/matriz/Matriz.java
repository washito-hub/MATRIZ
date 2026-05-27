/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package main.matriz;
import java.util.Scanner;
/**
 *
 * @author BRANDON
 */
public class Matriz {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Matriz A de tamaño 3x3
        double[][] matrizA = {
            {-2, -2, -8},
            {-3, -6, -5},
            {1, -3, -4}
        };

        // Matriz B de tamaño 3x3
        double[][] matrizB = {
            {9, 2, -3},
            {5, 3, -7},
            {3, -5, 9}
        };

        System.out.println("=== PROCESADOR DE MATRICES ===");
        System.out.println("1. Sumar matrices");
        System.out.println("2. Restar matrices");
        System.out.println("3. Multiplicar matrices");
        System.out.print("Selecciona una opción (1-3): ");
        
        int opcion = scanner.nextInt();
        double[][] resultado = null;

        // Estructura de control para decidir qué operación ejecutar
        switch (opcion) {
            case 1:
                resultado = sumar(matrizA, matrizB);
                System.out.println("\n--- Resultado de la Suma ---");
                break;
            case 2:
                resultado = restar(matrizA, matrizB);
                System.out.println("\n--- Resultado de la Resta ---");
                break;
            case 3:
                resultado = multiplicar(matrizA, matrizB);
                System.out.println("\n--- Resultado de la Multiplicación ---");
                break;
            default:
                System.out.println("\nOpción no válida. Saliendo del programa.");
                break;
        }

        // Si la opción fue válida, imprimimos el resultado
        if (resultado != null) {
            imprimir(resultado);
        }

        scanner.close();
    }

    /**
     * Suma dos matrices de dimensiones idénticas.
     */
    public static double[][] sumar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        double[][] res = new double[filas][columnas];

        for (int i = 0; i < filas; i++) { 
            for (int j = 0; j < columnas; j++) { 
                res[i][j] = a[i][j] + b[i][j]; 
            }
        }
        return res;
    }

    /**
     * Resta dos matrices de dimensiones idénticas.
     */
    public static double[][] restar(double[][] a, double[][] b) {
        int filas = a.length;
        int columnas = a[0].length;
        double[][] res = new double[filas][columnas];

        for (int i = 0; i < filas; i++) { 
            for (int j = 0; j < columnas; j++) { 
                res[i][j] = a[i][j] - b[i][j]; 
            }
        }
        return res;
    }

    /**
     * Multiplica dos matrices compatibles en dimensiones.
     */
    public static double[][] multiplicar(double[][] a, double[][] b) {
        int filasA = a.length;
        int colsA = a[0].length;
        int colsB = b[0].length;
        double[][] res = new double[filasA][colsB];

        for (int i = 0; i < filasA; i++) { 
            for (int j = 0; j < colsB; j++) { 
                double acumulador = 0.0;
                for (int k = 0; k < colsA; k++) {
                    acumulador += a[i][k] * b[k][j]; 
                }
                res[i][j] = acumulador;
            }
        }
        return res;
    }

    /**
     * Imprime de forma ordenada la matriz resultante en consola.
     */
    public static void imprimir(double[][] matriz) {
        for (double[] fila : matriz) {
            System.out.print("[ ");
            for (double val : fila) {
                System.out.print(val + "  ");
            }
            System.out.println("]");
        }
    }
}