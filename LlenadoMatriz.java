package com.suleinyfreire.llenadomatriz;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class LlenadoMatriz {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro una matriz de 3 filas y 4 columnas.
        int[][] matriz = new int[3][4];

        // Recorro cada fila de la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro cada columna de la fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Solicito el valor de cada posicion.
                System.out.println("Ingrese el valor de la fila " + i
                        + " y columna " + j + ":");

                // Guardo el valor en la matriz.
                matriz[i][j] = sc.nextInt();
            }
        }

        // Muestro un titulo para la matriz.
        System.out.println("===== MATRIZ 3 X 4 =====");

        // Recorro las filas para imprimir la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro las columnas de cada fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Muestro los valores en la misma linea.
                System.out.print(matriz[i][j] + "\t");
            }

            // Realizo un salto al terminar cada fila.
            System.out.println();
        }
    }
}