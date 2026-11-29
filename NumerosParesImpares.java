package com.suleinyfreire.numerosparesimpares;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class NumerosParesImpares {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los datos.
        Scanner teclado = new Scanner(System.in);

        // Declaro un arreglo de 20 numeros enteros.
        int[] numeros = new int[20];

        // Inicio los contadores en cero.
        int cantidadPares = 0;
        int cantidadImpares = 0;

        // Inicio las sumas en cero.
        int sumaPares = 0;
        int sumaImpares = 0;

        // Recorro el arreglo para ingresar los numeros.
        for (int i = 0; i < numeros.length; i++) {

            // Solicito cada numero entero.
            System.out.println("Ingrese el numero " + (i + 1) + ":");

            // Guardo el numero en el arreglo.
            numeros[i] = teclado.nextInt();
        }

        // Recorro el arreglo para clasificar los numeros.
        for (int i = 0; i < numeros.length; i++) {

            // Compruebo si el numero es par.
            if (numeros[i] % 2 == 0) {

                // Cuento y sumo los numeros pares.
                cantidadPares++;
                sumaPares = sumaPares + numeros[i];

            } else {

                // Cuento y sumo los numeros impares.
                cantidadImpares++;
                sumaImpares = sumaImpares + numeros[i];
            }
        }

        // Muestro los resultados.
        System.out.println("Cantidad de numeros pares: " + cantidadPares);
        System.out.println("Cantidad de numeros impares: " + cantidadImpares);
        System.out.println("Suma de los pares: " + sumaPares);
        System.out.println("Suma de los impares: " + sumaImpares);
    }
}
