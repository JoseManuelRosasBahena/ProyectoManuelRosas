import java.time.LocalDate; 
import java.util.Scanner;

public class ControlReservaLibros {
    Scanner sc = new Scanner(System.in);
    private int anoActual;

    public ControlReservaLibros() {
        anoActual = LocalDate.now().getYear(); 
    }

    public void ejecutar() {
        System.out.println("=== SISTEMA DE RESERVA DE LIBROS (MODULAR) ===");
        
        // CORRECCIÓN: Uso de nextLine() y parseo para evitar errores de buffer
        System.out.print("Ingrese ID del libro: ");
        int id = Integer.parseInt(sc.nextLine()); 
        System.out.print("Ingrese Título: ");
        String titulo = sc.nextLine();
        System.out.print("Ingrese Año de Publicación: ");
        int ano = Integer.parseInt(sc.nextLine()); 
        
        ArticuloBibliografico libro = new ArticuloBibliografico(id, titulo, "Autor X", ano);

        System.out.println("\n--- Prueba de Comportamiento ---");
        System.out.println("Antigüedad: " + libro.calcularAntiguedad(anoActual) + " años.");
        
        // Uso de Comportamiento 2 (lógica de reserva)
        if (libro.esReservable(anoActual)) {
            System.out.println("✅ El libro es reservable.");
            libro.setReservado(true);
            System.out.println("Estado de reserva: " + libro.isReservado());
        } else {
            System.out.println("❌ El libro NO es reservable por ser reciente.");
        }
        
        sc.close(); // CORRECCIÓN: Cierre del Scanner
    }
    
    public static void main(String[] args) {
        new ControlReservaLibros().ejecutar();
    }
}
