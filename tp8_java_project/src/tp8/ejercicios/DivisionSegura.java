
package tp8.ejercicios;

import java.util.Scanner;

public class DivisionSegura {
    public static void ejecutar() {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Ingrese dividendo: ");
            int a = Integer.parseInt(sc.nextLine());
            System.out.print("Ingrese divisor: ");
            int b = Integer.parseInt(sc.nextLine());
            int r = a / b; // puede lanzar ArithmeticException
            System.out.println("Resultado: " + r);
        } catch (ArithmeticException e) {
            System.out.println("Error: no se puede dividir por cero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: debe ingresar números enteros válidos.");
        } finally {
            System.out.println("Fin de División Segura (bloque finally ejecutado).");
        }
    }
}
