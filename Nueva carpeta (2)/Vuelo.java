public class Vuelo {
    // Atributos privados
    private String codigoVuelo;
    private int capacidadMaxima;
    private int asientosReservados;

    // Constructor
    public Vuelo(String codigoVuelo, int capacidadMaxima, int asientosReservadosIniciales) {
        this.codigoVuelo = codigoVuelo;
        this.capacidadMaxima = capacidadMaxima;
        // Se valida que las reservas iniciales no excedan la capacidad máxima.
        if (asientosReservadosIniciales > capacidadMaxima) {
            this.asientosReservados = capacidadMaxima;
        } else {
            this.asientosReservados = asientosReservadosIniciales;
        }
    }
    
    // Getters y Setters (para todos los atributos)
    public String getCodigoVuelo() { return codigoVuelo; }
    public void setCodigoVuelo(String codigoVuelo) { this.codigoVuelo = codigoVuelo; }
    
    public int getCapacidadMaxima() { return capacidadMaxima; }
    public void setCapacidadMaxima(int capacidadMaxima) { this.capacidadMaxima = capacidadMaxima; }
    
    public int getAsientosReservados() { return asientosReservados; }
    public void setAsientosReservados(int asientosReservados) { this.asientosReservados = asientosReservados; }

    // Comportamiento 1: Intenta realizar una Reserva (incrementa si hay espacio)
    public boolean reservarAsiento() { 
        if (this.asientosReservados < this.capacidadMaxima) {
            this.asientosReservados++;
            return true; // Reserva exitosa
        }
        return false; // Vuelo lleno
    }
    
    // Comportamiento 2: Calcula y retorna el Porcentaje de Ocupación
    public double calcularPorcentajeOcupacion() { 
        // Se utiliza 100.0 para forzar la división a ser de punto flotante
        if (this.capacidadMaxima == 0) return 0.0;
        return (double) this.asientosReservados / this.capacidadMaxima * 100.0;
    }
}
