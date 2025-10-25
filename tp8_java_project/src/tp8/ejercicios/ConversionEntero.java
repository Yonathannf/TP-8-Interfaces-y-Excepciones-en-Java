
package tp8.ejercicios;

import java.util.Scanner;

public class ConversionEntero {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese un número entero: ");
            String texto = sc.nextLine();
            int valor = Integer.parseInt(texto); // puede lanzar NumberFormatException
            System.out.println("Entero leído: " + valor);
        } catch (NumberFormatException e) {
            System.out.println("Error: el texto ingresado no es un entero válido.");
        }
    }
}
