import java.time.LocalDate;
import java.util.Scanner;

public class ControlTemperatura {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== REGISTRO DE TEMPERATURA ===");
        
        // Lectura de datos
        System.out.print("Ingrese el valor de la temperatura: ");
        double valor = Double.parseDouble(sc.nextLine());
        System.out.print("Ingrese la unidad (C/F): ");
        String unidad = sc.nextLine();
        
        // La fecha se genera automáticamente para simplificar
        String fecha = LocalDate.now().toString(); 
        
        RegistroTemperatura registro = new RegistroTemperatura(valor, unidad, fecha);

        System.out.println("\n--- REGISTRO CREADO ---");
        System.out.println("Fecha: " + registro.getFechaRegistro());
        System.out.println("Valor Inicial: " + String.format("%.2f", registro.getValor()) + " " + registro.getUnidad());

        System.out.println("\n--- COMPORTAMIENTO 2: Verificación de Temperatura Extrema ---");
        if (registro.esExtrema()) {
            System.out.println("🌡️ ¡ALERTA! Temperatura considerada EXTREMA (> 40°C).");
        } else {
            System.out.println("✅ Temperatura dentro del rango normal.");
        }
        
        System.out.println("\n--- COMPORTAMIENTO 1: Conversión de Unidad ---");
        registro.convertirUnidad(); // Realiza la conversión y actualiza el objeto
        
        System.out.println("Nuevo Valor: " + String.format("%.2f", registro.getValor()) + " " + registro.getUnidad());

        // Se vuelve a probar el comportamiento 2 después de la conversión
        System.out.println("\n--- Re-verificación de Urgencia ---");
        System.out.println("¿La temperatura sigue siendo Extrema? " + registro.esExtrema()); 
        
        sc.close();
    }
    
    public static void main(String[] args) {
        new ControlTemperatura().ejecutar();
    }
}