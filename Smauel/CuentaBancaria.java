import java.util.Scanner;

public class CuentaBancaria {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    // Constructor
    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void mostrarDatos() {
        System.out.println("Titular: " + titular);
        System.out.println("Número de Cuenta: " + numeroCuenta);
        System.out.printf("Saldo: $%.2f\n", saldo);
    }

    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            System.out.printf("Depósito exitoso. Nuevo saldo: $%.2f\n", saldo);
        } else {
            System.out.println("La cantidad a depositar debe ser mayor que cero.");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad > 0) {
            if (cantidad <= saldo) {
                saldo -= cantidad;
                System.out.printf("Retiro exitoso. Nuevo saldo: $%.2f\n", saldo);
            } else {
                System.out.println("Fondos insuficientes.");
            }
        } else {
            System.out.println("La cantidad a retirar debe ser mayor que cero.");
        }
    }

    public void transferir(CuentaBancaria otraCuenta, double cantidad) {
        if (otraCuenta != null && cantidad > 0 && cantidad <= saldo) {
            this.saldo -= cantidad;
            otraCuenta.saldo += cantidad;
            System.out.printf("Transferencia de $%.2f a %s realizada con éxito.\n", cantidad, otraCuenta.titular);
        } else {
            System.out.println("Transferencia fallida: Verifica la cantidad o el saldo disponible.");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del titular de la cuenta 1: ");
        String titular1 = scanner.nextLine();
        System.out.print("Ingrese el número de cuenta 1: ");
        String numeroCuenta1 = scanner.nextLine();
        System.out.print("Ingrese el saldo inicial de la cuenta 1: ");
        double saldo1 = scanner.nextDouble();
        scanner.nextLine(); 

        CuentaBancaria cuenta1 = new CuentaBancaria(titular1, numeroCuenta1, saldo1);

        System.out.print("\nIngrese el nombre del titular de la cuenta 2: ");
        String titular2 = scanner.nextLine();
        System.out.print("Ingrese el número de cuenta 2: ");
        String numeroCuenta2 = scanner.nextLine();
        System.out.print("Ingrese el saldo inicial de la cuenta 2: ");
        double saldo2 = scanner.nextDouble();

        CuentaBancaria cuenta2 = new CuentaBancaria(titular2, numeroCuenta2, saldo2);

        int opcion;
        do {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Mostrar datos de cuentas");
            System.out.println("2. Depositar en cuenta 1");
            System.out.println("3. Retirar de cuenta 1");
            System.out.println("4. Transferir de cuenta 1 a cuenta 2");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("\nDatos de Cuenta 1:");
                    cuenta1.mostrarDatos();
                    System.out.println("\nDatos de Cuenta 2:");
                    cuenta2.mostrarDatos();
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a depositar en cuenta 1: ");
                    double deposito = scanner.nextDouble();
                    cuenta1.depositar(deposito);
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad a retirar de cuenta 1: ");
                    double retiro = scanner.nextDouble();
                    cuenta1.retirar(retiro);
                    break;
                case 4:
                    System.out.print("Ingrese la cantidad a transferir de cuenta 1 a cuenta 2: ");
                    double transferencia = scanner.nextDouble();
                    cuenta1.transferir(cuenta2, transferencia);
                    break;
                case 5:
                    System.out.println("Gracias por usar el sistema bancario.");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }

        } while (opcion != 5);

        scanner.close();
    }
}
