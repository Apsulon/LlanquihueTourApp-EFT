package cl.llanquihuetourapp.model;

/**
 * Representa la direccion de una persona
 */
public class Direccion {

    private String nombreCalle;
    private int numeroCalle;
    private String comuna;
    private String region;

    /**
     * Crea una direccion
     * @param nombreCalle
     * @param numeroCalle
     * @param comuna
     * @param region
     */
    public Direccion(String nombreCalle, int numeroCalle, String comuna, String region) {
        setNombreCalle(nombreCalle);
        setNumeroCalle(numeroCalle);
        setComuna(comuna);
        setRegion(region);
    }

    /** Retorna el nombre de la calle */
    public String getNombreCalle() {
        return nombreCalle;
    }

    /** Cambia el nombre de la calle  */
    public void setNombreCalle(String nombreCalle) {

        if (nombreCalle == null || nombreCalle.isBlank()) {
            throw new IllegalArgumentException("El nombre de la calle no puede estar vacia");
        }

        this.nombreCalle = nombreCalle.trim();
    }

    /** Retorna el número de la calle */
    public int getNumeroCalle() {
        return numeroCalle;
    }

    /** Cambia el número de la calle  */
    public void setNumeroCalle(int numeroCalle) {

        if (numeroCalle < 0) {
            throw new IllegalArgumentException("El numero de la calle no puede ser menor que 0");
        }

        this.numeroCalle = numeroCalle;
    }

    /** Retorna la comuna */
    public String getComuna() {
        return comuna;
    }

    /** Cambia la comnuna  */
    public void setComuna(String comuna) {

        if (comuna == null || comuna.isBlank()) {
            throw new IllegalArgumentException("La comuna no puede estar vacia");
        }

        this.comuna = comuna.trim();
    }

    /** Retorna la region */
    public String getRegion() {
        return region;
    }

    /** Cambia la region  */
    public void setRegion(String region) {

        if (region == null || region.isBlank()) {
            throw new IllegalArgumentException("La region no puede estar vacia");
        }

        this.region = region.trim();
    }

    /** Muestra una descripcion de la direccion  */
    @Override
    public String toString() {
        return "Direccion{" +
                "nombreCalle='" + nombreCalle + '\'' +
                ", numeroCalle=" + numeroCalle +
                ", comuna='" + comuna + '\'' +
                ", region='" + region + '\'' +
                '}';
    }
}
