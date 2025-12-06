public class ProcesadorCadena {
    // Atributos privados
    private String cadenaActual;
    private String identificadorModulo;
    private int longitudMaxima;

    // Constructor
    public ProcesadorCadena(String cadenaActual, String identificadorModulo, int longitudMaxima) {
        this.identificadorModulo = identificadorModulo;
        this.longitudMaxima = longitudMaxima;
        
        // Inicialización segura para no exceder la longitud máxima
        if (cadenaActual.length() > longitudMaxima) {
            this.cadenaActual = cadenaActual.substring(0, longitudMaxima);
        } else {
            this.cadenaActual = cadenaActual;
        }
    }
    
    // Getters y Setters (para todos los atributos)
    public String getCadenaActual() { return cadenaActual; }
    public void setCadenaActual(String cadenaActual) { 
        if (cadenaActual.length() <= this.longitudMaxima) {
            this.cadenaActual = cadenaActual;
        } else {
            System.out.println("Advertencia: La nueva cadena excede la longitud máxima y fue truncada.");
            this.cadenaActual = cadenaActual.substring(0, this.longitudMaxima);
        }
    }
    
    public String getIdentificadorModulo() { return identificadorModulo; }
    public void setIdentificadorModulo(String identificadorModulo) { this.identificadorModulo = identificadorModulo; }
    
    public int getLongitudMaxima() { return longitudMaxima; }
    public void setLongitudMaxima(int longitudMaxima) { this.longitudMaxima = longitudMaxima; }

    // Comportamiento 1: Añade un Prefijo y devuelve la nueva cadena (no modifica la interna)
    public String agregarPrefijo(String prefijo) { 
        return prefijo + this.cadenaActual;
    }
    
    // Comportamiento 2: Cuenta y devuelve la cantidad de Espacios en Blanco
    public int contarEspacios() { 
        int contador = 0;
        // Se recorre cada caracter de la cadena actual
        for (int i = 0; i < this.cadenaActual.length(); i++) {
            if (this.cadenaActual.charAt(i) == ' ') {
                contador++;
            }
        }
        return contador;
    }
}
