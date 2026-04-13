public class CuentaBancaria {

    // Atributos privados
    private String nombreTitular;
    private double saldo;

    // Constructor público
    public CuentaBancaria(String nombreTitular, double saldo) {
        this.nombreTitular = nombreTitular;
        this.saldo = saldo;
    }

    // Método para mostrar información
    public void mostrarInformacion() {
        System.out.println("Titular: " + nombreTitular);
        System.out.println("Saldo actual: " + saldo);
        System.out.println("------------------------");
    }

    // Método para depositar
    public void depositar(double monto) {
        saldo += monto;
        System.out.println("Se depositó: " + monto);
    }

    // Método para retirar
    public void retirar(double monto) {
        if (saldo >= monto) {
            saldo -= monto;
            System.out.println("Se retiró: " + monto);
        } else {
            System.out.println("Fondos insuficientes");
        }
    }
}