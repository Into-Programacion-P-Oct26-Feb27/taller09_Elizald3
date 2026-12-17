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
public class Ejercicio06 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] productos = {"Café tradicional", "Café francés", "Café alemán"};
        double[] precios = {1.5, 2.1, 2.3};
        int[] tazasCompradas = new int[3];
        double[] valoresCompra = new double[3];
        double totalPagar = 0;

        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            for (int i = 0; i < productos.length; i++) {
                System.out.printf("%d. %s ($%.2f)\n", i + 1, productos[i], precios[i]);
            }
            System.out.println("0. Finalizar compra");
            System.out.print("Seleccione una opción: ");
            opcion = Integer.parseInt(sc.nextLine().trim());

            if (opcion >= 1 && opcion <= productos.length) {
                int indice = opcion - 1;
                System.out.print("¿Cuántas tazas de " + productos[indice] + " desea? ");
                int tazas = Integer.parseInt(sc.nextLine().trim());

                if (tazas > 0) {
                    double subtotal = tazas * precios[indice];
                    System.out.printf("Total a pagar : $%.2f\n", subtotal);

                    tazasCompradas[indice] += tazas;
                    valoresCompra[indice] += subtotal;
                    totalPagar += subtotal;
                } else {
                    System.out.println("La cantidad debe ser mayor a 0.");
                }
            } else if (opcion != 0) {
                System.out.println("Opción no válida.");
            }
        } while (opcion != 0);

        System.out.println("\nEl usuario ha comprado:\n");
        for (int i = 0; i < productos.length; i++) {
            if (tazasCompradas[i] > 0) {
                System.out.printf("  %s (%d t), valor a cancelar $%.2f\n",
                        productos[i], tazasCompradas[i], valoresCompra[i]);
            }
        }
        System.out.printf("\nTotal a pagar: %.2f\n", totalPagar);

    }
}
