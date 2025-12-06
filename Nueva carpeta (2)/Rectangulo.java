public class Rectangulo {
    // Atributos privados...
    private double base;
    private double altura;
    private String etiqueta;
    
    // ... Constructor, Getters/Setters, y Comportamientos 1 y 2
    // ...
    public Rectangulo(double base, double altura, String etiqueta) {
        this.base = base;
        this.altura = altura;
        this.etiqueta = etiqueta;
    }
    public double calcularArea() { return base * altura; }
    public double calcularPerimetro() { return (2 * base) + (2 * altura); }
}