import java.util.Scanner; 

public class ControlProcesadorCadena {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== PROCESAMIENTO DE CADENAS DE TEXTO ===");
        
        // Lectura de datos
        System.out.print("Ingrese la cadena de texto: ");
        String cadena = sc.nextLine();
        System.out.print("Ingrese el ID del módulo: ");
        String id = sc.nextLine();
        System.out.print("Ingrese la longitud máxima permitida: ");
        int max = Integer.parseInt(sc.nextLine());
        
        ProcesadorCadena pc = new ProcesadorCadena(cadena, id, max);

        System.out.println("\n--- ESTADO INICIAL ---");
        System.out.println("Cadena actual: \"" + pc.getCadenaActual() + "\"");

        System.out.println("\n--- COMPORTAMIENTO 1: Agregar Prefijo ---");
        System.out.print("Ingrese el prefijo a agregar: ");
        String prefijo = sc.nextLine();
        
        // Prueba C1
        String cadenaConPrefijo = pc.agregarPrefijo(prefijo);
        System.out.println("Cadena Resultante: \"" + cadenaConPrefijo + "\"");
        
        System.out.println("\n--- COMPORTAMIENTO 2: Conteo de Espacios ---");
        
        // Prueba C2
        int espacios = pc.contarEspacios();
        System.out.println("Cantidad de espacios en blanco: " + espacios);
        
        sc.close();
    }
    
    public static void main(String[] args) {
        new ControlProcesadorCadena().ejecutar();
    }
}
