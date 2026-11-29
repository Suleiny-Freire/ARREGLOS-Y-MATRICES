package com.suleinyfreire.modificacionarreglo;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class ModificacionArreglo {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro un arreglo para guardar 12 numeros.
        int[] numeros = new int[12];

        // Declaro una variable para recibir cada numero.
        int numero;

        // Recorro cada posicion del arreglo.
        for (int i = 0; i < numeros.length; i++) {

            // Repito la solicitud hasta ingresar un numero positivo.
            do {
                System.out.println("Ingrese un numero positivo para la posicion " + i + ":");
                numero = sc.nextInt();

                // Verifico si el numero no es positivo.
                if (numero <= 0) {
                    System.out.println("El numero debe ser positivo.");
                }

            } while (numero <= 0);

            // Sumo el indice antes de guardar el numero.
            numeros[i] = numero + i;
        }

        // Muestro un titulo para el arreglo modificado.
        System.out.println("===== ARREGLO MODIFICADO =====");

        // Recorro el arreglo para mostrar sus valores.
        for (int i = 0; i < numeros.length; i++) {

            // Muestro la posicion y el valor final.
            System.out.println("Posicion " + i + ": " + numeros[i]);
        }
    }
}