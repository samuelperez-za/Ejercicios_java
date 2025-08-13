
import java.util.Scanner;
public class Ejercicio1_NumeroPrimo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();
        boolean esPrimo = num > 1;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                esPrimo = false;
                break;
            }
        }
        System.out.println(num + (esPrimo ? " es primo" : " no es primo"));
        sc.close();
    }
}
