
package tp8;

import tp8.interfaces.*;
import tp8.modelo.*;
import tp8.pagos.*;
import tp8.excepciones.*;
import tp8.ejercicios.*;

import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) {
        // === Parte 1: E-commerce con interfaces ===
        Cliente cliente = new Cliente("Nahuel", "nahuel@example.com");
        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Mouse", 12_500));
        pedido.agregarProducto(new Producto("Teclado", 28_000));
        pedido.agregarProducto(new Producto("Auriculares", 19_999.99));

        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + String.format("%.2f", total));

        PagoConDescuento medioPago = new TarjetaCredito("1234567890123456");
        double totalConDescuento = medioPago.aplicarDescuento(10, total);
        System.out.println("Total con 10% de descuento: $" + String.format("%.2f", totalConDescuento));
        medioPago.procesarPago(totalConDescuento);

        pedido.cambiarEstado("PAGADO");
        pedido.cambiarEstado("ENVIADO");

        // === Parte 2: Excepciones ===
        // 1) División segura (interactiva)
        // DivisionSegura.ejecutar();

        // 2) Conversión de cadena a número (interactiva)
        // ConversionEntero.ejecutar();

        // 3) Lectura de archivo (FileNotFoundException si no existe)
       String recurso = Paths.get("tp8_java_project", "resources", "sample.txt").toString();
        LecturaArchivo.ejecutar(recurso);

        // 4) Excepción personalizada EdadInvalidaException
        try {
            validarEdad(25);
            validarEdad(-5); // dispara excepción
        } catch (EdadInvalidaException e) {
            System.out.println("Edad inválida: " + e.getMessage());
        }

        // 5) try-with-resources con BufferedReader
        TryWithResourcesDemo.ejecutar(recurso);
    }

    public static void validarEdad(int edad) throws EdadInvalidaException {
        if (edad < 0 || edad > 120) {
            throw new EdadInvalidaException("La edad debe estar entre 0 y 120. Valor: " + edad);
        } else {
            System.out.println("Edad válida: " + edad);
        }
    }
}
