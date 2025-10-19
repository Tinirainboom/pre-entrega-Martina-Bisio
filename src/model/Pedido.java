package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contador = 1;
    private final int id;
    private List<PedidoItem> items;

    public Pedido() {
        this.id = contador++;
        this.items = new ArrayList<>();
    }

    public int getId() { return id; }
    public void agregarItem(PedidoItem item) { this.items.add(item); }
    public List<PedidoItem> getItems() { return items; }
    public double getTotal() { return items.stream().mapToDouble(PedidoItem::getSubtotal).sum(); }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pedido #").append(id).append("\n");
        for (PedidoItem it: items) sb.append("  - ").append(it.toString()).append("\n");
        sb.append(String.format("Total: %.2f", getTotal()));
        return sb.toString();
    }
}
