
import java.util.Scanner;
public class Ejercicio3_SumaDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();
        int suma = 0, n = Math.abs(num);
        while (n > 0) {
            suma += n % 10;
            n /= 10;
        }
        System.out.println("Suma de los dígitos: " + suma);
        sc.close();
    }
}
