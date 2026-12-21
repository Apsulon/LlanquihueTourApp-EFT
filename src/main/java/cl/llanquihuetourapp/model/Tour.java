package cl.llanquihuetourapp.model;

/**
 * Representa el tour de la agencia, con su nombre, precio, cupos, guia y codigo
 */
public class Tour implements Registrable{

    private String nombre;
    private int precio;
    private int cupos;
    private Guia guia;
    private String codigo;

    /**
     * Crea un tour
     * @param nombre
     * @param precio
     * @param cupos
     * @param guia
     * @param codigo
     */
    public Tour(String nombre, int precio, int cupos, Guia guia, String codigo) {
        this.nombre = nombre;
        this.precio = precio;
        this.cupos = cupos;
        this.guia = guia;
        this.codigo = codigo;
    }

    /** Retorna el nombre del tour */
    public String getNombre() {
        return nombre;
    }

    /** Retorna el precio por persona */
    public int getPrecio() {
        return precio;
    }

    /** Retorna la cantidad de cupos disponibles */
    public int getCupos() {
        return cupos;
    }

    /** Retorna el guia del tour */
    public Guia getGuia() {
        return guia;
    }

    /** Retorna el codigo del tour */
    public String getCodigo() {
        return codigo;
    }

    /** Retorna una descripcion del tour */
    @Override
    public String toString() {
        return "Tour{" +
                "nombre='" + nombre + '\'' +
                ", precio=" + precio +
                ", cupos=" + cupos +
                ", guia=" + guia +
                ", codigo=" + codigo +
                '}';
    }

    /** Muestra un mensaje indicando que el tour fue registrado */
    @Override
    public void registrar() {
        System.out.println("Registrando Tour: " + codigo + " - " + nombre );
    }

    /** Muestra los datos completos del tour  */
    @Override
    public void mostrarDatos() {
        System.out.println("Tour " + codigo + ": " + nombre + " | Precio: " + precio + " | Cupos: " + cupos + " | Guia: " + guia.getNombre() );
    }

    /**
     * Calcula los cupos restante de un tour luego de una reserva
     * @param cantidad de personas que reservan
     * @return true si hay cupos y se descuentan correctamente, o false si no es posible
     */
    public boolean reservarCupos (int cantidad) {

        if (cantidad <=  0 || cantidad > cupos) {
            return false;
        }

        cupos = cupos - cantidad;
        return true;
    }

    /**
     * Devuelve los cupos del tour
     * @param cantidad de cupos
     */
    public void liberarCupos(int cantidad) {
        cupos = cupos + cantidad;
    }

}
