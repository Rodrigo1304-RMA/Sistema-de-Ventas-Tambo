package Interfaces;

/** Contrato del receptor encargado de generar o reimprimir un comprobante. */
public interface IEmisorComprobante {
    boolean imprimirComprobante(int idVenta);
}
