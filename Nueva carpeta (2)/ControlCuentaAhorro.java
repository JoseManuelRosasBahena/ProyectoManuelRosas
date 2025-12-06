import java.util.Scanner; 

public class ControlCuentaAhorro {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== SISTEMA DE CUENTA DE AHORRO ===");
        
        // CORRECCIÓN: Uso de nextLine() y parseo para evitar errores de buffer
        System.out.print("Ingrese el número de cuenta: ");
        String cuenta = sc.nextLine();
        System.out.print("Ingrese el nombre del titular: ");
        String titular = sc.nextLine();
        System.out.print("Ingrese el saldo inicial: ");
        double saldo = Double.parseDouble(sc.nextLine());
        CuentaAhorro c = new CuentaAhorro(cuenta, titular, saldo);

        System.out.println("\n=== COMPORTAMIENTO 1: Depósito ===");
        System.out.print("Ingrese la cantidad a depositar: ");
        double deposito = Double.parseDouble(sc.nextLine());
        c.depositar(deposito);
        System.out.println("Saldo después del depósito: $" + String.format("%.2f", c.getSaldo()));

        System.out.println("\n=== COMPORTAMIENTO 2: Retiro ===");
        System.out.print("Ingrese la cantidad a retirar: ");
        double retiro = Double.parseDouble(sc.nextLine());
        
        if (c.retirar(retiro)) { 
            System.out.println("✅ Retiro exitoso."); 
        } else { 
            System.out.println("❌ Fondos insuficientes o cantidad inválida.");
        }
        System.out.println("Saldo final: $" + String.format("%.2f", c.getSaldo()));
        
        sc.close(); // CORRECCIÓN: Cierre del Scanner
    }
    
    public static void main(String[] args) {
        new ControlCuentaAhorro().ejecutar();
    }
}
