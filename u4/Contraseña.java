 import java.util.Scanner;

public class Contraseña {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n### 2. Validador de Contraseña Simple ###");
        
         String CONTRASENA_SECRETA = "manuel1234"; 
         int MAX_INTENTOS = 3; 
        int intentos = 0;
        boolean accesoConcedido = false;

        
        while (intentos < MAX_INTENTOS) {
            System.out.printf(" Ingrese la contraseña: ", intentos + 1);
            
            String contrasenaUsuario = scanner.nextLine(); 
            
            if (contrasenaUsuario.equals(CONTRASENA_SECRETA)) {
                System.out.println("Acceso concedido");
                accesoConcedido = true;
                break; 
            } else {
                System.out.println("Contraseña incorrecta. Intente de nuevo.");
                intentos++;
            }
        }

        
        if (!accesoConcedido) {
            System.out.println("Acceso denegado. Contacte a soporte.");
        }
        
        scanner.close();
    }
}
