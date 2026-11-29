package com.suleinyfreire.sumapromedio;

import java.util.Scanner;

/**
 *
 * @author USER BRITHANY SULEINY FREIRE RIOS
 */
public class SumaPromedio {

    public static void main(String[] args) {

        // Creo el Scanner para ingresar los numeros.
        Scanner sc = new Scanner(System.in);

        // Declaro un arreglo para guardar 10 numeros reales.
        double[] numeros = new double[10];

        // Inicializo la variable para acumular la suma.
        double suma = 0;

        // Recorro el arreglo para ingresar los numeros.
        for (int i = 0; i < numeros.length; i++) {

            // Solicito un numero real.
            System.out.println("Ingrese el numero real " + (i + 1) + ":");

            // Guardo el numero en el arreglo.
            numeros[i] = sc.nextDouble();

            // Acumulo el numero en la suma.
            suma = suma + numeros[i];
        }

        // Calculo el promedio de los numeros.
        double promedio = suma / numeros.length;

        // Muestro la suma total y el promedio.
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}