package cl.llanquihuetourapp.model;

/**
 * Clase base de las personas del sistema como clientes, guías, operadores y proveedores.
 */
public abstract class Persona implements Registrable{

    private String nombre;
    private Rut rut;
    private String telefono;
    private Direccion direccion;

    /**
     *Crea una persona
     * @param nombre
     * @param rut
     * @param telefono
     * @param direccion
     */
    public Persona(String nombre, Rut rut, String telefono, Direccion direccion) {

        if (rut == null) {
            throw new IllegalArgumentException("Debe ingresar un rut");
        }

        if (direccion == null) {
            throw new IllegalArgumentException("Debe ingresar una direccion");
        }

        this.rut = rut;
        this.direccion = direccion;
        setNombre(nombre);
        setTelefono(telefono);
        }

    /** Retorna el nombre de la persona  */
    public String getNombre() {
        return nombre;
    }

    /** Cambia el nombre de la persona  */
    public void setNombre(String nombre) {

        if (nombre == null ||  nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }

        this.nombre = nombre;
    }

    /** Retorna  el rut de la persona*/
    public Rut getRut() {
        return rut;
    }

    /** Retorna el telefono de la persona */
    public String getTelefono() {
        return telefono;
    }

    /** Cambia el telefono de la persona  */
    public void setTelefono(String telefono) {

        if (telefono == null ||  telefono.isBlank()) {
            throw new IllegalArgumentException("El telefono no puede estar vacio");
        }

        this.telefono = telefono;
    }

    /** Retorna la direccion de la persona */
    public Direccion getDireccion() {
        return direccion;
    }

    /** Cambia la direccion de la persona  */
    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /** Retorna  una descripcion de la persona */
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", rut=" + rut +
                ", telefono='" + telefono + '\'' +
                ", direccion=" + direccion +
                '}';
    }

    /** Muestra el nombre, rut, telefono y direccion de la persona  */
    @Override
    public void mostrarDatos(){
        System.out.println("Nombre: " + nombre + " | Rut: " + rut + " | Telefono: " + telefono
        + " | Direccion: " + direccion);
    }

}
