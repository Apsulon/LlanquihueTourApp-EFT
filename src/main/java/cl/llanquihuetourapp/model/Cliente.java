package cl.llanquihuetourapp.model;

/**
 * Representa un cliente
 */
public class Cliente extends Persona implements Registrable{

    private String email;

    /**
     * Crea un cliente
     * @param nombre
     * @param rut
     * @param telefono
     * @param direccion
     * @param email
     */
    public Cliente(String nombre, Rut rut, String telefono, Direccion direccion, String email) {
        super(nombre, rut, telefono, direccion);
        setEmail(email);
    }

    /** Retorna  el email del cliente */
    public String getEmail() {
        return email;
    }

    /** Cambia el email del cliente  */
    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("El email esta vacio");
        }
        this.email = email.trim();
    }

    /** Retorna una descripcion del cliente */
    @Override
    public String toString() {
        return "Cliente{" +
                "email='" + email + '\'' +
                '}';
    }

    /** Muestra un mensaje indicando que el cliente fue registrado  */
    @Override
    public void registrar(){
        System.out.println("Registrando Cliente: " + getNombre());
    }

    /** Muestra los datos del cliente  */
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("   Email: " + email);
    }

}
