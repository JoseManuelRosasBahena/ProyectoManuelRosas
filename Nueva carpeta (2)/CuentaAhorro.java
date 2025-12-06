public class CuentaAhorro {
    // Atributos privados...
    private String numeroCuenta;
    private String titular;
    private double saldo;
    
    // ... Constructor, Getters/Setters, y Comportamientos 1 y 2
    // ...
    public CuentaAhorro(String numeroCuenta, String titular, double saldo) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
    }
    public double getSaldo() { return saldo; }
    public void depositar(double cantidad) { if (cantidad > 0) saldo += cantidad; }
    public boolean retirar(double cantidad) { 
        if (cantidad > 0 && cantidad <= saldo) { saldo -= cantidad; return true; }
        return false;
    }
}