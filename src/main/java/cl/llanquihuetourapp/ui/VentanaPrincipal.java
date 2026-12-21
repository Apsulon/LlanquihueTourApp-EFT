package cl.llanquihuetourapp.ui;

import cl.llanquihuetourapp.data.GestorDatos;
import cl.llanquihuetourapp.model.Persona;
import cl.llanquihuetourapp.model.Reserva;
import cl.llanquihuetourapp.model.Tour;

import javax.swing.*;
import java.awt.*;
import java.io.OutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;

/**
 * Ventana principal del programa. Permite consultar datos, hacer busquedas, filtrar y crear reservas.
 */
public class VentanaPrincipal extends JFrame {

    private GestorDatos gestor;

    private JTextField txtRutBuscar;
    private JTextField txtFiltro;
    private JTextField txtRutReserva;
    private JTextField txtCantidad;

    private JComboBox<String> cmbTours;

    private JButton btnPersonas;
    private JButton btnTours;
    private JButton btnReservas;
    private JButton btnRegistrar;
    private JButton btnBuscar;
    private JButton btnFiltrar;
    private JButton btnReservar;

    private JTextArea txtArea;

    /**
     * Crea la ventana con tres secciones: consultar, buscar y filtrar, reservar
     * Adicionalmente muestra el área de texto con los resultados
     * @param gestor
     */
    public VentanaPrincipal (GestorDatos gestor) {

        this.gestor = gestor;

        try {

            UIManager.put("control", new Color(45,45,45));
            UIManager.put("text", new Color(255, 255, 255));
            UIManager.put("nimbusLightBackground", new Color(69, 69, 69));
            UIManager.put("nimbusBase", new Color(253, 110, 0));
            UIManager.put("nimbusBlueGrey", new Color(124, 84, 66));
            UIManager.put("nimbusSelectionBackground", new Color(45,115,180));


            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
            UIManager.put("Button.font", new Font(Font.SANS_SERIF, Font.BOLD, 12));

        } catch (Exception e) {
            System.out.println("Error al cargar la interfaz grafica");
        }

        setTitle("Llanquihue Tour");
        setSize(640, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);


        // PANEL PRINCIPAL
        JPanel panelPrincipal = new JPanel(new BorderLayout(0, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));


        // PANEL SUPERIOR
        JPanel panelSuperior = new JPanel(new BorderLayout(0, 10));


        // SECCION 1: CONSULTAR DATOS
        JPanel panelConsultas = new JPanel(new GridLayout(1, 4, 10, 10));
        panelConsultas.setBorder(BorderFactory.createTitledBorder("1. Consultar datos"));


        btnPersonas = new JButton("Ver personas");
        btnTours = new JButton("Ver tours");
        btnReservas = new JButton("Ver reservas");
        btnRegistrar = new JButton("Registrar todos");


        panelConsultas.add(btnPersonas);
        panelConsultas.add(btnTours);
        panelConsultas.add(btnReservas);
        panelConsultas.add(btnRegistrar);


        // SECCION 2: BUSCAR Y FILTRAR
        JPanel panelBusqueda = new JPanel(new GridLayout(2, 3, 10, 10));
        panelBusqueda.setBorder(BorderFactory.createTitledBorder("2. Buscar persona y filtrar tours"));

        txtRutBuscar = new JTextField(10);
        txtFiltro = new JTextField(10);
        btnBuscar = new JButton("Buscar persona");
        btnFiltrar = new JButton("Filtrar tours");


        panelBusqueda.add(new JLabel("RUT (Ej: 12345678-5):"));
        panelBusqueda.add(txtRutBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(new JLabel("Precio máximo o nombre:"));
        panelBusqueda.add(txtFiltro);
        panelBusqueda.add(btnFiltrar);


        // SECCION 3: CREAR RESERVA
        JPanel panelReserva = new JPanel(new BorderLayout(0, 10));
        panelReserva.setBorder(BorderFactory.createTitledBorder("3. Crear reserva"));

        JPanel panelCampos = new JPanel(new GridLayout(3, 2, 10, 10));

        txtRutReserva = new JTextField(10);

        cmbTours = new JComboBox<>();
        cmbTours.setBackground(new Color(69,69,69));
        cmbTours.setForeground(Color.black);

        txtCantidad = new JTextField(10);
        btnReservar = new JButton("Reservar");

        panelCampos.add(new JLabel("RUT del cliente:"));
        panelCampos.add(txtRutReserva);
        panelCampos.add(new JLabel("Tour:"));
        panelCampos.add(cmbTours);
        panelCampos.add(new JLabel("Cantidad de personas:"));
        panelCampos.add(txtCantidad);


        panelReserva.add(panelCampos, BorderLayout.CENTER);
        panelReserva.add(btnReservar, BorderLayout.SOUTH);


        panelSuperior.add(panelConsultas, BorderLayout.NORTH);
        panelSuperior.add(panelBusqueda, BorderLayout.CENTER);
        panelSuperior.add(panelReserva, BorderLayout.SOUTH);


        // AREA DE TEXTO
        txtArea = new JTextArea();
        txtArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        txtArea.setEditable(false);
        txtArea.setLineWrap(true);
        JScrollPane scroll = new JScrollPane(txtArea);
        scroll.setBorder(BorderFactory.createTitledBorder("Resultados"));

        panelPrincipal.add(panelSuperior, BorderLayout.NORTH);
        panelPrincipal.add(scroll, BorderLayout.CENTER);


        // FUNCION DE LOS BOTONES
        btnPersonas.addActionListener(e -> {
            txtArea.setText("");
            gestor.listaPersonas();
        });

        btnTours.addActionListener(e -> {
            txtArea.setText("");
            gestor.listaTours();
        });

        btnReservas.addActionListener(e -> {
            txtArea.setText("");
            gestor.listaReservas();
        });

        btnRegistrar.addActionListener(e -> {
            txtArea.setText("");
            gestor.registrarTodos();
        });

        btnBuscar.addActionListener(e -> {
            buscarPersona();
        });

        btnFiltrar.addActionListener(e -> {
            filtrarTours();
        });

        btnReservar.addActionListener(e -> {
            reservar();
        });


        //SOUTS
        System.setOut(new PrintStream(new OutputStream() {
            @Override
            public void write (int b) {
                 txtArea.append(String.valueOf((char) b));
            }

            @Override
            public void write (byte[] b, int off, int len) {

                txtArea.append(new String(b, off, len, StandardCharsets.UTF_8));
                txtArea.setCaretPosition(0);
            }

        }, true, StandardCharsets.UTF_8));

        add(panelPrincipal);
    }

    /**
     * Llena la lista desplegable con los tours cargados
     */
    public void iniciar() {

        cmbTours.addItem("Seleccione un tour");

        for (Tour tour : gestor.filtrarTours(Integer.MAX_VALUE)) {
            cmbTours.addItem(tour.getCodigo() + " - " + tour.getNombre());
        }

        System.out.println("Bienvenido a Llanquihue Tour");

        setVisible(true);
    }

    // FUNCIONES
    // BUSCAR

    /**
     * Busca una persona por su rut y lo muestra en los resultados
     */
    public void buscarPersona() {

        if (txtRutBuscar.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el RUT que desea buscar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        txtArea.setText("");
        Persona persona = gestor.buscarPersona(txtRutBuscar.getText());

        if (persona == null) {
            txtArea.setText("No se encontro una persona con ese RUT");
        } else {
            persona.mostrarDatos();
        }
    }

    //FILTRAR TOURS

    /**
     * Filtra los tours segun nombre o precio maximo
     */
    public void filtrarTours() {

        String filtro = txtFiltro.getText().trim();

        if (filtro.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un precio maximo o parte del nombre del tour", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        ArrayList<Tour> resultado;

        try {
            resultado = gestor.filtrarTours(Integer.parseInt(filtro));
        } catch (NumberFormatException e) {
            resultado = gestor.filtrarTours(filtro);
        }

        txtArea.setText("");

        if (resultado.isEmpty()) {
            txtArea.setText("No hay tours que coincidan con el filtro");
            return;
        }

        for (Tour tour : resultado) {
            tour.mostrarDatos();
        }
    }

    // RESERVAR

    /**
     * Crea una reserva con el rut de la persona ya en el archivo de texto, tour seleccionado y cantidad de personas
     */
    public void reservar() {

        String rut = txtRutReserva.getText().trim();
        String cantidad = txtCantidad.getText().trim();

        if (rut.isEmpty() || cantidad.isEmpty() || cmbTours.getSelectedIndex() == 0) {

            JOptionPane.showMessageDialog(this, "Debe ingresar el RUT, seleccionar un tour e indicar la cantidad de personas", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {

            String codigo = cmbTours.getSelectedItem().toString().split(" ")[0];
            int personas = Integer.parseInt(cantidad);

            txtArea.setText("");
            Reserva reserva = gestor.crearReserva(rut, codigo, personas);

            if (reserva != null) {

                reserva.mostrarDatos();
                JOptionPane.showMessageDialog(this, "Reserva creada correctamente");
                txtRutReserva.setText("");
                txtCantidad.setText("");
                cmbTours.setSelectedIndex(0);
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(this, "La cantidad de personas debe ser un numero entero", "Error", JOptionPane.ERROR_MESSAGE);

        }
    }

}