
package tp8.pagos;

import tp8.interfaces.PagoConDescuento;

public class PayPal implements PagoConDescuento {

    private String usuario;

    public PayPal(String usuario) {
        this.usuario = usuario;
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con PayPal (" + usuario + ") por $" + String.format("%.2f", monto));
    }

    @Override
    public double aplicarDescuento(double porcentaje, double monto) {
        // PayPal podría tener otra lógica de descuento, aquí usamos la misma
        return monto - (monto * porcentaje / 100.0);
    }
}
