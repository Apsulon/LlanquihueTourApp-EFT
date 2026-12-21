package cl.llanquihuetourapp.model;

/**
 * Contrato que cumplen los objetos que se pueden registrar y mostrar en el sistema
 */
public interface Registrable {

    /** Registra el objeto en el sistema  */
    void registrar();

    /** Muestra los datos completos del objeto  */
    void mostrarDatos();

}
