import java.util.Scanner; 

public class ControlTarea {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== SISTEMA DE GESTIÓN DE TAREAS ===");
        
        // Lectura de datos
        System.out.print("Ingrese la descripción de la tarea: ");
        String desc = sc.nextLine();
        System.out.print("Ingrese la prioridad (Baja/Media/Alta): ");
        String prio = sc.nextLine();
        
        Estudiante tarea = new Estudiante(desc, prio);

        System.out.println("\n--- TAREA INICIAL ---");
        System.out.println("Prioridad: " + tarea.getPrioridad());
        System.out.println("Estado: " + (tarea.isCompletada() ? "Completada" : "Pendiente"));

        System.out.println("\n--- COMPORTAMIENTO 2: Verificación de Urgencia ---");
        if (tarea.esUrgente()) {
            System.out.println("❗ La tarea '" + tarea.getDescripcion() + "' es URGENTE.");
        } else {
            System.out.println("✅ La tarea no es considerada urgente en este momento.");
        }
        
        System.out.println("\n--- COMPORTAMIENTO 1: Marcar como Completada ---");
        // Se llama al comportamiento 1
        tarea.marcarComoCompletada(); 
        
        System.out.println("Estado Actual: " + (tarea.isCompletada() ? "Completada" : "Pendiente"));
        
        // Se vuelve a probar el comportamiento 2 después del cambio
        System.out.println("¿Sigue siendo Urgente? " + tarea.esUrgente()); 

        sc.close();
    }
    
    public static void main(String[] args) {
        new ControlTarea().ejecutar();
    }
}