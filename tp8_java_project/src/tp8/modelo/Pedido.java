
package tp8.modelo;

import java.util.ArrayList;
import java.util.List;
import tp8.interfaces.Pagable;

public class Pedido implements Pagable {
    private final List<Producto> productos = new ArrayList<>();
    private final Cliente cliente;
    private String estado = "CREADO";

    public Pedido(Cliente cliente) {
        this.cliente = cliente;
        notificarEstado();
    }

    public void agregarProducto(Producto p) {
        productos.add(p);
        cliente.notificar("Se agregó al carrito: " + p);
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public String getEstado() { return estado; }

    public void cambiarEstado(String nuevoEstado) {
        this.estado = nuevoEstado;
        notificarEstado();
    }

    private void notificarEstado() {
        cliente.notificar("El pedido cambió de estado a: " + estado);
    }

    @Override
    public double calcularTotal() {
        return productos.stream().mapToDouble(Producto::calcularTotal).sum();
    }
}
