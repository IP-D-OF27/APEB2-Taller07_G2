
import java.util.Scanner;

/**
 * Ejercicio 04: Dado el arreglo; determinar cuantos elementos están arriba de
 * la media aritmética y cuantos están por debajo de la media aritmética. int[]
 * arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
 *
 * @author Jennifer Yunga, Alex Ayala
 * @version 1.0
 */
public class Ejercicio04_Media_Aritmética {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int[] arreglo = {1, 10, 11, 12, 12, 13, 16, 2, 3, 4, 9, 10, 21};
        int suma = 0, arriba = 0, abajo = 0;
        double prom = 0;
        for (int num : arreglo) {
            suma += num;
        }
        prom =  suma / arreglo.length;
        for (int num : arreglo) {
            if (num > prom) {
                arriba++;
            } else if (num < prom) {
                abajo++;
            }
        }
        System.out.println("Media Aritmetica: " + prom);
        System.out.println("Arriba del " + prom + " hay: " + arriba);
        System.out.println("Abajo del " + prom + " hay: " + abajo);

    }
}
/**
 * *
 * EVIDENCIA DEL RUN: run: 
 * run:
Media Aritmetica: 9.0
Arriba del 9.0 hay: 8
Abajo del 9.0 hay: 4
BUILD SUCCESSFUL (total time: 0 seconds)
 */
