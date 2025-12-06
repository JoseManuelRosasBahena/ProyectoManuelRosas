import java.util.Scanner; 

public class ControlRectangulo {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== GEOMETRÍA: RECTÁNGULO ===");
        
        // CORRECCIÓN: Uso de nextLine() y parseo para evitar errores de buffer
        System.out.print("Ingrese la base del rectángulo: ");
        double base = Double.parseDouble(sc.nextLine());
        System.out.print("Ingrese la altura del rectángulo: ");
        double altura = Double.parseDouble(sc.nextLine());
        System.out.print("Ingrese una etiqueta de identificación: ");
        String etiqueta = sc.nextLine();

        Rectangulo rect = new Rectangulo(base, altura, etiqueta);
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Área: " + String.format("%.2f", rect.calcularArea()));
        System.out.println("Perímetro: " + String.format("%.2f", rect.calcularPerimetro()));
        
        sc.close(); // CORRECCIÓN: Cierre del Scanner
    }
    
    public static void main(String[] args) {
        new ControlRectangulo().ejecutar();
    }
}
