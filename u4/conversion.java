 import java.util.InputMismatchException;
import java.util.Scanner;

public class conversion { 
    public static void main(String[] args) {
 
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n### 4. Conversor de Unidades con Opción ###");
        
        double valorNumerico = 0.0;
        try {
            System.out.print("Ingrese el valor numérico a convertir (use punto decimal si es necesario): ");
            valorNumerico = scanner.nextDouble();
        } catch (InputMismatchException e) {
            System.out.println("Error: Valor numérico no válido. Asegúrese de ingresar solo números.");
            scanner.close();
            return;
        }
        
        System.out.println("\nMenú de Opciones de Conversión:");
        System.out.println("1. Kilómetros a Millas "); 
        System.out.println("2. Centígrados a Fahrenheit "); 
        System.out.println("3. Metros a Pies "); 
        
        int opcionConversion = 0;
        try {
            System.out.print("Ingrese el número de la opción elegida: ");
            opcionConversion = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Error: Opción no válida. Debe ingresar 1, 2 o 3.");
            scanner.close();
            return;
        }
        
        double resultado = 0.0;
        String unidadOrigen = "";
        String unidadDestino = "";

        // Usar estructura switch
        switch (opcionConversion) {
            case 1:
                // Conversión de Kilómetros a Millas
                resultado = valorNumerico * 0.621371;
                unidadOrigen = "km";
                unidadDestino = "mi";
                break;
            case 2:
                // Conversión de Centígrados a Fahrenheit
                // Se usa 9.0/5.0 para asegurar la división de punto flotante
                resultado = (valorNumerico * 9.0/5.0) + 32;
                unidadOrigen = "°C";
                unidadDestino = "°F";
                break;
            case 3:
                // Conversión de Metros a Pies
                resultado = valorNumerico * 3.28084;
                unidadOrigen = "m";
                unidadDestino = "ft";
                break;
            default:
                // Caso por defecto para opciones inválidas
                System.out.println("Opción de conversión no válida.");
                scanner.close();
                return;
        }

        System.out.printf("\nResultado de la Conversión: %.4f %s equivale a %.4f %s\n", valorNumerico, unidadOrigen, resultado, unidadDestino);
        
        scanner.close();
    }
}