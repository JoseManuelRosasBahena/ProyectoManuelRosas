import java.util.InputMismatchException;
import java.util.Scanner;

public class promedio {

    // Función que calcula el promedio del arreglo
    public static double calcularPromedio(double[] arreglo, int tamano) {
        double suma = 0.0;
        
        // Usar un ciclo for para sumar todos los elementos
        for (double elemento : arreglo) {
            suma += elemento;
        }
        
        // retornar el promedio
        if (tamano > 0) {
            return suma / tamano;
        } else {
            return 0.0;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("\n### 10. Calculadora de Promedio de Arreglo con Función ###");
        
        final int TAMANO = 5;
        // 1. Declarar un arreglo de 5 calificaciones (flotantes/double)
        double[] arregloCalificaciones = new double[TAMANO]; 

        // 2. Llenar el arreglo pidiendo las calificaciones al usuario
        System.out.printf("Ingrese %d calificaciones flotantes:\n", TAMANO);
        for (int i = 0; i < TAMANO; i++) {
            while (true) {
                try {
                    System.out.printf("Calificación #%d: ", i + 1);
                    arregloCalificaciones[i] = scanner.nextDouble();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("Error: Entrada no válida. Ingrese un número flotante.");
                    scanner.nextLine(); // Limpiar el buffer
                }
            }
        }

        // 3. Llamar a la función calcularPromedio y mostrar el resultado
        double promedioFinal = calcularPromedio(arregloCalificaciones, TAMANO);
        System.out.printf("\nEl promedio de las %d calificaciones es: %.2f\n", TAMANO, promedioFinal);
        
        scanner.close();
    }
}