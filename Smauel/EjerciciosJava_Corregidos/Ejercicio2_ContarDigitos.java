
import java.util.Scanner;
public class Ejercicio2_ContarDigitos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();
        int digitos = String.valueOf(Math.abs(num)).length();
        System.out.println("Cantidad de dígitos: " + digitos);
        sc.close();
    }
}
