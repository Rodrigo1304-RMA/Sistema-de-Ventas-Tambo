
package Controlador;

import Conexion.Conexion;
import Modelo.Detalle;
import Modelo.Venta;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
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
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.filechooser.FileSystemView;

public class VentaDao {
    Connection con;
    Conexion cn = new Conexion();
    PreparedStatement ps;
    ResultSet rs;
    int r;
    
    public int IdVenta(){
        int id = 0;
        String sql = "SELECT MAX(id) FROM ventas";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            if (rs.next()) {
                id = rs.getInt(1);
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return id;
    }
    
    public int RegistrarVenta(Venta v){ //recibe una instancia de venta (modelo)
        String sql = "INSERT INTO ventas (cliente, vendedor, total, fecha) VALUES (?,?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, v.getCliente()); //establece a la base de datos la venta realizada 
            ps.setString(2, v.getVendedor());
            ps.setDouble(3, v.getTotal());
            ps.setString(4, v.getFecha());
            ps.execute();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return r;
    }
    
    public int RegistrarDetalle(Detalle Dv){
       String sql = "INSERT INTO detalle (id_pro, cantidad, precio, id_venta) VALUES (?,?,?,?)";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, Dv.getId_pro());
            ps.setInt(2, Dv.getCantidad());
            ps.setDouble(3, Dv.getPrecio());
            ps.setInt(4, Dv.getId());
            ps.execute();
        } catch (SQLException e) {
            System.out.println(e.toString());
        }finally{
            try {
                con.close();
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
        }
        return r;
    }
    
    public boolean ActualizarStock(int cant, int id){
        String sql = "UPDATE productos SET stock = ? WHERE id = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1,cant);
            ps.setInt(2, id);
            ps.execute();
            return true;
        } catch (SQLException e) {
            System.out.println(e.toString());
            return false;
        }
    }
    
    public List Listarventas(){
       List<Venta> ListaVenta = new ArrayList();
       String sql = "SELECT c.id AS id_cli, c.nombre, v.* FROM clientes c INNER JOIN ventas v ON c.id = v.cliente";
       try {
           con = cn.getConnection();
           ps = con.prepareStatement(sql);
           rs = ps.executeQuery();
           while (rs.next()) {               
               Venta vent = new Venta();
               vent.setId(rs.getInt("id"));
               vent.setNombre_cli(rs.getString("nombre"));
               vent.setVendedor(rs.getString("vendedor"));
               vent.setTotal(rs.getDouble("total"));
               ListaVenta.add(vent);
           }
       } catch (SQLException e) {
           System.out.println(e.toString());
       }
       return ListaVenta;
   }
    public Venta BuscarVenta(int id){
        Venta cl = new Venta();
        String sql = "SELECT * FROM ventas WHERE id = ?";
        try {
            con = cn.getConnection();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();
            if (rs.next()) {
                cl.setId(rs.getInt("id"));
                cl.setCliente(rs.getInt("cliente"));
                cl.setTotal(rs.getDouble("total"));
                cl.setVendedor(rs.getString("vendedor"));
                cl.setFecha(rs.getString("fecha"));
            }
        } catch (SQLException e) {
            System.out.println(e.toString());
        }
        return cl;
    }
    public void pdfV(int idventa, int Cliente, double total, String usuario) {
        try {
            Date date = new Date(); //instancia de la clase Date 
            FileOutputStream archivo; // variable de tipo "flujo de salida de archivos"
            String url = FileSystemView.getFileSystemView().getDefaultDirectory().getPath();
            File salida = new File(url + "venta.pdf");
            archivo = new FileOutputStream(salida);
            Document doc = new Document(); //instancia de un Documento nuevo 
            PdfWriter.getInstance(doc, archivo); //clase que escribe contenido en un documento PDF (documento,titulo)
            doc.open(); //abre el documento para que se pueda añadir elementos
            Image img = Image.getInstance(getClass().getResource("/Img/logo2.png"));
            //Fecha
            Paragraph fecha = new Paragraph(); //las intancias parafraghp sirven para añadir un parrafo
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLUE);
            fecha.add(Chunk.NEWLINE); // creo que da un salto de linea
            fecha.add("Vendedor: " + usuario + "\nID Venta: " + idventa + "\nFecha: "
                    + new SimpleDateFormat("dd/MM/yyyy").format(date) + "\n\n");
            //Tabla de encabezado con informacion de la empresa
            PdfPTable Encabezado = new PdfPTable(4); //SE CREA UNA TABLA ENCABEZADO CON 4 COLUMNAS
            Encabezado.setWidthPercentage(100); //ajusta las dimensiones y bordes
            Encabezado.getDefaultCell().setBorder(0);
            float[] columnWidthsEncabezado = new float[]{20f, 30f, 70f, 40f};//ESTABLECE LOS ANCHOS RELATIVOS DE LAS COLUMNAS
            Encabezado.setWidths(columnWidthsEncabezado);
            Encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);
            Encabezado.addCell(img);
            Encabezado.addCell("");
            //info empresa
            String config = "SELECT * FROM config";
            String mensaje = ""; //como solo existe una config( osea datos de solo esta sede ) solo habra una fila
            try {
                con = cn.getConnection();
                ps = con.prepareStatement(config);
                rs = ps.executeQuery();
                if (rs.next()) { //solo existe una fila en esta consulta
                    mensaje = rs.getString("mensaje");
                    Encabezado.addCell("Ruc:    " + rs.getString("ruc") + "\nNombre: " + rs.getString("nombre") + "\nTeléfono: " + rs.getString("telefono") + "\nDirección: " + rs.getString("direccion") + "\n\n");
                } //de la bd extrae los datos para añadirlo a las celdas correspondientes al encabezado
            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            //
            Encabezado.addCell(fecha);
            doc.add(Encabezado); //AQUI RECIEN SE AÑADE AL DOCUMENTO LA TABLA ENCABEZADO CON SUS RESPECTIVOS DATOS
            //cliente
            Paragraph cli = new Paragraph();
            cli.add(Chunk.NEWLINE);
            cli.add("DATOS DEL CLIENTE" + "\n\n");
            doc.add(cli);//añade un parrafo más al contenido del documento

            PdfPTable proveedor = new PdfPTable(3); //CREA UNA TABLA CON 3 COLUMNAS para PROVEEDOR
            proveedor.setWidthPercentage(100); // OJO QUE ESTA TABLA DEBE SER AÑADIDA MÁS ADELANTE MEDIANTE DOCUMENTO.ADD
            proveedor.getDefaultCell().setBorder(0);
            float[] columnWidthsCliente = new float[]{50f, 25f, 25f};//ESTABLECE LOS ANCHOS RELATIVOS DE LAS COLUMNAS
            proveedor.setWidths(columnWidthsCliente);
            proveedor.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell cliNom = new PdfPCell(new Phrase("Nombre", negrita)); //REPRESENTA el contenido de una celda en la tabla
            PdfPCell cliTel = new PdfPCell(new Phrase("Télefono", negrita)); //REPRESENTA UNA CELDA EN UNA TABLA (contenido)
            PdfPCell cliDir = new PdfPCell(new Phrase("Dirección", negrita)); //DEBEn SER AÑADIDOS CON un metodo de la tabla
            cliNom.setBorder(Rectangle.NO_BORDER); //estable el tipo de borde 
            cliTel.setBorder(Rectangle.NO_BORDER); //establece su tipo de borde
            cliDir.setBorder(Rectangle.NO_BORDER);
            proveedor.addCell(cliNom);//CREA Y AÑADE UNA CELDA A LA TABLA CON LO QUE SE LE PROPORCIONO COMO ARGUMENTO
            proveedor.addCell(cliTel); //CREA Y AÑADE UNA CELDA A LA TABLA
            proveedor.addCell(cliDir);
            String prove = "SELECT * FROM clientes WHERE id = ?"; //Consulta que solo extrae una fila a travez de su Id
            try {
                ps = con.prepareStatement(prove);
                ps.setInt(1, Cliente); //busca la consulta a partir del ID la cual se le introdujo como argumento en el metodo
                rs = ps.executeQuery();
                if (rs.next()) { //DE LA CONSULTA SOLO HABRA UNA FILA COMO RESULTADO DESDE LA TABLA CLIENTES
                    proveedor.addCell(rs.getString("nombre")); //crea y añade una celda con el texto proporcionado desde la BD
                    proveedor.addCell(rs.getString("telefono"));//crea y añade una celda a la tabla con el texto proporcionado
                    proveedor.addCell(rs.getString("direccion") + "\n\n");
                } else {
                    proveedor.addCell("Publico en General");
                    proveedor.addCell("S/N");
                    proveedor.addCell("S/N" + "\n\n");
                }

            } catch (SQLException e) {
                System.out.println(e.toString());
            }
            doc.add(proveedor); //AÑADE la tabla ya con los DATOS AL DOCUMENTO

            PdfPTable tabla = new PdfPTable(4); //se instancia una tabla (principal creo) que TENDRA 4 COLUMNAS
            tabla.setWidthPercentage(100); //establece el ancho de la tabla como % de la pagina completa
            tabla.getDefaultCell().setBorder(0);
            float[] columnWidths = new float[]{10f, 50f, 15f, 15f}; //ESTABLECE LOS ANCHOS RELATIVOS DE LAS COLUMNAS
            tabla.setWidths(columnWidths);
            tabla.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell c1 = new PdfPCell(new Phrase("Cant.", negrita)); //Representa una celda en una tabla.
            PdfPCell c2 = new PdfPCell(new Phrase("Descripción.", negrita));//Representa una celda en una tabla.
            PdfPCell c3 = new PdfPCell(new Phrase("P. unt.", negrita));
            PdfPCell c4 = new PdfPCell(new Phrase("P. Total", negrita));
            c1.setBorder(Rectangle.NO_BORDER); //establece que estas celdas no tengan bordes
            c2.setBorder(Rectangle.NO_BORDER);
            c3.setBorder(Rectangle.NO_BORDER);
            c4.setBorder(Rectangle.NO_BORDER);
            c1.setBackgroundColor(BaseColor.LIGHT_GRAY);
            c2.setBackgroundColor(BaseColor.LIGHT_GRAY);
            c3.setBackgroundColor(BaseColor.LIGHT_GRAY);
            c4.setBackgroundColor(BaseColor.LIGHT_GRAY);
            tabla.addCell(c1); //ahora sí se añaden dichas CELDAS A LA TABLA YA CON SU CONTENIDO
            tabla.addCell(c2); //ADJUNTA DICHA CELDA A LA TABLA
            tabla.addCell(c3);
            tabla.addCell(c4);
            String product = "SELECT d.id, d.id_pro,d.id_venta, d.precio, d.cantidad, p.id, p.nombre FROM detalle d INNER JOIN productos p ON d.id_pro = p.id WHERE d.id_venta = ?";
            try { //al parecer si es la consulta principal pues extrae un resumen de los datos a mostrar en la Venta
                ps = con.prepareStatement(product);
                ps.setInt(1, idventa); //se asgina el id ingresado como argumento en el metodo principal
                rs = ps.executeQuery(); // se ejecuta la consulta que solo extrae una fila
                while (rs.next()) { 
                    double subTotal = rs.getInt("cantidad") * rs.getDouble("precio");
                    tabla.addCell(rs.getString("cantidad")); //CREA Y AÑADE A LA TABLA UNA CELDA CON UN TEXTO PROPORCIONADO 
                    tabla.addCell(rs.getString("nombre"));////CREA Y AÑADE A LA TABLA UNA CELDA CON UN TEXTO PROPORCIONADO
                    tabla.addCell(rs.getString("precio"));
                    tabla.addCell(String.valueOf(subTotal));
                }

            } catch (SQLException e) {
                System.out.println(e.toString());
            } //sEGUIDAMENTE
            doc.add(tabla);//SE AÑADE LA TABLA PRINCIPAL (RESUMEN DE VENTA) AL DOCUMENTO PDF
            Paragraph info = new Paragraph(); //se instancia un nuevo parrafo 
            info.add(Chunk.NEWLINE);
            info.add("Total S/: " + total); //en el parrafo se añade el total que tambien proviene como argumento del metodo
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info); //SE AGREGA ESTE PARRAFO AL DOCUMENTO PDF
            Paragraph firma = new Paragraph(); //nuevo parrafo para la firma y cosas finales
            firma.add(Chunk.NEWLINE);
            //firma.add("Cancelacion \n\n");
            //firma.add("------------------------------------\n");
           // firma.add("Firma \n");
           // firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma); //se añade la firma al documento pdf
            Paragraph gr = new Paragraph(); //SE INSTANCIA UN NUEVO PARRAFO
            gr.add(Chunk.NEWLINE);
            gr.add(mensaje); //al parrafo se le añade un String(proviene de la tabla config creo que es un dato de la sucursal)
            gr.setAlignment(Element.ALIGN_CENTER);
            doc.add(gr); //se añade este ultimo parrafo al documento pdf 
            doc.close(); //se cierra el documento
            archivo.close();
            Desktop.getDesktop().open(salida); //creo que esto
        } catch (DocumentException | IOException e) {
            System.out.println(e.toString());
        }
    }

    
}
