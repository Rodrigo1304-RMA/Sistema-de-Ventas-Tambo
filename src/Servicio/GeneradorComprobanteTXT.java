// GeneradorComprobanteTXT.java
package Servicio;

import Interfaces.IGeneradorComprobante;
import Modelo.Comprobante;
import Modelo.LineaComprobante;
import java.io.File;
import java.io.PrintWriter;
import javax.swing.filechooser.FileSystemView;

/** Formato nuevo agregado SIN modificar VentaFacade ni el generador PDF (OCP). */
public class GeneradorComprobanteTXT implements IGeneradorComprobante {

    @Override
    public boolean generar(Comprobante c) {
        String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
        File salida = new File(url, "venta.txt");
        try (PrintWriter pw = new PrintWriter(salida, "UTF-8")) {
            pw.println(c.getEmpresa().getNombre() + " - RUC " + c.getEmpresa().getRuc());
            pw.println("Venta N° " + c.getIdVenta() + "  Fecha: " + c.getFecha());
            pw.println("Vendedor: " + c.getVendedor());
            pw.println("Cliente: " + (c.getCliente() != null ? c.getCliente().getNombre() : "Publico en General"));
            pw.println("----------------------------------------");
            for (LineaComprobante l : c.getLineas()) {
                pw.println(l.getCantidad() + " x " + l.getDescripcion() + "  S/ " + l.getSubtotal());
            }
            pw.println("----------------------------------------");
            pw.println("TOTAL S/: " + c.getTotal());
            return true;
        } catch (Exception e) {
            System.out.println(e.toString());
            return false;
        }
    }
}