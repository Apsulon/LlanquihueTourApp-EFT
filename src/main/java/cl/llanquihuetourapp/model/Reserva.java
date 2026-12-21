package cl.llanquihuetourapp.model;

/**
 * Representa una Reserva del sistma
 */
public class Reserva implements Registrable {

    private String codigo;
    private Cliente cliente;
    private Tour tour;
    private int cantidadPersonas;

    /**
     * Crea una Reserva en el sistema
     * @param codigo
     * @param cliente
     * @param tour
     * @param cantidadPersonas
     */
    public Reserva(String codigo, Cliente cliente, Tour tour, int cantidadPersonas) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.tour = tour;
        this.cantidadPersonas = cantidadPersonas;
    }

    /** Retorna el codigo de la reserva */
    public String getCodigo() {
        return codigo;
    }

    /** Retorna el cliente que esta reservando */
    public Cliente getCliente() {
        return cliente;
    }

    /** Retorna el tour de la reserva */
    public Tour getTour() {
        return tour;
    }

    /** Retorna la cantidad de personas de la reserva */
    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    /** Muestra una descripcion de la reserva  */
    @Override
    public String toString() {
        return "Reserva{" +
                "codigo='" + codigo + '\'' +
                ", cliente=" + cliente +
                ", tour=" + tour +
                ", cantidadPersonas=" + cantidadPersonas +
                '}';
    }

    /** Retorna el valor total de la reserva */
    public int valorTotal() {
        return tour.getPrecio() * cantidadPersonas;
    }

    /** Muestra un mensaje indicando que la reserva fue registrada  */
    @Override
    public void registrar () {
        System.out.println("Registrando Reserva: " + codigo);
    }

    /**
     * Muestra los datos de la Reserva
     */
    @Override
    public void mostrarDatos() {
        System.out.println("Reserva " + codigo + ": " + cliente.getNombre() + " | " + tour.getNombre() +  " | " + cantidadPersonas + " Valor: " + valorTotal());
    }
}
