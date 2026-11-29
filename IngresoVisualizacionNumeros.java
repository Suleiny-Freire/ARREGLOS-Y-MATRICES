package com.suleinyfreire.ingresovisualizacionnumeros;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class IngresoVisualizacionNumeros {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro un arreglo para guardar 10 numeros enteros.
        int[] numeros = new int[10];

        // Recorro el arreglo para ingresar los numeros.
        for (int i = 0; i < numeros.length; i++) {

            // Solicito el numero de la posicion actual.
            System.out.println("Ingrese el numero de la posicion " + i + ":");

            // Guardo el numero en el arreglo.
            numeros[i] = sc.nextInt();
        }

        // Muestro un titulo para los valores almacenados.
        System.out.println("===== VALORES ALMACENADOS =====");

        // Recorro nuevamente el arreglo.
        for (int i = 0; i < numeros.length; i++) {

            // Muestro cada posicion y su valor.
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}