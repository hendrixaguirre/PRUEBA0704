package run;

import Models.Producto;
import Models.Venta;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Producto p1 = new Producto("001", "Tacos", 50, 10);
        Producto p2 = new Producto("002", "Enchilada", 60, 5);
        Producto p3 = new Producto("003", "Churro", 35, 3);

        Venta venta = new Venta();

        int opcion;

        do {
            System.out.println("\n----- Sistema de ventas -----");
            System.out.println("1. Mostrar productos");
            System.out.println("2. Vender producto");
            System.out.println("3. Mostrar total a pagar");
            System.out.println("4. Salir");
            System.out.println("------------------------------");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    p1.mostrarProducto();
                    p2.mostrarProducto();
                    p3.mostrarProducto();
                    break;
                case 2:

                    System.out.println("1. Tacos");
                    System.out.println("2. enchilada");
                    System.out.println("3. Churro");
                    System.out.print("Seleccione producto: ");
                    int seleccion = sc.nextInt();



                    System.out.print("Ingrese la cantidad: ");

                    int cantidad = sc.nextInt();

                    if (cantidad <= 0) {
                        System.out.println("La cantidad ingresada es inválida!");
                        break;
                    }
                    switch (seleccion) {
                        case 1:
                            venta.agregarVenta(p1, cantidad);
                            break;
                        case 2:
                            venta.agregarVenta(p2, cantidad);
                            break;
                        case 3:
                            venta.agregarVenta(p3, cantidad);
                            break;
                        default:
                            System.out.println("Producto inválido!");
                    }
                    break;
                case 3:
                    venta.mostrarTotal();
                    break;
                case 4:
                    System.out.println("Gracias por usar el sistema!");
                    break;
                default:
                    System.out.println("La opción ingresada es inválida!");
            }
        } while (opcion != 4);
        sc.close();
    }
}
