package Servicio;

import Interfaces.IGeneradorComprobante;
import Modelo.Cliente;
import Modelo.Comprobante;
import Modelo.Config;
import Modelo.LineaComprobante;
import java.util.ArrayList;
import java.util.List;

public class PruebaComprobante {

    public static void main(String[] args) {
        Config empresa = new Config(1, "20123456789", "Tambo Lima", "999888777", "Av. Principal 123", "Gracias por su compra");
        Cliente cliente = new Cliente(1, "12345678", "Juan Perez", "987654321", "Jr. Los Olivos 45");
        List<LineaComprobante> lineas = new ArrayList<>();
        lineas.add(new LineaComprobante(2, "Gaseosa 500ml", 3.50));
        lineas.add(new LineaComprobante(1, "Pan de molde", 8.90));
        Comprobante c = new Comprobante(1, "Administrador", "29/11/2026", 15.90, empresa, cliente, lineas);

        IGeneradorComprobante[] generadores = {new GeneradorComprobantePDF(), new GeneradorComprobanteTXT()};
        for (IGeneradorComprobante g : generadores) {
            System.out.println(g.getClass().getSimpleName() + " -> " + g.generar(c));
        }
    }
}