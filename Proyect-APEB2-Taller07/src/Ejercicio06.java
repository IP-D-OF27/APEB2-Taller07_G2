/**
 * Ejercicio 01: "Modifique el ciclo repetitivo para que salga del mismo,
 * cuando el usuario ingrese por teclado una letra que coincida con la primera 
 * letra de los "nombres" contenidos en del arreglo estudiantes. Debe usar un 
 * ciclo repetitivo para recorrer el arreglo estudiantes, y no quemar de forma 
 * constante dichas iniciales, imagine que estudiantes podría contener millón 
 * de nombres, por lo que fijar iniciales, es ineficiente.

"
 * @author Alex Ayala
 * @version 1.0
 */

import java.util.Scanner;

public class Ejercicio06 {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        String[] estudiantes = {
            "Kimberly", "Hogan", "Teresa", "Luis",
            "Mark", "Jennifer", "Alcides"
        };

        String inicial;
        boolean bandera = true;

        while (bandera) {

            System.out.println("Ingrese una letra:");
            inicial = entrada.nextLine();

            for (int i = 0; i < estudiantes.length; i++) {

                if (inicial.equalsIgnoreCase(
                    estudiantes[i].substring(0, 1))) {

                    bandera = false;
                    break;
                }
            }
        }

        System.out.println("¡Letra encontrada!");

        entrada.close();
    }
}
 
/***
 * EVIDENCIA DEL RUN:
 * Ingrese una letra:
	H
Ingrese una letra:
K
�Letra encontrada!
 */