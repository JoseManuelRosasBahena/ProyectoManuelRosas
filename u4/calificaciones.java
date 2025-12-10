import java.util.InputMismatchException;
import java.util.Scanner;

public class calificaciones {

    // Función que clasifica la calificación
    public static String clasificarCalificacion(double calificacion) {
        // Uso de if-else anidados para clasificar
        if (calificacion >= 90 && calificacion <= 100) {
            return "Sobresaliente";
        } else if (calificacion >= 80 && calificacion <= 89) {
            return "Notable";
        } else if (calificacion >= 70 && calificacion <= 79) {
            return "Aprobatorio";
        } else if (calificacion >= 0 && calificacion <= 69) {
            return "Reprobatorio";
        } else {
            return "Calificación fuera de rango (0-100)";
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n### 5. Clasificador de Calificaciones ###");
        
        double calificacionUsuario = 0.0;
        
        // El programa principal debe pedir la calificación al usuario
        while (true) {
            try {
                System.out.print("Ingrese la calificación numérica (0-100): ");
                calificacionUsuario = scanner.nextDouble();
                if (calificacionUsuario >= 0 && calificacionUsuario <= 100) {
                    break;
                } else {
                    System.out.println("La calificación debe estar entre 0 y 100.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Ingrese un número.");
                scanner.nextLine(); // Limpiar el buffer
            }
        }

        // usar la función para mostrar el resultado
        String resultado = clasificarCalificacion(calificacionUsuario);
        System.out.printf("La calificación %.2f se clasifica como: %s\n", calificacionUsuario, resultado);
        
        scanner.close();
    }
}
