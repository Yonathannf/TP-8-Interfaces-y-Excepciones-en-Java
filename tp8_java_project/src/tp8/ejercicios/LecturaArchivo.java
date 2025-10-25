
package tp8.ejercicios;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class LecturaArchivo {
    public static void ejecutar(String ruta) {
        File f = new File(ruta);
        try (Scanner sc = new Scanner(f)) {
            System.out.println("Contenido de " + f.getAbsolutePath() + ":");
            while (sc.hasNextLine()) {
                System.out.println(sc.nextLine());
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error: archivo no encontrado -> " + f.getAbsolutePath());
        }
    }
}
