package pre.entrega.marcos.apaza;

import java.util.ArrayList;
import java.util.Scanner;

public class Menu {

    private ArrayList<Producto> productos = new ArrayList<>();
    private ArrayList<Pedido> pedidos = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void iniciar() {
        int opcion;
        do {
            System.out.println("===== MENU PRINCIPAL =====");
            System.out.println("1. Agregar producto");
            System.out.println("2. Listar productos");
            System.out.println("3. Buscar/Actualizar producto");
            System.out.println("4. Eliminar producto");
            System.out.println("5. Crear pedido");
            System.out.println("6. Listar pedidos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 1 ->
                    agregarProducto();
                case 2 ->
                    listarProductos();
                case 3 ->
                    buscarActualizarProducto();
                case 4 ->
                    eliminarProducto();
                case 5 ->
                    crearPedido();
                case 6 ->
                    listarPedidos();
                case 0 ->
                    System.out.println("Saliendo del sistema...");
                default ->
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);
    }

    private void agregarProducto() {
        System.out.print("Nombre del producto: ");
        String nombre = sc.nextLine();
        System.out.print("Precio: ");
        double precio = sc.nextDouble();
        System.out.print("Stock: ");
        int stock = sc.nextInt();
        sc.nextLine();

        productos.add(new Producto(nombre, precio, stock));
        System.out.println("Producto agregado correctamente!");
    }

    private void listarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos registrados");
        } else {
            System.out.println("=== LISTA DE PRODUCTOS ===");
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    private void buscarActualizarProducto() {
        System.out.print("Ingrese el ID del producto: ");
        int id = sc.nextInt();
        sc.nextLine();

        Producto encontrado = buscarPorId(id);
        if (encontrado == null) {
            System.out.println("Producto no encontrado");
            return;
        }

        System.out.println("Producto encontrado: \n" + encontrado);
        System.out.print("Desea actualizar precio o stock? (p/s): ");
        char opcion = sc.next().toLowerCase().charAt(0);

        if (opcion == 'p') {
            System.out.print("Nuevo precio: ");
            double nuevoPrecio = sc.nextDouble();
            encontrado.setPrecio(nuevoPrecio);
            System.out.println("Precio actualizado.");
        } else if (opcion == 's') {
            System.out.print("Nuevo stock: ");
            int nuevoStock = sc.nextInt();
            if (nuevoStock >= 0) {
                encontrado.setStock(nuevoStock);
                System.out.println("Stock actualizado.");
            } else {
                System.out.println("El stock no puede ser negativo.");
            }
        }
    }

    private void eliminarProducto() {
        System.out.print("Ingrese ID del producto a eliminar: ");
        int id = sc.nextInt();
        sc.nextLine();

        Producto p = buscarPorId(id);
        if (p != null) {
            productos.remove(p);
            System.out.println("Producto eliminado.");
        } else {
            System.out.println("Producto no encontrado.");
        }
    }

    private Producto buscarPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    private void crearPedido() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos disponibles.");
            return;
        }

        Pedido pedido = new Pedido();

        while (true) {
            listarProductos();
            System.out.print("Ingrese ID del producto a agregar (0 para finalizar): ");
            int id = sc.nextInt();
            if (id != 0) {

                Producto prod = buscarPorId(id);
                if (prod == null) {
                    System.out.println("Producto no encontrado");
                    continue;
                }

                System.out.print("Cantidad: ");
                int cant = sc.nextInt();
                try {
                    if (prod.reducirStock(cant)) {
                        pedido.agregarLinea(prod, cant);
                        System.out.println("Producto agregado");
                    }
                } catch (StockInsuficienteException e) {
                    System.out.println("⚠Error: " + e.getMessage());
                }

            } else {
                break;
            }
        }
        if (!pedido.getLineas().isEmpty()) {
            pedidos.add(pedido);
            System.out.println("Pedido creado correctamente.");
        } else {
            System.out.println("No se agrego ningún producto. Pedido cancelado.");
        }

    }

    private void listarPedidos() {
        if (pedidos.isEmpty()) {
            System.out.println("No hay pedidos realizados.");
        } else {
            for (Pedido p : pedidos) {
                p.mostrarPedido();
                System.out.println("------------------");
            }
        }
    }
}
