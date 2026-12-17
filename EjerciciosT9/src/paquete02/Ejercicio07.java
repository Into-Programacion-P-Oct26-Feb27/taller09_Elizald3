/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejercicio07 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] numeros = new double[10];
        double suma = 0;

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingrese el número " + (i + 1) + ": ");
            numeros[i] = Double.parseDouble(sc.nextLine().trim());
            suma += numeros[i];
        }

        double promedio = suma / numeros.length;

        System.out.printf("\nPromedio: %.2f\n\n", promedio);
        for (int i = 0; i < numeros.length; i++) {
            double diferencia = numeros[i] - promedio;
            System.out.printf("Número: %.2f - diferencia con el promedio: %.2f\n",
                    numeros[i], diferencia);
        }

    
    }
}
      

    


