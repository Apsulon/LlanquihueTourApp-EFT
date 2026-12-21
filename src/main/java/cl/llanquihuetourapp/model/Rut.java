package cl.llanquihuetourapp.model;

import cl.llanquihuetourapp.util.RutInvalidoException;

/**
 * Representa un RUT Chileno validado
 */
public class Rut {

   private String numeroRut;

    /**
     * Crea un rut a partir de un texto y valida su formato
     * @param numeroRut RUT escrito por el usuario
     * @throws RutInvalidoException
     */
   public Rut(String numeroRut) throws RutInvalidoException {
       String limpio = limpiar(numeroRut);

       if (!limpio.matches("[0-9]+-[0-9kK]")) {
           throw new RutInvalidoException("Rut no valido: " + numeroRut);
       }
       this.numeroRut = limpio;
   }

    /**
     * Quita los puntos, espacios del texto y lo convierte a mayusculas
     * @param texto RUT escrito por el usuario
     * @return
     */
   public static String limpiar(String texto){
       if (texto == null) {
           return "";
       }
       return texto.replace(".", "").replace(" ", "").toUpperCase();
   }

    /**
     * Retorna el RUT limpio con guion y sin puntos
     * @return Rut como texto
     */
   public String getNumeroRut() {
       return numeroRut;
   }

    /**
     * Retorna el rut como texto
     * @return el rut limpio
     */
    @Override
    public String toString() {
        return numeroRut;
    }
}
