import java.util.Scanner; 

public class ControlEmpleado {
    Scanner sc = new Scanner(System.in);

    public void ejecutar() {
        System.out.println("=== CONTROL DE EMPLEADOS ===");
        
        System.out.print("Nombre del empleado: ");
        String nombre = sc.nextLine();
        System.out.print("Ingrese el salario base mensual: ");
        double salario = Double.parseDouble(sc.nextLine());
        System.out.print("Ingrese los días asistidos: ");
        int asistidos = Integer.parseInt(sc.nextLine());
        System.out.print("Ingrese el total de días laborables del mes: ");
        int diasTotales = Integer.parseInt(sc.nextLine());
        
        Empleado emp = new Empleado(nombre, salario, asistidos);

        System.out.println("\n--- Pruebas de Comportamiento ---");
        // Prueba C1
        double salarioTotal = emp.calcularSalarioTotal(diasTotales);
        System.out.println("Salario total: $" + String.format("%.2f", salarioTotal));
        
        // Prueba C2
        if (emp.asistenciaCompleta(diasTotales)) { 
            System.out.println("✅ Asistencia completa. Recibe bono máximo."); 
        } else { 
            System.out.println("❌ Asistencia incompleta.");
        }
        
        sc.close();
    }
    
    public static void main(String[] args) {
        new ControlEmpleado().ejecutar();
    }
}