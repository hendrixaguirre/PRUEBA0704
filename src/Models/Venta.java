package Models;

public class Venta {
    private double total;

    public Venta() {
        total = 0;
    }

    public void agregarVenta(Producto producto, int cantidad) {
        if (producto.venderProducto(cantidad)) {
            total += producto.getPrecio() * cantidad;
            System.out.println("Venta realizada correctamente.");
        }
    }

    public void mostrarTotal() {
        System.out.println("Total a pagar: $" + total);
    }
}
