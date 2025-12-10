import java.util.InputMismatchException;
import java.util.Scanner;

public class ciclo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n Suma de Rango con Ciclo Determinado ");
        
        int A = 0;
        int B = 0;
        
        
        while (true) {
            try {
                System.out.print("Ingrese el inicio de rango (A, entero positivo): ");
                A = scanner.nextInt();
                System.out.print("Ingrese el fin de rango (B, entero positivo, A <= B): ");
                B = scanner.nextInt();
                
                if (A > 0 && B > 0 && A <= B) {
                    break; 
                } else {
                    System.out.println("Error: A y B deben ser positivos y A debe ser menor o igual a B. Intente de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Ingrese números enteros.");
                scanner.nextLine(); 
            }
        }
        
        long sumaTotal = 0;

    
        for (int i = A; i <= B; i++) {
            sumaTotal += i;
        }

        System.out.printf("\nLa suma de todos los números enteros desde %d hasta %d es: %d\n", A, B, sumaTotal);
        
        scanner.close();
    }
}
