/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package paquete01;
import java.util.Scanner;
/**
 *
 * @author reroes
 */
public class Ejercicio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántas marcas desea ingresar? ");
        int n = Integer.parseInt(sc.nextLine().trim());

        String[] marcas = new String[n];
        int i = 0;

        while (i < n) {
            System.out.print("Ingrese la marca " + (i + 1) + ": ");
            String marca = sc.nextLine().trim();

            if (marca.isEmpty()) {
                System.out.println("No puede estar vacía.");
                continue;
            }

            char inicial = Character.toUpperCase(marca.charAt(0));
            if (inicial == 'A' || inicial == 'C' || inicial == 'T') {
                System.out.println("Las marcas que empiezan con A, C o T no se contabilizan. Ingrese otra.");
            } else {
                marcas[i] = marca;
                i++;
            }
        }

        System.out.println("\nMarcas ingresadas:");
        for (int j = 0; j < n; j++) {
            System.out.println((j + 1) + ". " + marcas[j]);
        }

    
    }

}
