package Interfaces;

import Modelo.Comprobante;

/**
 * Genera el comprobante. Devuelve true si se generó, false si falló.
 * No lanza excepciones ni modifica el Comprobante.
 */
public interface IGeneradorComprobante {
    boolean generar(Comprobante comprobante);
}