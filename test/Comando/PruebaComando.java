package Comando;

import Controlador.InvocadorComando;
import Fachada.VentaFacade;
import Interfaces.IEmisorComprobante;
import Interfaces.IVentaRepositorio;
import Modelo.Comprobante;
import Modelo.Detalle;
import Modelo.Venta;
import java.util.Collections;

/** Prueba ejecutable con main; no requiere JUnit, MySQL ni crear archivos PDF. */
public class PruebaComando {

    private static int comprobaciones;

    private static void verificar(boolean condicion, String caso) {
        if (!condicion) {
            throw new AssertionError(caso);
        }
        comprobaciones++;
        System.out.println("OK: " + caso);
    }

    private static void verificarExcepcion(Class<? extends RuntimeException> tipo,
            Runnable accion, String caso) {
        try {
            accion.run();
        } catch (RuntimeException ex) {
            verificar(tipo.isInstance(ex), caso);
            return;
        }
        throw new AssertionError(caso + ": no se produjo la excepcion esperada");
    }

    public static void main(String[] args) {
        final int[] llamadas = {0};
        final int[] recibido = {0};
        IEmisorComprobante emisor = id -> {
            llamadas[0]++;
            recibido[0] = id;
            return true;
        };
        ComandoGenerarComprobante comando = new ComandoGenerarComprobante(emisor, 6);
        verificar(llamadas[0] == 0, "Crear el comando no ejecuta la solicitud");

        InvocadorComando invocador = new InvocadorComando();
        verificarExcepcion(IllegalStateException.class, () -> invocador.ejecutar(),
                "Se rechaza ejecutar sin configurar un comando");
        invocador.setComando(comando);
        verificar(llamadas[0] == 0, "Configurar el comando no ejecuta la solicitud");
        verificar(invocador.ejecutar(), "Se propaga el resultado correcto");
        verificar(llamadas[0] == 1 && recibido[0] == 6,
                "Una ejecucion delega una vez y conserva el identificador");

        invocador.setComando(new ComandoGenerarComprobante(id -> false, 7));
        verificar(!invocador.ejecutar(), "Se propaga el resultado de fallo");
        invocador.setComando(() -> true);
        verificar(invocador.ejecutar(), "El Invoker acepta otro IComando sin cambios");
        verificarExcepcion(NullPointerException.class,
                () -> new ComandoGenerarComprobante(null, 1), "Se rechaza un receptor nulo");
        verificarExcepcion(IllegalArgumentException.class,
                () -> new ComandoGenerarComprobante(emisor, 0), "Se rechaza el identificador cero");
        verificarExcepcion(IllegalArgumentException.class,
                () -> new ComandoGenerarComprobante(emisor, -1), "Se rechaza un identificador negativo");
        verificarExcepcion(NullPointerException.class,
                () -> invocador.setComando(null), "Se rechaza un comando nulo");

        RepositorioLectura repositorio = new RepositorioLectura();
        final int[] generaciones = {0};
        VentaFacade fachada = new VentaFacade(repositorio,
                id -> { throw new AssertionError("La reimpresion no consulta stock"); },
                comprobante -> {
                    generaciones[0]++;
                    verificar(comprobante == repositorio.comprobante,
                            "La fachada entrega al generador el comprobante consultado");
                    return true;
                });
        invocador.setComando(new ComandoGenerarComprobante(fachada, 6));
        verificar(invocador.ejecutar(), "Command se integra con la fachada existente");
        verificar(repositorio.consultas == 1 && generaciones[0] == 1,
                "Reimprimir consulta y genera una vez sin registrar ventas ni modificar stock");
        System.out.println("TOTAL: " + comprobaciones + " comprobaciones correctas");
    }

    private static class RepositorioLectura implements IVentaRepositorio {
        final Comprobante comprobante = new Comprobante(6, "Vendedor", "30/11/2026",
                10.0, null, null, Collections.emptyList());
        int consultas;

        @Override
        public Comprobante ObtenerComprobante(int idVenta) {
            verificar(idVenta == 6, "La fachada consulta el identificador solicitado");
            consultas++;
            return comprobante;
        }

        @Override public int RegistrarVenta(Venta venta) {
            throw new AssertionError("La reimpresion no registra ventas");
        }
        @Override public int IdVenta() {
            throw new AssertionError("La reimpresion no busca la ultima venta");
        }
        @Override public int RegistrarDetalle(Detalle detalle) {
            throw new AssertionError("La reimpresion no registra detalles");
        }
        @Override public boolean ActualizarStock(int cantidad, int id) {
            throw new AssertionError("La reimpresion no modifica stock");
        }
    }
}
