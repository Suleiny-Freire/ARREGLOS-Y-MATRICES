package com.suleinyfreire.mayormenormatriz;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class MayorMenorMatriz {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro una matriz de 5 filas y 5 columnas.
        int[][] matriz = new int[5][5];

        // Recorro cada fila de la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro cada columna de la fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Solicito el valor de cada posicion.
                System.out.println("Ingrese el valor de la fila " + i + " y columna " + j + ":");

                // Guardo el valor en la matriz.
                matriz[i][j] = sc.nextInt();
            }
        }

        // Uso el primer elemento como mayor y menor.
        int mayor = matriz[0][0];
        int menor = matriz[0][0];

        // Recorro nuevamente cada fila.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro cada columna para comparar.
            for (int j = 0; j < matriz[i].length; j++) {

                // Verifico si encontre un valor mayor.
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                }

                // Verifico si encontre un valor menor.
                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                }
            }
        }

        // Muestro el mayor y el menor valor.
        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);
    }
}