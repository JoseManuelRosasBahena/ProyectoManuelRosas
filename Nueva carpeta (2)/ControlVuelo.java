import java.util.Scanner; 

public class ControlVuelo {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== SISTEMA DE RESERVAS AÉREAS ===");
        
        // Lectura de datos
        System.out.print("Ingrese el código de vuelo: ");
        String codigo = sc.nextLine();
        System.out.print("Ingrese la capacidad máxima de asientos: ");
        int capacidad = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese asientos reservados inicialmente: ");
        int iniciales = Integer.parseInt(sc.nextLine());
        
        Vuelo vuelo = new Vuelo(codigo, capacidad, iniciales);

        System.out.println("\n--- ESTADO INICIAL DEL VUELO " + vuelo.getCodigoVuelo() + " ---");
        System.out.println("Capacidad Total: " + vuelo.getCapacidadMaxima());
        System.out.println("Asientos Reservados: " + vuelo.getAsientosReservados());

        System.out.println("\n--- COMPORTAMIENTO 2: Porcentaje de Ocupación Inicial ---");
        double ocupacionInicial = vuelo.calcularPorcentajeOcupacion();
        System.out.println("Ocupación: " + String.format("%.2f", ocupacionInicial) + "%");
        
        System.out.println("\n--- COMPORTAMIENTO 1: Intento de Reserva de 2 Asientos ---");
        
        // Primera reserva
        if (vuelo.reservarAsiento()) {
            System.out.println("✅ Reserva 1 exitosa.");
        } else {
            System.out.println("❌ Vuelo lleno, reserva 1 fallida.");
        }
        
        // Segunda reserva
        if (vuelo.reservarAsiento()) {
            System.out.println("✅ Reserva 2 exitosa.");
        } else {
            System.out.println("❌ Vuelo lleno, reserva 2 fallida.");
        }
        
        System.out.println("\n--- ESTADO FINAL ---");
        System.out.println("Reservados Final: " + vuelo.getAsientosReservados());
        
        // Prueba C2 final
        double ocupacionFinal = vuelo.calcularPorcentajeOcupacion();
        System.out.println("Ocupación Final: " + String.format("%.2f", ocupacionFinal) + "%");
        
        sc.close();
    }
    
    public static void main(String[] args) {
        new ControlVuelo().ejecutar();
    }
}
