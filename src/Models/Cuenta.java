package Models;

public class Cuenta {
    private double saldo;
    private Cliente cliente;

    public Cuenta() {
    }

    public Cuenta(double saldo, Cliente cliente) {
        this.saldo = saldo;
        this.cliente = cliente;
    }

    public void depositarDinero(double monto){
        if (monto > 0) {
            saldo += monto;
            System.out.println("El depósito se ha realizado correctamente!");
        } else {
            System.out.println("Monto de depósito inválido!");
        }
    }

    public void retirarDinero(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
            System.out.println("El retiro se ha realizado correctamente!");
        } else {
            System.out.println("Monto inválido o fondos insuficientes!");
        }
    }

    public void consultarSaldo() {

        System.out.println("Cliente: " + cliente.getNombre());
        System.out.println("Número de cuenta: " + cliente.getNumeroCuenta());
        System.out.println("Saldo disponible: $" + saldo);
    }



}
