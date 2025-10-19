package service;

import model.Pedido;
import model.PedidoItem;
import model.Producto;
import exceptions.StockInsuficienteException;
import exceptions.ProductoNoEncontradoException;

import java.util.ArrayList;
import java.util.List;

public class PedidoService {
    private final List<Pedido> pedidos = new ArrayList<>();
    private final InventarioService inventario;

    public PedidoService(InventarioService inventario) {
        this.inventario = inventario;
    }

    public Pedido crearPedido(List<PedidoItem> items)
            throws StockInsuficienteException, ProductoNoEncontradoException {

        for (PedidoItem it : items) {
            Producto p = inventario.buscarPorId(it.getProducto().getId());
            if (p.getStock() < it.getCantidad()) {
                throw new StockInsuficienteException("Stock insuficiente para producto: " + p.getNombre());
            }
        }

        Pedido pedido = new Pedido();
        for (PedidoItem it : items) {
            Producto p = inventario.buscarPorId(it.getProducto().getId());
            p.descontarStock(it.getCantidad());
            pedido.agregarItem(new PedidoItem(p, it.getCantidad()));
        }
        pedidos.add(pedido);
        return pedido;
    }

    public List<Pedido> listarPedidos() {
        return new ArrayList<>(pedidos);
    }
}
