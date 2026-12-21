package cl.llanquihuetourapp.app;

import cl.llanquihuetourapp.data.GestorDatos;
import cl.llanquihuetourapp.ui.VentanaPrincipal;

import java.io.IOException;
import java.nio.file.Path;

public class Main {

    /**
     * Ejecuta el programa, crea el gestor y la ventana del programa, cargando todos los archivos txt
     * @param args
     */
    public static void main(String[] args) {

        GestorDatos gestor = new GestorDatos();

        VentanaPrincipal ventana = new VentanaPrincipal(gestor);

        try {

            gestor.cargarPersonas(Path.of("src/main/resources/personas.txt"));
            gestor.cargarTours(Path.of("src/main/resources/tours.txt"));
            gestor.cargarReservas(Path.of("src/main/resources/reservas.txt"));

        } catch (IOException e) {
            System.out.println("Error al leer los archivos: " + e.getMessage());
        }

        ventana.iniciar();
    }

}