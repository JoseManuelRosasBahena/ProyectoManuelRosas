import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("### 1. Calculadora de Área con Condicional ###");
        System.out.println("Elija la figura para calcular su área:");
        System.out.println("1. Círculo");
        System.out.println("2. Rectángulo");
        
        System.out.print("Ingrese su opción (1 o 2): ");
        if (!scanner.hasNextInt()) {
            System.out.println("Error: Entrada no válida. Debe ingresar 1 o 2.");
            scanner.close();
            return;
        }
        int opcion = scanner.nextInt();

        double area = 0.0;
        String figura = "";

        if (opcion == 1) { // Si elige círculo
            System.out.print("Ingrese el radio del círculo: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Error: Entrada de radio no válida.");
                scanner.close();
                return;
            }
            double radio = scanner.nextDouble(); // pedir el radio
            area = Math.PI * radio * radio; // calcular el área (A=πr²)
            figura = "Círculo";

        } else if (opcion == 2) { // Si elige rectángulo
            System.out.print("Ingrese la base del rectángulo: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Error: Entrada de base no válida.");
                scanner.close();
                return;
            }
            double base = scanner.nextDouble(); // pedir la base
            
            System.out.print("Ingrese la altura del rectángulo: ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Error: Entrada de altura no válida.");
                scanner.close();
                return;
            }
            double altura = scanner.nextDouble(); // pedir la altura
            area = base * altura; // calcular el área (A=b × h)
            figura = "Rectángulo";

        } else {
            System.out.println("Opción no válida.");
            scanner.close();
            return;
        }

        // Mostrar el resultado
        System.out.printf("\nEl área del %s es: %.2f unidades cuadradas.\n", figura, area);
        
        // Indicar si el área calculada es mayor o menor que 100 unidades cuadradas
        if (area > 100) {
            System.out.println("El área calculada es mayor que 100 unidades cuadradas.");
        } else {
            System.out.println("El área calculada es menor o igual que 100 unidades cuadradas.");
        }
        
        scanner.close();
    }
}