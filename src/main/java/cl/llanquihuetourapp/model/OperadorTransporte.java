package cl.llanquihuetourapp.model;

import jdk.swing.interop.SwingInterOpUtils;

/**
 * Representa un operador de transporte de la agencia
 */
public class OperadorTransporte extends Persona implements Registrable {

    private String tipoVehiculo;
    private int capacidadPersonas;

    /**
     * Crea un Operador de transporte
     * @param nombre
     * @param rut
     * @param telefono
     * @param direccion
     * @param tipoVehiculo
     * @param capacidadPersonas
     */
    public OperadorTransporte(String nombre, Rut rut, String telefono, Direccion direccion, String tipoVehiculo, int capacidadPersonas) {
        super(nombre, rut, telefono, direccion);
        setTipoVehiculo(tipoVehiculo);
        setCapacidadPersonas(capacidadPersonas);
    }

    /** Retorna el tipo de vehículo */
    public String getTipoVehiculo() {
        return tipoVehiculo;
    }

    /** Cambia el tipo de vehiculo  */
    public void setTipoVehiculo(String tipoVehiculo) {
        if (tipoVehiculo == null || tipoVehiculo.isBlank()) {
            throw new IllegalArgumentException("El tipo de vehiculo no puede estar vacio");
        }

        this.tipoVehiculo = tipoVehiculo.trim();
    }

    /** Retorna la capacidad de personas del vehículo */
    public int getCapacidadPersonas() {
        return capacidadPersonas;
    }

    /** Cambia la capacidad de personas del vehículo  */
    public void setCapacidadPersonas(int capacidadPersonas) {
        if (capacidadPersonas < 1 || capacidadPersonas > 30) {
            throw new IllegalArgumentException("La capacidad de personas debe estar entre 1 y 30");
        }
        this.capacidadPersonas = capacidadPersonas;
    }

    /** Mueestra una descripcion del operador de transporte  */
    @Override
    public String toString() {
        return "OperadorTransporte{" +
                "tipoVehiculo='" + tipoVehiculo + '\'' +
                ", capacidadPersonas=" + capacidadPersonas +
                '}';
    }

    /** Muestra un mensaje indicando que el operador de transporte fue registrado  */
    @Override
    public void registrar() {
        System.out.println("Registrando Operador de transporte: " + getNombre());
    }

    /** Muestra los datos del operador de transporte  */
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Vehiculo: " + tipoVehiculo);
    }
}
