package com.suleinyfreire.diagonalprincipal;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class DiagonalPrincipal {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro una matriz de 4 filas y 4 columnas.
        int[][] matriz = new int[4][4];

        // Inicializo la suma de la diagonal.
        int sumaDiagonal = 0;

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

        // Muestro un titulo para la diagonal.
        System.out.println("Elementos de la diagonal principal:");

        // Recorro las posiciones de la diagonal.
        for (int i = 0; i < matriz.length; i++) {

            // Muestro el elemento de la diagonal.
            System.out.println("Posicion [" + i + "][" + i + "]: " + matriz[i][i]);

            // Acumulo el elemento de la diagonal.
            sumaDiagonal = sumaDiagonal + matriz[i][i];
        }

        // Muestro la suma de la diagonal.
        System.out.println("Suma de la diagonal principal: " + sumaDiagonal);
    }
}