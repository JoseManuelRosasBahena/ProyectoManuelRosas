public class Empleado {
    // Atributos privados
    private String nombre;
    private double salarioBase;
    private int diasAsistidos;

    // Constructor
    public Empleado(String nombre, double salarioBase, int diasAsistidos) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.diasAsistidos = diasAsistidos;
    }
    
    // Getters y Setters (para todos los atributos)
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
    public int getDiasAsistidos() { return diasAsistidos; }
    public void setDiasAsistidos(int diasAsistidos) { this.diasAsistidos = diasAsistidos; }

    // Comportamiento 1: Cálculo de Salario (Proporcional a días asistidos)
    public double calcularSalarioTotal(int diasTotales) { 
        if (diasTotales <= 0) return 0.0;
        double pagoPorDia = salarioBase / diasTotales;
        return pagoPorDia * diasAsistidos; 
    }
    
    // Comportamiento 2: Verificación de Asistencia Completa
    public boolean asistenciaCompleta(int diasTotales) { 
        return diasAsistidos == diasTotales; 
    }
}