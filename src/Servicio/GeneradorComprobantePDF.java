// GeneradorComprobantePDF.java
package Servicio;

import Interfaces.IGeneradorComprobante;
import Modelo.Cliente;
import Modelo.Comprobante;
import Modelo.Config;
import Modelo.LineaComprobante;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.net.URL;
import javax.swing.filechooser.FileSystemView;

/** Responsabilidad única: dibujar el comprobante en un PDF. No conoce SQL. */
public class GeneradorComprobantePDF implements IGeneradorComprobante {

    @Override
    public boolean generar(Comprobante c) {
        try {
            String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            File salida = new File(url, "venta.pdf");
            FileOutputStream archivo = new FileOutputStream(salida);
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();

            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLUE);
            Config emp = c.getEmpresa();

            // Encabezado
            Paragraph fecha = new Paragraph();
            fecha.add(Chunk.NEWLINE);
            fecha.add("Vendedor: " + c.getVendedor() + "\nID Venta: " + c.getIdVenta()
                    + "\nFecha: " + c.getFecha() + "\n\n");

            PdfPTable encabezado = new PdfPTable(4);
            encabezado.setWidthPercentage(100);
            encabezado.getDefaultCell().setBorder(0);
            encabezado.setWidths(new float[]{20f, 30f, 70f, 40f});
            encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);
            URL logo = getClass().getResource("/Img/logo2.png");
            if (logo != null) {
                encabezado.addCell(Image.getInstance(logo));
            } else {
                encabezado.addCell("");
            }
            encabezado.addCell("");
            encabezado.addCell("Ruc:    " + emp.getRuc() + "\nNombre: " + emp.getNombre()
                    + "\nTeléfono: " + emp.getTelefono() + "\nDirección: " + emp.getDireccion() + "\n\n");
            encabezado.addCell(fecha);
            doc.add(encabezado);

            // Cliente
            Paragraph cli = new Paragraph();
            cli.add(Chunk.NEWLINE);
            cli.add("DATOS DEL CLIENTE\n\n");
            doc.add(cli);

            PdfPTable tCliente = new PdfPTable(3);
            tCliente.setWidthPercentage(100);
            tCliente.getDefaultCell().setBorder(0);
            tCliente.setWidths(new float[]{50f, 25f, 25f});
            tCliente.setHorizontalAlignment(Element.ALIGN_LEFT);
            tCliente.addCell(celda("Nombre", negrita, false));
            tCliente.addCell(celda("Télefono", negrita, false));
            tCliente.addCell(celda("Dirección", negrita, false));
            Cliente cl = c.getCliente();
            if (cl != null) {
                tCliente.addCell(cl.getNombre());
                tCliente.addCell(cl.getTelefono());
                tCliente.addCell(cl.getDireccion() + "\n\n");
            } else {
                tCliente.addCell("Publico en General");
                tCliente.addCell("S/N");
                tCliente.addCell("S/N\n\n");
            }
            doc.add(tCliente);

            // Detalle
            PdfPTable tabla = new PdfPTable(4);
            tabla.setWidthPercentage(100);
            tabla.getDefaultCell().setBorder(0);
            tabla.setWidths(new float[]{10f, 50f, 15f, 15f});
            tabla.setHorizontalAlignment(Element.ALIGN_LEFT);
            tabla.addCell(celda("Cant.", negrita, true));
            tabla.addCell(celda("Descripción.", negrita, true));
            tabla.addCell(celda("P. unt.", negrita, true));
            tabla.addCell(celda("P. Total", negrita, true));
            for (LineaComprobante l : c.getLineas()) {
                tabla.addCell(String.valueOf(l.getCantidad()));
                tabla.addCell(l.getDescripcion());
                tabla.addCell(String.valueOf(l.getPrecio()));
                tabla.addCell(String.valueOf(l.getSubtotal()));
            }
            doc.add(tabla);

            // Total y mensaje
            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("Total S/: " + c.getTotal());
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);

            Paragraph gr = new Paragraph();
            gr.add(Chunk.NEWLINE);
            gr.add(emp.getMensaje() == null ? "" : emp.getMensaje());
            gr.setAlignment(Element.ALIGN_CENTER);
            doc.add(gr);

            doc.close();
            archivo.close();
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(salida);
            }
            return true;
        } catch (Exception e) {
            System.out.println(e.toString());
            return false;
        }
    }

    private PdfPCell celda(String texto, Font fuente, boolean fondoGris) {
        PdfPCell cell = new PdfPCell(new Phrase(texto, fuente));
        cell.setBorder(Rectangle.NO_BORDER);
        if (fondoGris) {
            cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        }
        return cell;
    }
}