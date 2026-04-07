package run;

import Models.Cliente;
import Models.Cuenta;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        //Se solicita el nombre del cliente
        System.out.print("Ingrese nombre del cliente: ");
        String nombre = sc.nextLine();

        //Se solicita el número de cuenta del cliente
        System.out.print("Ingrese número de cuenta: ");
        String numeroCuenta = sc.nextLine();

        //Se solicita el saldo inicial de la cuenta del cliente
        System.out.print("Ingrese saldo inicial: ");
        double saldo = sc.nextDouble();

        //Se crean los objetos de las clases
        Cliente cliente = new Cliente(nombre, numeroCuenta);
        Cuenta cuenta = new Cuenta(saldo, cliente);

        int opcion;
        //Se establece un ciclo do-while. Que repite el menú mientras la opción seleccionada no sea la 4.
        do {

            System.out.println("\n----- Menú cajero -----");
            System.out.println("1. Depositar dinero");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Consultar saldo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println(" ");
                    System.out.print("Ingrese monto a depositar: "); //Se solicita el monto a depositar
                    double deposito = sc.nextDouble();
                    cuenta.depositarDinero(deposito);
                    break;
                case 2:
                    System.out.println(" ");
                    System.out.print("Ingrese monto a retirar: "); //Se solicita el monto a retirar
                    double retiro = sc.nextDouble();
                    cuenta.retirarDinero(retiro);
                    break;
                case 3:
                    System.out.println(" ");
                    cuenta.consultarSaldo(); //Con los métodos se muestra el saldo de la cuenta
                    break;
                case 4:
                    System.out.println(" ");
                    System.out.print("Gracias por usar el cajero!"); //Se sale del menú
                    break;
                default:
                    System.out.print("Opción inválida, ingrese nuevamente!");
            }
        } while (opcion != 4);
        sc.close();
    }
}
