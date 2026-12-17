
import java.util.Scanner;

/**
 * Ejercicio 01: Con el objetivo de practicar el uso del ciclo repetitivo para ,
 * se propone que dado un límite, se presentan las siguientes figuras.
 * Por ejemplo, si el límite es 4 :

Figura 1 :
*
**
***
****
Figura 2 :
     *
    ***
   *****
  *******
Figura 3 :
     *
    ***
   *****
  *******
   *****
    ***
     *
 * @author Jennifer Yunga, Alex Ayala
 * @version 1.0
 */


public class Ejercicio01_Figuras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim;
        System.out.print("Deme el limite: ");
        lim=tcl.nextInt();
        System.out.println("Figura 1:");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println("");
        }
        System.out.println("Figura 2 : ");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("Figura 3:");
        for (int i = 1; i <= lim; i++) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = lim - 1; i >= 1; i--) {
            for (int j = 1; j <= lim - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
            
       
/***
 * EVIDENCIA DEL RUN:
 * run:
run:
Deme el limite: 4
Figura 1:
*
**
***
****
Figura 2 : 
   *
  ***
 *****
*******
Figura 3:
   *
  ***
 *****
*******
 *****
  ***
   *
 */
