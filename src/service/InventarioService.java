package service;

import model.Producto;
import exceptions.ProductoNoEncontradoException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventarioService {
    private final List<Producto> productos = new ArrayList<>();

    public Producto agregarProducto(String nombre, double precio, int stock) {
        Producto p = new Producto(nombre, precio, stock);
        productos.add(p);
        return p;
    }

    public List<Producto> listarProductos() {
        return new ArrayList<>(productos);
    }

    public Producto buscarPorId(int id) throws ProductoNoEncontradoException {
        Optional<Producto> op = productos.stream().filter(p -> p.getId() == id).findFirst();
        if (op.isPresent()) return op.get();
        throw new ProductoNoEncontradoException("Producto con ID " + id + " no encontrado.");
    }
}

