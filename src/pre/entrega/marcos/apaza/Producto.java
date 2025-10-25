package pre.entrega.marcos.apaza;

public class Producto {

    private int id;
    private String nombre;
    private double precio;
    private int stock;
    private static int contadorProductos = 1;

    public Producto(String nombre, double precio, int stock) {
        this.id = contadorProductos++;
        this.nombre = nombre;
        setStock(stock);
        setPrecio(precio);
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
        } else {
            System.out.println("Error, precio invalido");
        }

    }

    public void setStock(int stock) {
        if (stock >= 0) {
            this.stock = stock;
            if (stock == 0) {
                System.out.println("Stock del producto '" + nombre + " agotado");
            }
        } else {
            System.out.println("Error, no se puede asignar stock negativo");
        }
    }

    public boolean reducirStock(int cantidad) throws StockInsuficienteException {
        if (cantidad <= 0) {
            throw new StockInsuficienteException("Cantidad invalida para el producto: " + nombre);
        }

        if (cantidad > stock) {
            throw new StockInsuficienteException("No hay suficiente stock del producto: " + nombre);
        }

        stock -= cantidad;
        if (stock == 0) {
            System.out.println("El producto '" + nombre + " se quedo sin stock");
        }
        return true;
    }

    public static int getContadorProductos() {
        return contadorProductos;
    }

    @Override
    public String toString() {
        return "ID: " + id + " Nombre: " + nombre + " Precio: " + precio + " Stock:" + stock;
    }

}
