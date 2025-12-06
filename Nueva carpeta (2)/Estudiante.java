public class Estudiante {
    // Atributos privados
    private String descripcion;
    private String prioridad; // Valores esperados: "Baja", "Media", "Alta"
    private boolean completada; // Estado de la tarea

    // Constructor
    public Estudiante(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = false; // Por defecto, una tarea nueva está pendiente.
    }
    
    // Getters y Setters (para todos los atributos)
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    
    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }
    
    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    // Comportamiento 1: Cambia el estado de la tarea a Completada
    public void marcarComoCompletada() { 
        this.completada = true;
    }
    
    // Comportamiento 2: Determina si la tarea es Urgente (Prioridad 'Alta' y No Completada)
    public boolean esUrgente() { 
        return this.prioridad.equalsIgnoreCase("Alta") && !this.completada;
    }
}