package Fachada;

import Controlador.ProductosDao;
import Controlador.VentaDao;
import Modelo.Detalle;
import Modelo.Productos;
import Modelo.Venta;
import javax.swing.JTable;

public class VentaFacade {

    private final VentaDao ventaDao;
    private final ProductosDao productosDao;

    public VentaFacade() {
        this.ventaDao = new VentaDao();
        this.productosDao = new ProductosDao();
    }

    public void procesarVenta(int idCliente, String vendedor, double totalPagar, String fecha, JTable tablaVenta) {
        Venta venta = new Venta();
        venta.setCliente(idCliente);
        venta.setVendedor(vendedor);
        venta.setTotal(totalPagar);
        venta.setFecha(fecha);
        ventaDao.RegistrarVenta(venta);

        int idVenta = ventaDao.IdVenta();
        Detalle detalle = new Detalle();

        for (int i = 0; i < tablaVenta.getRowCount(); i++) {
            int idProducto = Integer.parseInt(tablaVenta.getValueAt(i, 0).toString());
            int cantidad = Integer.parseInt(tablaVenta.getValueAt(i, 2).toString());
            double precio = Double.parseDouble(tablaVenta.getValueAt(i, 3).toString());

            detalle.setId_pro(idProducto);
            detalle.setCantidad(cantidad);
            detalle.setPrecio(precio);
            detalle.setId(idVenta);
            ventaDao.RegistrarDetalle(detalle);

            Productos producto = productosDao.BuscarId(idProducto);
            int stockActual = producto.getStock() - cantidad;
            ventaDao.ActualizarStock(stockActual, idProducto);
        }

        ventaDao.pdfV(idVenta, idCliente, totalPagar, vendedor);
    }
}