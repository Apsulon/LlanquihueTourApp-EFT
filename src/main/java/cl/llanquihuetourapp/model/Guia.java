package cl.llanquihuetourapp.model;

/**
 * Representa un Guía turistico de la agencia
 */
public class Guia extends Persona implements Registrable {

    private String idioma;

    /**
     * Crea un guía
     * @param nombre
     * @param rut
     * @param telefono
     * @param direccion
     * @param idioma
     */
    public Guia(String nombre, Rut rut, String telefono, Direccion direccion, String idioma) {
        super(nombre, rut, telefono, direccion);
        setIdioma(idioma);
    }

    /** Retorna el idioma del guia */
    public String getIdioma() {
        return idioma;
    }

    /** Cambia el idioma del guia  */
    public void setIdioma(String idioma) {
        if (idioma == null || idioma.isBlank()) {
            throw new IllegalArgumentException("El idioma no puede estar vacio");
        }
        this.idioma = idioma.trim();
    }

    /** Retorna una descripcion del guia */
    @Override
    public String toString() {
        return "Guia{" +
                "idioma='" + idioma + '\'' +
                '}';
    }

    /** Muestra un mensaje indicando que el guía fue registrado  */
    @Override
    public void registrar () {
        System.out.println("Registrando Guia Turistico: " + getIdioma());
    }

    /** Muestra los datos del guía  */
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Idioma: " + idioma);
    }
}
