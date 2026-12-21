
/**
 * Ejercicio 07
 *
 * El paralelo cuenta con 24 estudiantes.
 * Se solicita obtener:
 *
 * - Promedio general del paralelo.
 * - Estudiantes por encima del promedio.
 * - Estudiantes por debajo del promedio.
 * - Estudiante con la mejor calificacion.
 * - Estudiante con la calificacion mas baja.
 * @author Alex Ayala
 * @version 1.0
 */

import java.util.Random;

public class Ejercicio07 {

    public static void main(String[] args) {

        Random aleatorio = new Random();
        
        double[] notas = new double[24];

        double suma = 0;
        double promedio;

        for (int i = 0; i < notas.length; i++) {

            notas[i] = aleatorio.nextInt(101) / 10.0;

            suma = suma + notas[i];
        }

        promedio = suma / notas.length;
        
        double mayor = notas[0];
        double menor = notas[0];

        int posicionMayor = 0;
        int posicionMenor = 0;
        
        for (int i = 0; i < notas.length; i++) {

            if (notas[i] > mayor) {
                mayor = notas[i];
                posicionMayor = i;
            }

            if (notas[i] < menor) {
                menor = notas[i];
                posicionMenor = i;
            }
        }

        System.out.println("ESTADISTICAS DEL PARALELO C");
        System.out.println("--------------------------------");

        System.out.println("Promedio general: " + promedio);
        
        System.out.println("\nESTUDIANTES POR ENCIMA DEL PROMEDIO");

        for (int i = 0; i < notas.length; i++) {

            if (notas[i] > promedio) {

                System.out.println("Estudiante " + (i + 1)
                        + " - Nota: " + notas[i]);
            }
        }

        System.out.println("\nESTUDIANTES POR DEBAJO DEL PROMEDIO");

        for (int i = 0; i < notas.length; i++) {

            if (notas[i] < promedio) {

                System.out.println("Estudiante " + (i + 1)
                        + " - Nota: " + notas[i]);
            }
        }

        System.out.println("\nMEJOR CALIFICACION");

        System.out.println("Estudiante: " + (posicionMayor + 1));
        System.out.println("Nota: " + mayor);

        System.out.println("\nMENOR CALIFICACION");

        System.out.println("Estudiante: " + (posicionMenor + 1));
        System.out.println("Nota: " + menor);

    }
}

/***
 * EVIDENCIA DEL RUN:
 *ESTADISTICAS DEL PARALELO C
--------------------------------
Promedio general: 5.345833333333334

ESTUDIANTES POR ENCIMA DEL PROMEDIO
Estudiante 4 - Nota: 5.4
Estudiante 6 - Nota: 6.5
Estudiante 7 - Nota: 8.7
Estudiante 8 - Nota: 5.9
Estudiante 9 - Nota: 7.0
Estudiante 10 - Nota: 7.7
Estudiante 11 - Nota: 8.8
Estudiante 12 - Nota: 9.9
Estudiante 15 - Nota: 6.7
Estudiante 16 - Nota: 6.1
Estudiante 17 - Nota: 7.2
Estudiante 21 - Nota: 7.4
Estudiante 22 - Nota: 10.0
Estudiante 23 - Nota: 5.8

ESTUDIANTES POR DEBAJO DEL PROMEDIO
Estudiante 1 - Nota: 0.9
Estudiante 2 - Nota: 2.1
Estudiante 3 - Nota: 5.0
Estudiante 5 - Nota: 4.6
Estudiante 13 - Nota: 2.1
Estudiante 14 - Nota: 0.8
Estudiante 18 - Nota: 5.0
Estudiante 19 - Nota: 1.0
Estudiante 20 - Nota: 0.1
Estudiante 24 - Nota: 3.6

MEJOR CALIFICACION
Estudiante: 22
Nota: 10.0

MENOR CALIFICACION
Estudiante: 20
Nota: 0.1
 */
