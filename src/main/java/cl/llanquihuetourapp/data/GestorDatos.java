package cl.llanquihuetourapp.data;

import cl.llanquihuetourapp.model.*;
import cl.llanquihuetourapp.util.RutInvalidoException;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Administra las colecciones del sistema como personas, tours, reservas y registros
 */
public class GestorDatos {

    private HashMap <String, Persona> personas = new HashMap <>();
    private HashMap <String, Tour> tours = new HashMap <>();
    private ArrayList<Reserva> reservas = new ArrayList <>();
    private ArrayList<Registrable> registros = new ArrayList <>();


    /**
     * Lee el archivo de personas y crea sus objetos de su mismo tipo (Cliente, Guia, Operador de transporte, Proveedor de alojamiento)
     * @param rutaArchivo
     * @return lista de personas
     * @throws IOException
     */
    public ArrayList<Persona> cargarPersonas(Path rutaArchivo) throws IOException {

        ArrayList<Persona> listaPersonas = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (linea.isBlank()) {
                    continue;
                }

                String[] campos = linea.split(",", -1);

                if (campos.length != 10) {
                    System.out.println("Se omite linea " + numeroLinea + ": se esperaban 10 campos");
                    continue;
                }

                try {
                    String tipo = campos[0].trim();
                    Rut rut = new Rut(campos[1].trim());
                    String nombre = campos[2].trim();
                    String telefono = campos[3].trim();
                    Direccion direccion = new Direccion(campos[4].trim(), Integer.parseInt(campos[5].trim()), campos[6].trim(), campos[7].trim());

                    String dato = campos[8].trim();

                    Persona persona;

                    if(tipo.equalsIgnoreCase("Cliente")){
                        persona = new Cliente(nombre, rut, telefono, direccion, dato);
                    }else if(tipo.equalsIgnoreCase("Guia")){
                        persona = new Guia(nombre, rut, telefono, direccion, dato);
                    }else if(tipo.equalsIgnoreCase("Transporte")){
                        persona = new OperadorTransporte(nombre,rut,telefono,direccion,dato,Integer.parseInt(campos[9].trim()));
                    }else if(tipo.equalsIgnoreCase("Alojamiento")){
                        persona = new ProveedorAlojamiento(nombre,rut,telefono,direccion,dato);
                    }else {
                        System.out.println("Se omite la linea " + numeroLinea + ": tipo de usuario desconocido (" + tipo + ")");
                        continue;
                    }

                    if (agregarPersona(persona)){
                        listaPersonas.add(persona);
                    }else {
                        System.out.println("se omite la linea " + numeroLinea + ": el rut ya existe");
                    }

                }catch (RutInvalidoException e){
                    System.out.println("Se omite linea " + numeroLinea + ": " + e.getMessage());
                }catch (IllegalArgumentException e){
                    System.out.println("Se omite linea " + numeroLinea + ": " + e.getMessage());
                }
            }
        }
        return listaPersonas;
    }


    /**
     * Lee el archivo de texto, lo agrega a un arreglo de strings y lo separa cada línea por comas
     * @param rutaArchivo
     * @return Lista de cada elemento con su arreglo
     * @throws IOException
     */
    private ArrayList<String[]> leerLineas (Path rutaArchivo) throws IOException {

        ArrayList<String[]> lineas = new ArrayList<>();

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {

            String linea;

            while ((linea = lector.readLine()) != null) {
                if (!linea.isBlank()) {
                    lineas.add(linea.split(",", -1));
                }
            }
        }

        return lineas;
    }


    /**
     * Lee el archivo de tours, debe tener 5 campos: codigo, nombre, precio, cupos y rut del guía
     * @param rutaArchivo
     * @return Lista de tours
     * @throws IOException
     */
    public ArrayList<Tour> cargarTours (Path rutaArchivo) throws IOException {

        ArrayList<Tour> listaTours = new ArrayList<>();

        for (String[] campos : leerLineas(rutaArchivo)) {
            if (campos.length != 5) {
                System.out.println("Se esperaban 5 campos");
                continue;
            }


            try {

                String codigo = campos[0].trim();
                Persona guia = personas.get(Rut.limpiar(campos[4]));

                if (!(guia instanceof Guia) || tours.containsKey(codigo)) {
                    System.out.println("Se omite el tour " + codigo + ": el guia no existe o el codigo ya esta registrado");

                    continue;
                }

                Tour tour = new Tour(campos[1].trim(), Integer.parseInt(campos[2].trim()), Integer.parseInt(campos[3].trim()), (Guia) guia, codigo);

                tours.put(codigo, tour);
                registros.add(tour);
                listaTours.add(tour);

            } catch (IllegalArgumentException e) {
                System.out.println("Se omite el tour " + campos[0] + ": " + e.getMessage());
            }
        }
        return listaTours;
    }

    /**
     * Lee el archivo de reservas, debe tener 4 campos: codigo, rut del cliente, codigo del tour y cantidad de personas
     * @param rutaArchivo
     * @return Lista de reservas
     * @throws IOException
     */
    public ArrayList<Reserva> cargarReservas (Path rutaArchivo) throws IOException {

        ArrayList<Reserva> listaReservas = new ArrayList<>();

        for (String[] campos : leerLineas(rutaArchivo)) {
            if (campos.length != 4) {
                System.out.println("Se esperaban 4 campos");
                continue;
            }


            try {

                Persona cliente = personas.get(Rut.limpiar(campos[1]));
                Tour tour = tours.get(campos[2].trim().toUpperCase());
                int cantidad = Integer.parseInt(campos[3].trim());

                if (cliente instanceof Cliente && tour != null && tour.reservarCupos(cantidad)) {
                    Reserva reserva = new Reserva(campos[0].trim(), (Cliente) cliente, tour, cantidad);

                    reservas.add(reserva);
                    registros.add(reserva);
                    listaReservas.add(reserva);

                } else {
                    System.out.println("Se omite la reserva " + campos[0] + ": cliente o tour inexistente, o sin cupos");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Se omite la reserva " + campos[0] + ": no valido");
            }
        }
        return listaReservas;
    }

    /**
     * Guarda una persona en el hashmap y en la lista de registros
     * @param persona
     * @return true si se agrego correctamente, false si el rut ya esta registrado
     */
    private boolean agregarPersona(Persona persona){

        String clave = persona.getRut().getNumeroRut();

        if (personas.containsKey(clave)) {
            return false;
        }

        personas.put(clave, persona);
        registros.add(persona);
        return true;
    }


    /**
     * Muestra los datos de todos las personas registradas
     */
    public void listaPersonas () {
        for (Registrable registro : registros) {
            if (registro instanceof Persona) {
                registro.mostrarDatos();
            }
        }
    }

    /**
     * Muestra los datos de los tours cargados
     */
    public void listaTours () {
        for (Tour tour : tours.values()) {
            tour.mostrarDatos();
        }
    }


    /**
     * Muestra los datos de las reservas realizadas
     */
    public void listaReservas () {
        for (Reserva reserva : reservas) {
            reserva.mostrarDatos();
        }
    }

    //Buscar

    /**
     * Busca una persona por su rut
     * @param rut
     * @return persona encontrada o null
     */
    public Persona buscarPersona(String rut){
        return personas.get(Rut.limpiar(rut));
    }

    /**
     * Busca un tour por su codigo
     * @param codigo
     * @return tour encontrado o null
     */
    public Tour buscarTour(String codigo){
        return tours.get(codigo.trim().toUpperCase());
    }


    //Filtrar

    /**
     * Filtra tour por su precio menor o igual al indicado
     * @param precioMaximo
     * @return lista de los tours que pasan el filtro
     */
    public ArrayList<Tour> filtrarTours (int precioMaximo){

        ArrayList<Tour> resultado = new ArrayList<>();

        for (Tour tour : tours.values()) {
            if (tour.getPrecio() <= precioMaximo) {
                resultado.add(tour);
            }
        }
        return resultado;
    }

    /**
     * Filtra tours por su nombre
     * @param texto
     * @return lista de tours que pasan el filtro
     */
    public ArrayList<Tour> filtrarTours (String texto){

        ArrayList<Tour> resultado = new ArrayList<>();

        for (Tour tour : tours.values()) {
            if (tour.getNombre().toLowerCase().contains(texto.toLowerCase())) {
                resultado.add(tour);
            }
        }
        return resultado;
    }

    //Reserva

    /**
     * Crea una reserva si el cliente existe en la lista de personas, el tour existe y si quedan cupos disponibles
     * @param rutCliente
     * @param codigoTour
     * @param cantidad
     * @return reserva creada o null si no es posible crearla
     */
    public Reserva crearReserva(String rutCliente, String codigoTour, int cantidad){

        Persona cliente = buscarPersona(rutCliente);
        Tour tour = buscarTour(codigoTour);

        if (!(cliente instanceof  Cliente) || tour == null || !tour.reservarCupos(cantidad)) {
            System.out.println("No se puede crear la reserva: cliente o tour inexistente, o sin cupos");
            return null;
        }

        Reserva reserva = new Reserva(String.format("R%03d", reservas.size() +1), (Cliente) cliente, tour, cantidad);

        reservas.add(reserva);
        registros.add(reserva);
        return reserva;

    }


    /**
     * Recorre la lista de registros usando el metodo registrar() de cada uno y usa instanceof para indicar el tipo de cada uno
     */
    public void registrarTodos(){

        for (Registrable registro : registros) {
            registro.registrar();

            if (registro instanceof Cliente) {
                System.out.println(" -> Es un cliente");
            }else if (registro instanceof Guia) {
                System.out.println(" -> Es un guia");
            }else if (registro instanceof ProveedorAlojamiento) {
                System.out.println(" -> Es un proveedor de alojamiento");
            } else if (registro instanceof OperadorTransporte){
                System.out.println(" -> Es un operador de transporte");
            }else {
                System.out.println(" -> es un tour o una reserva");
            }
        }
    }

}