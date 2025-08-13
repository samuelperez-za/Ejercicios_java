
import java.util.Scanner;
public class Ejercicio8_FrecuenciaParesImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pares = 0, impares = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Ingrese un número: ");
            int num = sc.nextInt();
            if (num % 2 == 0) pares++;
            else impares++;
        }
        System.out.println("Cantidad de pares: " + pares);
        System.out.println("Cantidad de impares: " + impares);
        sc.close();
    }
}
