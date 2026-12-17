/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete02;

/**
 *
 * @author reroes
 */
public class Ejercicio03 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};

        
        int suma = 0;
        for (int valor : arreglo) {
            suma += valor;
        }
        double media = (double) suma / arreglo.length;

      
        int arriba = 0;
        int abajo = 0;
        int iguales = 0;

        for (int valor : arreglo) {
            if (valor > media) {
                arriba++;
            } else if (valor < media) {
                abajo++;
            } else {
                iguales++;
            }
        }

      
        System.out.println("Suma: " + suma);
        System.out.println("Cantidad de elementos: " + arreglo.length);
        System.out.printf("Media aritmética: %.2f%n", media);
        System.out.println("Elementos arriba de la media: " + arriba);
        System.out.println("Elementos abajo de la media: " + abajo);
        if (iguales > 0) {
            System.out.println("Elementos iguales a la media: " + iguales);
        }
    }
}
