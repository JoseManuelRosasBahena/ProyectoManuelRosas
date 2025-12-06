public class Automovil {
    // Atributos privados
    private String marca;
    private int anoFabricacion;
    private double velocidadMaxima;

    // Constructor
    public Automovil(String marca, int anoFabricacion, double velocidadMaxima) {
        this.marca = marca;
        this.anoFabricacion = anoFabricacion;
        this.velocidadMaxima = velocidadMaxima;
    }
    
    // Getters y Setters (para todos los atributos)
    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }
    public int getAnoFabricacion() { return anoFabricacion; }
    public void setAnoFabricacion(int anoFabricacion) { this.anoFabricacion = anoFabricacion; }
    public double getVelocidadMaxima() { return velocidadMaxima; }
    public void setVelocidadMaxima(double velocidadMaxima) { this.velocidadMaxima = velocidadMaxima; }

    // Comportamiento 1: Simular Encendido (si antigüedad <= 2 años)
    public boolean encender(int anoActual) { 
        int antiguedad = anoActual - anoFabricacion;
        return antiguedad <= 2; 
    }
    
    // Comportamiento 2: calcular antigüedad
    public int calcularAntiguedad(int anoActual) { 
        return anoActual - anoFabricacion; 
    }
}
