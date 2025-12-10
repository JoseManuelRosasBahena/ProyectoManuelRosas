import java.util.InputMismatchException;
import java.util.Scanner;

public class busqueda {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n### 8. Búsqueda de Número con Condición de Salida ###");
        
        
        int[] arregloDatos = {12, 5, 8, 30, 15, 22, 9};
        final int TAMANO_ARREGLO = arregloDatos.length;
        
        int numeroBuscado;
        try {
        
            System.out.print("Ingrese un número entero para buscarlo: ");
            numeroBuscado = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error: Entrada no válida. Debe ingresar un entero.");
            scanner.close();
            return;
        }
        
        int indice = 0;
        boolean encontrado = false;

        
        while (indice < TAMANO_ARREGLO) {
            if (arregloDatos[indice] == numeroBuscado) {
                
                System.out.println("\n¡Número encontrado!");
                System.out.printf("El número %d se encontró en la posición (índice): %d\n", numeroBuscado, indice);
                encontrado = true;
                break; 
            }
            
            indice++;
        }

        
        if (!encontrado) {
            System.out.printf("\nEl número %d no se halló en el arreglo.\n", numeroBuscado);
        }
        
        scanner.close();
    }
}