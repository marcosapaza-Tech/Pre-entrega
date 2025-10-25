
package pre.entrega.marcos.apaza;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private static int contador = 1;
    private int id;
    private ArrayList<LineaPedido> lineas = new ArrayList<>();

    public Pedido() {
        this.id = contador++;
    }

    public void agregarLinea(Producto producto, int cantidad) {
        lineas.add(new LineaPedido(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0;
        for (LineaPedido l : lineas) {
            total += l.calcularSubtotal();
        }
        return total;
    }

    public void mostrarPedido() {
        System.out.println("Pedido numero: " + id);
        for (LineaPedido lin : lineas) {
            System.out.println("  " + lin);
        }
        System.out.printf("TOTAL: ", calcularTotal());
    }

    public ArrayList<LineaPedido> getLineas() {
    return lineas;
}
}
