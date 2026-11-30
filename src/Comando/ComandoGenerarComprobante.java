package Comando;

import Interfaces.IComando;
import Interfaces.IEmisorComprobante;
import java.util.Objects;

/** Encapsula el receptor y el identificador de una venta existente. */
public class ComandoGenerarComprobante implements IComando {

    private final IEmisorComprobante emisor;
    private final int idVenta;

    public ComandoGenerarComprobante(IEmisorComprobante emisor, int idVenta) {
        this.emisor = Objects.requireNonNull(emisor, "El emisor es obligatorio");
        if (idVenta <= 0) {
            throw new IllegalArgumentException("El identificador de venta debe ser positivo");
        }
        this.idVenta = idVenta;
    }

    @Override
    public boolean ejecutar() {
        return emisor.imprimirComprobante(idVenta);
    }
}
