// LineaComprobante.java
package Modelo;

public class LineaComprobante {
    private final int cantidad;
    private final String descripcion;
    private final double precio;

    public LineaComprobante(int cantidad, String descripcion, double precio) {
        this.cantidad = cantidad;
        this.descripcion = descripcion;
        this.precio = precio;
    }
    public int getCantidad() { return cantidad; }
    public String getDescripcion() { return descripcion; }
    public double getPrecio() { return precio; }
    public double getSubtotal() { return cantidad * precio; }
}