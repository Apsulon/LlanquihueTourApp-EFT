package cl.llanquihuetourapp.model;

/**
 * Representa un Proveedor de alojamiento de la agencia
 */
public class ProveedorAlojamiento extends Persona {

    private String tipoAlojamiento;

    /**
     * Crea un Proveedor de alojamiento
     * @param nombre
     * @param rut
     * @param telefono
     * @param direccion
     * @param tipoAlojamiento
     */
    public ProveedorAlojamiento(String nombre, Rut rut, String telefono, Direccion direccion, String tipoAlojamiento) {
        super(nombre, rut, telefono, direccion);
        setTipoAlojamiento(tipoAlojamiento);
    }

    /** Retorna el tipo de alojamiento */
    public String getTipoAlojamiento() {
        return tipoAlojamiento;
    }

    /** Cambia el tipo de alojamiento  */
    public void setTipoAlojamiento(String tipoAlojamiento) {
        if (tipoAlojamiento == null || tipoAlojamiento.isBlank()) {
            throw new IllegalArgumentException("El tipo de alojamiento no puede estar vacio");
        }
        this.tipoAlojamiento = tipoAlojamiento.trim();
    }

    /** Muestra una descripcion del proveedor de alojamiento  */
    @Override
    public String toString() {
        return "ProveedorAlojamiento{" +
                "tipoAlojamiento='" + tipoAlojamiento + '\'' +
                '}';
    }

    /** Muestra un mensaje indicando que el proveedor de alojamiento fue registrado  */
    @Override
    public void registrar(){
        System.out.println("Registrando Proveedor de alojamiento:" + getNombre());
    }

    /** Muestra los datos del Proveedor de alojamiento  */
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println(" Alojamiento: " + this.tipoAlojamiento);
    }

}

