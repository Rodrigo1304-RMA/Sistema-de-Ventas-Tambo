package Interfaces;

import Modelo.Comprobante;
import Modelo.Detalle;
import Modelo.Venta;

public interface IVentaRepositorio {
    int RegistrarVenta(Venta v);
    int IdVenta();
    int RegistrarDetalle(Detalle d);
    boolean ActualizarStock(int cant, int id);
    Comprobante ObtenerComprobante(int idVenta);
}