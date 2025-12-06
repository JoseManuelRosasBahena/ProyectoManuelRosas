public class RegistroTemperatura {
    // Atributos privados
    private double valor;
    private String unidad; // "C" para Celsius, "F" para Fahrenheit
    private String fechaRegistro;

    // Constructor
    public RegistroTemperatura(double valor, String unidad, String fechaRegistro) {
        this.valor = valor;
        this.unidad = unidad.toUpperCase(); // Aseguramos que la unidad se guarde en mayúsculas
        this.fechaRegistro = fechaRegistro;
    }
    
    // Getters y Setters (para todos los atributos)
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    
    public String getUnidad() { return unidad; }
    public void setUnidad(String unidad) { this.unidad = unidad.toUpperCase(); }
    
    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    // Comportamiento 1: Conversión entre Celsius y Fahrenheit
    public void convertirUnidad() { 
        if (this.unidad.equals("C")) {
            // C a F: F = (C * 9/5) + 32
            this.valor = (this.valor * 9 / 5) + 32;
            this.unidad = "F";
            System.out.println("Conversión realizada: Ahora en Fahrenheit.");
        } else if (this.unidad.equals("F")) {
            // F a C: C = (F - 32) * 5/9
            this.valor = (this.valor - 32) * 5 / 9;
            this.unidad = "C";
            System.out.println("Conversión realizada: Ahora en Celsius.");
        } else {
            System.out.println("Error: Unidad de medida no reconocida.");
        }
    }
    
    // Comportamiento 2: Evaluar si la temperatura es Extrema (> 40°C)
    public boolean esExtrema() { 
        double valorEnCelsius = this.valor;

        // Si la unidad actual es Fahrenheit, primero se convierte a Celsius para la validación
        if (this.unidad.equals("F")) {
            valorEnCelsius = (this.valor - 32) * 5 / 9;
        }

        // Se evalúa el límite de 40°C
        return valorEnCelsius > 40.0;
    }
}