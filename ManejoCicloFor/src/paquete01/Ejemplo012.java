/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package paquete01;
import java.util.Locale;
import java.util.Scanner;


/**
 *
 * @author reroes
 */
public class Ejemplo012 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        String cadenaFinal = "";
        int suma = 0;

        cadenaFinal = String.format("%sCiclo con incremento de contador "
                + "de 5 en 5\n", cadenaFinal);

        for (int i = 0; i < 10; i += 5) {
            cadenaFinal = String.format("%s%d\n", cadenaFinal, i);
            suma = suma + i;
        }

        cadenaFinal = String.format("%sCiclo con decremento de contador "
                + "de 3 en 3\n", cadenaFinal);

        for (int i = 0; i < 10; i += 3) {
            cadenaFinal = String.format("%s%d\n", cadenaFinal, i);
            suma = suma + i;
        }

        cadenaFinal = String.format("%sLa suma de todos los valores es: %d\n",
                cadenaFinal, suma);

        System.out.printf("%s", cadenaFinal);
    }
}
