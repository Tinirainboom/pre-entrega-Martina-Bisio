package app;

import model.Producto;
import model.PedidoItem;
import model.Pedido;
import service.InventarioService;
import service.PedidoService;
import exceptions.ProductoNoEncontradoException;
import exceptions.StockInsuficienteException;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final InventarioService inventario = new InventarioService();
    private static final PedidoService pedidos = new PedidoService(inventario);

    public static void main(String[] args) {
        System.out.println("=== EduMerch — Tienda de Recursos Académicos ===");
        cargarProductosIniciales();
        boolean running = true;
        while (running) {
            mostrarMenu();
            int opt = leerEntero("Seleccione una opción: ");
            switch (opt) {
                case 1 -> opcionAgregarProducto();
                case 2 -> opcionListarProductos();
                case 3 -> opcionCrearPedido();
                case 4 -> opcionListarPedidos();
                case 0 -> {
                    running = false;
                    System.out.println("Saliendo del sistema... ¡Gracias por usar EduMerch!");
                }
                default -> System.out.println("Opción inválida.");
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n1) Agregar producto");
        System.out.println("2) Listar productos");
        System.out.println("3) Crear pedido");
        System.out.println("4) Listar pedidos");
        System.out.println("0) Salir");
    }

    private static void cargarProductosIniciales() {
        inventario.agregarProducto("Guía de Ejercicios de Álgebra I", 1500.0, 10);
        inventario.agregarProducto("PDF Teoría de Ondas", 900.0, 25);
        inventario.agregarProducto("Taza E=mc²", 2500.0, 5);
        inventario.agregarProducto("Sticker Matemático '√-1 love you'", 500.0, 30);
        inventario.agregarProducto("Libro Física Moderna Vol. 1", 7500.0, 7);
    }

    private static void opcionAgregarProducto() {
        System.out.println("-- Agregar Producto --");
        System.out.print("Nombre: ");
        String nombre = sc.nextLine().trim();
        double precio = leerDouble("Precio: ");
        int stock = leerEntero("Cantidad en stock: ");
        Producto p = inventario.agregarProducto(nombre, precio, stock);
        System.out.println("Producto agregado: " + p);
    }

    private static void opcionListarProductos() {
        System.out.println("-- Productos Disponibles --");
        List<Producto> lista = inventario.listarProductos();
        if (lista.isEmpty()) {
            System.out.println("No hay productos.");
            return;
        }
        lista.forEach(System.out::println);
    }

    private static void opcionCrearPedido() {
        System.out.println("-- Crear Pedido --");
        List<PedidoItem> items = new ArrayList<>();
        while (true) {
            opcionListarProductos();
            int id = leerEntero("Ingrese ID de producto (0 para terminar): ");
            if (id == 0) break;
            try {
                Producto p = inventario.buscarPorId(id);
                int cant = leerEntero("Cantidad: ");
                if (cant <= 0) {
                    System.out.println("Cantidad inválida.");
                    continue;
                }
                items.add(new PedidoItem(p, cant));
            } catch (ProductoNoEncontradoException e) {
                System.out.println(e.getMessage());
            }
        }

        if (items.isEmpty()) {
            System.out.println("Pedido vacío. Abortando.");
            return;
        }

        try {
            Pedido pedido = pedidos.crearPedido(items);
            System.out.println("Pedido creado con éxito:\n" + pedido);
        } catch (StockInsuficienteException | ProductoNoEncontradoException e) {
            System.out.println("Error al crear pedido: " + e.getMessage());
        }
    }

    private static void opcionListarPedidos() {
        System.out.println("-- Pedidos Realizados --");
        List<Pedido> lista = pedidos.listarPedidos();
        if (lista.isEmpty()) {
            System.out.println("No hay pedidos.");
            return;
        }
        lista.forEach(p -> System.out.println(p + "\n"));
    }

    private static int leerEntero(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }

    private static double leerDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                String line = sc.nextLine().trim();
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número (decimales con punto).");
            }
        }
    }
}
