
import java.util.Scanner;
import java.util.Arrays;

/**
 * Ejercicio 03: Genera una aplicación que permite ingresar valores a un arreglo
 * de cadenas. El arreglo almacena el número de elementos que el usuario lo
 * disponga. Se puede plantear el escenario que se ingresan nombres de marcas de
 * vehículos. Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo
 * solo debe permitir ingresar ese número de elementos. Considere las siguientes
 * excepciones, no se contabilizan dentro del número de elementos, marcas que
 * comiencen con las letras A, C, T.
 * @author Jennifer Yunga, Alex Ayala
 * @version 1.0
 */

public class Ejercicio03_Generar_App {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int num, validas = 0;
        String marca;
        System.out.print("Numero marcas que desea ingresar: ");
        num = tcl.nextInt();
        String marcas[] = new String[num];
        for (int i = 0; i < marcas.length; i++) {
            while (true) {
                System.out.print("Deme nombre de la marca: ");
                marca = tcl.next();
                char inicial = Character.toUpperCase(marca.charAt(0));
                if (inicial != 'A' && inicial != 'C' && inicial != 'T') {
                    break;
                } else {
                    System.out.println("ERROR DE MARCA");
                }
            }
            marcas[i] = marca;
        }
        System.out.println("MARCAS VALIDAS:" + Arrays.toString(marcas));
    }
}
/**
 * EVIDENCIA DEL RUN: 
 * run:
Numero marcas que desea ingresar: 5
Deme nombre de la marca: toyota
ERROR DE MARCA
Deme nombre de la marca: kia
Deme nombre de la marca: BMW
Deme nombre de la marca: audi
ERROR DE MARCA
Deme nombre de la marca: suzuki
Deme nombre de la marca: lexus
Deme nombre de la marca: nissan
MARCAS VALIDAS:[kia, BMW, suzuki, lexus, nissan]
BUILD SUCCESSFUL (total time: 1 minute 33 seconds)

 */
