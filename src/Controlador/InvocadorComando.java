package Controlador;

import Interfaces.IComando;
import java.util.Objects;

/** Invoker: solo conoce el contrato IComando. */
public class InvocadorComando {

    private IComando comando;

    public void setComando(IComando comando) {
        this.comando = Objects.requireNonNull(comando, "El comando es obligatorio");
    }

    public boolean ejecutar() {
        if (comando == null) {
            throw new IllegalStateException("No hay un comando configurado");
        }
        return comando.ejecutar();
    }
}
