
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Producto[] productos = {
            new Producto(1, "Camisa", 25000, 30),
            new Producto(2, "Pantalón", 40000, 30),
            new Producto(3, "Zapatos", 60000, 25)
        };

        System.out.print("Ingrese su nombre: ");
        Cliente cliente = new Cliente(sc.nextLine());

        Carrito carrito = new Carrito();
        int opcion;

        
        do {
            System.out.println("\nMenú de compras:");
            for (Producto p : productos) {
                System.out.println(p);
            }
            System.out.println("4. Ver carrito");
            System.out.println("5. Finalizar compra");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 3) {
                Producto p = productos[opcion - 1];
                System.out.print("Cantidad a comprar: ");
                int cantidad = sc.nextInt();
                if (p.hayStock(cantidad)) {
                    carrito.agregarProducto(p, cantidad);
                    System.out.println("Producto añadido al carrito.");
                } else {
                    System.out.println("No hay suficiente stock.");
                }
            } else if (opcion == 4) {
                carrito.mostrarCarrito();
            } else if (opcion == 5) {
                System.out.println("\nGracias por su compra, " + cliente.getNombre() + "!");
                carrito.mostrarCarrito();
                break;
            }

        } while (opcion != 0);

        sc.close();
    }
}
