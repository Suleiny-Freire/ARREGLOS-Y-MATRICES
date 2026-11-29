package com.suleinyfreire.matrizmodificada;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class MatrizModificada {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro una matriz de 3 filas y 5 columnas.
        int[][] matriz = new int[3][5];

        // Recorro cada fila de la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro cada columna de la fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Solicito el numero de cada posicion.
                System.out.println("Ingrese el numero de la fila " + i + " y columna " + j + ":");

                // Guardo temporalmente el numero ingresado.
                int numero = sc.nextInt();

                // Modifico el numero antes de almacenarlo.
                matriz[i][j] = numero + (i * j);
            }
        }

        // Muestro un titulo para la matriz final.
        System.out.println("===== MATRIZ MODIFICADA =====");

        // Recorro las filas de la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro las columnas de la fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Muestro los valores en la misma linea.
                System.out.print(matriz[i][j] + "\t");
            }

            // Realizo un salto al terminar cada fila.
            System.out.println();
        }
    }
}