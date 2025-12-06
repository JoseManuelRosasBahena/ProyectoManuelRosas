import java.util.Scanner; 

public class ControlProducto {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== CONTROL DE INVENTARIO ===");
        
        // CORRECCIÓN: Uso de nextLine() y parseo para evitar errores de buffer
        System.out.print("Ingrese la referencia del producto: ");
        String ref = sc.nextLine();
        System.out.print("Ingrese la cantidad inicial en stock: ");
        int cant = Integer.parseInt(sc.nextLine()); 
        System.out.print("Ingrese el precio unitario: ");
        double precio = Double.parseDouble(sc.nextLine()); 
        
        ProductoAlmacen producto = new ProductoAlmacen(ref, cant, precio);

        System.out.println("\n=== COMPORTAMIENTO 1: Incrementar Stock ===");
        System.out.print("Ingrese la cantidad de mercancía que va a entrar: ");
        int entrada = Integer.parseInt(sc.nextLine());
        producto.incrementarStock(entrada);
        System.out.println("Stock actualizado: " + producto.getCantidadActual()); 

        System.out.println("\n=== COMPORTAMIENTO 2: Valor Total del Stock ===");
        double valorTotal = producto.calcularValorTotal();
        System.out.println("Valor total del stock: $" + String.format("%.2f", valorTotal));
        
        sc.close(); // CORRECCIÓN: Cierre del Scanner
    }
    
    public static void main(String[] args) {
        new ControlProducto().ejecutar();
    }
}
