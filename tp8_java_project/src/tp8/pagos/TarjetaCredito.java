
package tp8.pagos;

import tp8.interfaces.PagoConDescuento;

public class TarjetaCredito implements PagoConDescuento {

    private String numeroEnmascarado;

    public TarjetaCredito(String numero) {
        // Simple enmascarado, no almacenar números reales en producción
        this.numeroEnmascarado = "****-****-****-" + numero.substring(Math.max(0, numero.length()-4));
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Procesando pago con Tarjeta (" + numeroEnmascarado + ") por $" + String.format("%.2f", monto));
    }

    @Override
    public double aplicarDescuento(double porcentaje, double monto) {
        return monto - (monto * porcentaje / 100.0);
    }
}
