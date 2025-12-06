public class ProductoAlmacen {
    
    private String referencia;
    private int cantidadActual;
    private double precioUnitario;
    
   
    public ProductoAlmacen(String referencia, int cantidadActual, double precioUnitario) {
        this.referencia = referencia;
        this.cantidadActual = cantidadActual;
        this.precioUnitario = precioUnitario;
    }
    public int getCantidadActual() { return cantidadActual; }
    public void incrementarStock(int cantidadEntrada) { if (cantidadEntrada > 0) { cantidadActual += cantidadEntrada; } }
    public double calcularValorTotal() { return cantidadActual * precioUnitario; }
}
