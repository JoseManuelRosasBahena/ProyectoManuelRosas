import java.time.LocalDate; 
import java.util.Scanner; 

public class ControlAutomovil {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        int anoActual = LocalDate.now().getYear();
        System.out.println("=== DATOS DE VEHÍCULO: AUTOMÓVIL ===");
        
        System.out.print("Ingrese la marca: ");
        String marca = sc.nextLine();
        System.out.print("Ingrese el año de fabricación: ");
        int ano = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese la velocidad máxima (km/h): ");
        double velMax = Double.parseDouble(sc.nextLine());
        
        Automovil auto = new Automovil(marca, ano, velMax);

        System.out.println("\n--- Pruebas de Comportamiento ---");
        // Prueba C2
        int antiguedad = auto.calcularAntiguedad(anoActual);
        System.out.println("Antigüedad: " + antiguedad + " años.");
        
        // Prueba C1
        if (auto.encender(anoActual)) { 
            System.out.println("✅ El vehículo encendió (Antigüedad <= 2 años)."); 
        } else { 
            System.out.println("❌ El vehículo no puede encender (Antigüedad > 2 años)."); 
        }
        
        sc.close();
    }
    
    public static void main(String[] args) {
        new ControlAutomovil().ejecutar();
    }
}