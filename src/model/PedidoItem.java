package model;

public class PedidoItem {
    private Producto producto;
    private int cantidad;

    public PedidoItem(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getSubtotal() { return producto.getPrecio() * cantidad; }

    @Override
    public String toString() {
        return String.format("%s | Cant: %d | Subtotal: %.2f", producto.getNombre(), cantidad, getSubtotal());
    }
}
