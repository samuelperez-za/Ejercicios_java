
import java.util.ArrayList;
import java.util.List;

public class Carrito {
    private List<Producto> productos;
    private List<Integer> cantidades;

    public Carrito() {
        productos = new ArrayList<>();
        cantidades = new ArrayList<>();
    }

    public void agregarProducto(Producto producto, int cantidad) {
        productos.add(producto);
        cantidades.add(cantidad);
        producto.reducirStock(cantidad);
    }

    public double calcularTotal() {
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            total += productos.get(i).getPrecio() * cantidades.get(i);
        }
        return total;
    }

    public void mostrarCarrito() {
        System.out.println("Carrito:");
        for (int i = 0; i < productos.size(); i++) {
            System.out.println("- " + productos.get(i).getNombre() + " x" + cantidades.get(i) + " = $" + (productos.get(i).getPrecio() * cantidades.get(i)));
        }
        System.out.println("Total: $" + calcularTotal());
    }
}
