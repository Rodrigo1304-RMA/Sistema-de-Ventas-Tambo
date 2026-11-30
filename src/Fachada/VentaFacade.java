package Fachada;

import Controlador.ProductosDao;
import Controlador.VentaDao;
import Interfaces.IEmisorComprobante;
import Interfaces.IGeneradorComprobante;
import Interfaces.IProductoConsulta;
import Interfaces.IVentaRepositorio;
import Modelo.Detalle;
import Modelo.Productos;
import Modelo.Venta;
import Servicio.GeneradorComprobantePDF;
import javax.swing.JTable;

public class VentaFacade implements IEmisorComprobante {

    private final IVentaRepositorio ventaRepo;
    private final IProductoConsulta productos;
    private final IGeneradorComprobante generador;

    // DIP: la fachada recibe abstracciones, no clases concretas
    public VentaFacade(IVentaRepositorio ventaRepo, IProductoConsulta productos, IGeneradorComprobante generador) {
        this.ventaRepo = ventaRepo;
        this.productos = productos;
        this.generador = generador;
    }

    // Configuración por defecto: así Sistema.java sigue usando new VentaFacade()
    public VentaFacade() {
        this(new VentaDao(), new ProductosDao(), new GeneradorComprobantePDF());
    }

    public void procesarVenta(int idCliente, String vendedor, double totalPagar, String fecha, JTable tablaVenta) {
        Venta venta = new Venta();
        venta.setCliente(idCliente);
        venta.setVendedor(vendedor);
        venta.setTotal(totalPagar);
        venta.setFecha(fecha);
        ventaRepo.RegistrarVenta(venta);

        int idVenta = ventaRepo.IdVenta();
        Detalle detalle = new Detalle();

        for (int i = 0; i < tablaVenta.getRowCount(); i++) {
            int idProducto = Integer.parseInt(tablaVenta.getValueAt(i, 0).toString());
            int cantidad = Integer.parseInt(tablaVenta.getValueAt(i, 2).toString());
            double precio = Double.parseDouble(tablaVenta.getValueAt(i, 3).toString());

            detalle.setId_pro(idProducto);
            detalle.setCantidad(cantidad);
            detalle.setPrecio(precio);
            detalle.setId(idVenta);
            ventaRepo.RegistrarDetalle(detalle);

            Productos producto = productos.BuscarId(idProducto);
            int stockActual = producto.getStock() - cantidad;
            ventaRepo.ActualizarStock(stockActual, idProducto);
        }

        imprimirComprobante(idVenta);
    }

    @Override
    public boolean imprimirComprobante(int idVenta) {
        return generador.generar(ventaRepo.ObtenerComprobante(idVenta));
    }
}
