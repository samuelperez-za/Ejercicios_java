
import java.util.Scanner;
public class Ejercicio4_InvertirNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un número: ");
        int num = sc.nextInt();
        String invertido = new StringBuilder(String.valueOf(num)).reverse().toString();
        System.out.println("Número invertido: " + invertido);
        sc.close();
    }
}
