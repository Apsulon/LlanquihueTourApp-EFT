package cl.llanquihuetourapp.util;

/**
 * Excepcion que se lanza cuando el RUT no tiene un formato valido
 */
public class RutInvalidoException extends Exception {

    /**
     * Crea la excepcion con un mensaje de error
     * @param mensaje
     */
    public RutInvalidoException(String mensaje) {
            super(mensaje);
        }

}
