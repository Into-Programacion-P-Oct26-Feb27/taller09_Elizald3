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
public class Ejercicio05 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);

        double[] ventas = new double[5];
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};

        for (int i = 0; i < ventas.length; i++) {
            System.out.print("Ingrese las ventas del " + dias[i] + ": $");
            ventas[i] = Double.parseDouble(sc.nextLine().trim());
        }

        System.out.println("\nReporte de ventas:");
        for (int i = 0; i < dias.length; i++) {
            System.out.println("- " + dias[i] + " $" + ventas[i]);
        }

        
    }
}


