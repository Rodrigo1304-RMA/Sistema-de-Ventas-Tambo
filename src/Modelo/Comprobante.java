// Comprobante.java
package Modelo;

import java.util.List;

public class Comprobante {
    private final int idVenta;
    private final String vendedor;
    private final String fecha;
    private final double total;
    private final Config empresa;
    private final Cliente cliente; // null = "Publico en General"
    private final List<LineaComprobante> lineas;

    public Comprobante(int idVenta, String vendedor, String fecha, double total,
                       Config empresa, Cliente cliente, List<LineaComprobante> lineas) {
        this.idVenta = idVenta;
        this.vendedor = vendedor;
        this.fecha = fecha;
        this.total = total;
        this.empresa = empresa;
        this.cliente = cliente;
        this.lineas = lineas;
    }
    public int getIdVenta() { return idVenta; }
    public String getVendedor() { return vendedor; }
    public String getFecha() { return fecha; }
    public double getTotal() { return total; }
    public Config getEmpresa() { return empresa; }
    public Cliente getCliente() { return cliente; }
    public List<LineaComprobante> getLineas() { return lineas; }
}