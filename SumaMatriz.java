package com.suleinyfreire.sumamatriz;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SumaMatriz {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro una matriz de 4 filas y 4 columnas.
        int[][] matriz = new int[4][4];

        // Inicializo la variable para acumular la suma.
        int suma = 0;

        // Recorro cada fila de la matriz.
        for (int i = 0; i < matriz.length; i++) {

            // Recorro cada columna de la fila.
            for (int j = 0; j < matriz[i].length; j++) {

                // Solicito el valor de cada posicion.
                System.out.println("Ingrese el valor de la fila " + i + " y columna " + j + ":");

                // Guardo el valor en la matriz.
                matriz[i][j] = sc.nextInt();

                // Acumulo el valor en la suma.
                suma = suma + matriz[i][j];
            }
        }

        // Muestro la suma de todos los elementos.
        System.out.println("Suma total de los elementos: " + suma);
    }
}