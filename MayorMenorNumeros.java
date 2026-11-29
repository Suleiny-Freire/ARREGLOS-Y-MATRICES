package com.suleinyfreire.mayormenornumeros;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class MayorMenorNumeros {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro un arreglo para guardar 15 numeros enteros.
        int[] numeros = new int[15];

        // Recorro el arreglo para ingresar los numeros.
        for (int i = 0; i < numeros.length; i++) {

            // Solicito el numero de la posicion actual.
            System.out.println("Ingrese el numero de la posicion " + i + ":");

            // Guardo el numero en el arreglo.
            numeros[i] = sc.nextInt();
        }

        // Uso el primer numero como mayor y menor inicial.
        int mayor = numeros[0];
        int menor = numeros[0];

        // Inicio las posiciones en cero.
        int posicionMayor = 0;
        int posicionMenor = 0;

        // Recorro el arreglo desde la segunda posicion.
        for (int i = 1; i < numeros.length; i++) {

            // Verifico si el numero actual es mayor.
            if (numeros[i] > mayor) {
                mayor = numeros[i];
                posicionMayor = i;
            }

            // Verifico si el numero actual es menor.
            if (numeros[i] < menor) {
                menor = numeros[i];
                posicionMenor = i;
            }
        }

        // Muestro el mayor, el menor y sus posiciones.
        System.out.println("Numero mayor: " + mayor);
        System.out.println("Posicion del mayor: " + posicionMayor);
        System.out.println("Numero menor: " + menor);
        System.out.println("Posicion del menor: " + posicionMenor);
    }
}
