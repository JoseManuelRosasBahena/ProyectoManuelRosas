import java.util.InputMismatchException;
import java.util.Scanner;

public class secuencia {


    public static void generarSecuencia(int N) {
        System.out.printf("\nSecuencia desde 1 hasta %d:\n", N);
        
        
        for (int i = 1; i <= N; i++) {
            if (i % 2 == 0) {
                System.out.println("Par"); 
            } else {
                System.out.println("Impar"); 
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n### 9. Generador de Secuencia con Función ###");
        
        int N_usuario;
        
        
        while (true) {
            try {
                System.out.print("Ingrese un número entero positivo (N): ");
                N_usuario = scanner.nextInt();
                if (N_usuario > 0) { 
                    break;
                } else {
                    System.out.println("N debe ser un entero positivo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Ingrese un número entero.");
                scanner.nextLine(); 
            }
        }
        
        generarSecuencia(N_usuario);
        
        scanner.close();
    }
}
