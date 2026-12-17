
import java.util.Scanner;

/**
 * Ejercicio 02: Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos
 * @author Jennifer YUnga,Alex Ayala
 * @version 1.0
 */
public class Ejercicio02_Serie {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int lim, a = 0, b = 1, fib = 1, numrs = 2, contP = 1;
        boolean esPrimo = true;
        System.out.print("Deme limite: ");
        lim = tcl.nextInt();
        for (int i = 1; i <= lim; i++) {
            System.out.print(fib + "/");
            fib = a + b;
            a = b;
            b = fib;
            System.out.print("");
            while (contP <= i) {
                for (int j = 2; j < numrs; j++) {
                    if (numrs % j == 0) {
                        esPrimo = false;
                        break;
                    }
                }
                if (esPrimo == true) {
                System.out.print(numrs + ",");
                contP++;
                }
                numrs++;
                esPrimo = true;
            }
        }
        System.out.println("");
    }
}
/**
 * *
 * EVIDENCIA DEL RUN:
 *run:
Deme limite: 6
1/2,1/3,2/5,3/7,5/11,8/13,
 *
 */