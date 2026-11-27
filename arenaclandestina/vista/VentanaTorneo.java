package arenaclandestina.vista;

import arenaclandestina.controlador.ControladorTorneo;
import arenaclandestina.controlador.GestorVentanas;
import arenaclandestina.modelo.*;
import arenaclandestina.observer.ObservadorTorneo;
import arenaclandestina.observer.TipoEvento;
import arenaclandestina.persistencia.TorneoDAO;
import arenaclandestina.vista.paneles.*;
import arenaclandestina.vista.tareas.DialogoProgreso;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.File;

public class VentanaTorneo extends JFrame
    implements VistaTorneo, ObservadorTorneo {
    private final Torneo torneo;
    private final ControladorTorneo controlador;
    private final VistaLiga vistaLiga = new VistaLiga();
    private final JComboBox<Enfrentamiento> comboEnfrentamientos =
        new JComboBox<>();
    private final JComboBox<Integer> comboTablero =
        new JComboBox<>(new Integer[]{1, 2, 3, 4, 5});
    private final JButton siguiente = new JButton("Siguiente");
    private final JButton finalizar = new JButton("Finalizar");
    private final JButton deshacer = new JButton("Deshacer");
    private final JButton rehacer = new JButton("Rehacer");
    private final Runnable alCerrar;
    private final int ranura;

    public VentanaTorneo(Torneo torneo, TorneoDAO dao,
                         GestorVentanas gestor, int ranura, Runnable alCerrar) {
        super("Torneo " + ranura);
        EstiloArena.configurarTema();
        this.torneo = torneo;
        this.alCerrar = alCerrar;
        this.ranura = ranura;
        this.controlador = new ControladorTorneo(
            torneo, dao, gestor, ranura, this);

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        getContentPane().setBackground(EstiloArena.FONDO);
        setJMenuBar(crearMenu());
        add(crearHerramientas(), BorderLayout.NORTH);
        add(crearContenido(), BorderLayout.CENTER);

        torneo.agregarObservador(this);
        torneo.agregarObservador(vistaLiga.getPanelClasificacion().getModelo());
        torneo.agregarObservador(vistaLiga.getPanelHistorial().getModelo());
        refrescar();

        addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosing(java.awt.event.WindowEvent evento) {
                cerrarConConfirmacion();
            }
        });
        setSize(900, 600);
        setMinimumSize(new java.awt.Dimension(720, 480));
        setLocationRelativeTo(null);
    }

    private JMenuBar crearMenu() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(EstiloArena.SUPERFICIE);
        menuBar.setBorder(BorderFactory.createMatteBorder(
            0, 0, 1, 0, EstiloArena.SUPERFICIE_CLARA));
        JMenu archivo = new JMenu("Archivo");
        JMenuItem guardar = new JMenuItem("Guardar torneo");
        guardar.setAccelerator(KeyStroke.getKeyStroke("control S"));
        guardar.addActionListener(evento -> controlador.guardar());
        JMenuItem exportar = new JMenuItem("Exportar resultados");
        exportar.setAccelerator(KeyStroke.getKeyStroke("control O"));
        exportar.addActionListener(evento -> controlador.exportar());
        JMenuItem eliminar = new JMenuItem("Eliminar torneo actual");
        eliminar.addActionListener(evento -> controlador.eliminar());
        archivo.add(guardar);
        archivo.add(exportar);
        archivo.add(eliminar);

        JMenu editar = new JMenu("Editar");
        JMenuItem accionDeshacer = new JMenuItem("Deshacer");
        accionDeshacer.setAccelerator(KeyStroke.getKeyStroke("control Z"));
        accionDeshacer.addActionListener(evento -> controlador.deshacer());
        JMenuItem accionRehacer = new JMenuItem("Rehacer");
        accionRehacer.setAccelerator(KeyStroke.getKeyStroke("control Y"));
        accionRehacer.addActionListener(evento -> controlador.rehacer());
        JMenuItem editarNombre = new JMenuItem("Editar nombres");
        editarNombre.addActionListener(evento -> editarNombre());
        editar.add(editarNombre);
        editar.add(accionDeshacer);
        editar.add(accionRehacer);

        menuBar.add(archivo);
        menuBar.add(editar);
        return menuBar;
    }

    private JToolBar crearHerramientas() {
        JToolBar herramienta = new JToolBar();
        herramienta.setFloatable(false);
        herramienta.setBackground(EstiloArena.SUPERFICIE);
        herramienta.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        EstiloArena.configurarBoton(deshacer, false);
        EstiloArena.configurarBoton(rehacer, false);
        EstiloArena.configurarBoton(siguiente, true);
        EstiloArena.configurarBoton(finalizar, false);
        deshacer.addActionListener(evento -> controlador.deshacer());
        rehacer.addActionListener(evento -> controlador.rehacer());
        siguiente.addActionListener(evento -> controlador.siguiente());
        finalizar.addActionListener(evento -> controlador.finalizar());
        herramienta.add(deshacer);
        herramienta.add(rehacer);
        herramienta.add(siguiente);
        herramienta.add(finalizar);
        return herramienta;
    }

    private JPanel crearContenido() {
        JPanel principal = new JPanel(new BorderLayout());
        principal.setBackground(EstiloArena.FONDO);
        principal.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JTabbedPane pestañas = new JTabbedPane();
        pestañas.addTab("Clasificación", vistaLiga.getPanelClasificacion());
        pestañas.addTab("Historial", vistaLiga.getPanelHistorial());
        principal.add(pestañas, BorderLayout.CENTER);

        JPanel registro = EstiloArena.panelTarjeta();
        registro.setLayout(new java.awt.GridLayout(2, 1, 8, 8));
        JPanel filaSuperior = new JPanel(new java.awt.FlowLayout(
            java.awt.FlowLayout.CENTER, 10, 4));
        filaSuperior.setOpaque(false);
        JPanel filaInferior = new JPanel(new java.awt.FlowLayout(
            java.awt.FlowLayout.CENTER, 10, 4));
        filaInferior.setOpaque(false);
        filaSuperior.add(EstiloArena.etiquetaSecundaria("Enfrentamiento"));
        filaSuperior.add(comboEnfrentamientos);
        if (torneo.getModalidad() == Modalidad.EQUIPOS) {
            filaSuperior.add(EstiloArena.etiquetaSecundaria("Tablero"));
            filaSuperior.add(comboTablero);
        }
        JButton victoriaA = new JButton("1-0");
        JButton tablas = new JButton("½-½");
        JButton victoriaB = new JButton("0-1");
        victoriaA.addActionListener(evento ->
            registrarSeleccionado(ResultadoPartida.GANA_A));
        tablas.addActionListener(evento ->
            registrarSeleccionado(ResultadoPartida.TABLAS));
        victoriaB.addActionListener(evento ->
            registrarSeleccionado(ResultadoPartida.GANA_B));
        EstiloArena.configurarBoton(victoriaA, true);
        EstiloArena.configurarBoton(tablas, false);
        EstiloArena.configurarBoton(victoriaB, false);
        filaInferior.add(victoriaA);
        filaInferior.add(tablas);
        filaInferior.add(victoriaB);
        registro.add(filaSuperior);
        registro.add(filaInferior);
        principal.add(registro, BorderLayout.SOUTH);
        return principal;
    }

    private void registrarSeleccionado(ResultadoPartida resultado) {
        Enfrentamiento enfrentamiento =
            (Enfrentamiento) comboEnfrentamientos.getSelectedItem();
        if (enfrentamiento == null) {
            mostrarError("Seleccione un enfrentamiento pendiente.");
            return;
        }
        int tablero = (Integer) comboTablero.getSelectedItem();
        controlador.registrarResultado(enfrentamiento, tablero, resultado);
    }

    private void editarNombre() {
        if (torneo.getParticipantes().isEmpty()) return;
        Participante participante = (Participante) JOptionPane.showInputDialog(
            this, "Seleccione participante", "Editar nombres",
            JOptionPane.PLAIN_MESSAGE, null,
            torneo.getParticipantes().toArray(), torneo.getParticipantes().get(0));
        if (participante == null) return;
        String nuevo = JOptionPane.showInputDialog(
            this, "Nuevo nombre:", participante.getNombre());
        if (nuevo != null) controlador.editarNombre(participante, nuevo);
    }

    private void cerrarConConfirmacion() {
        if (torneo.isModificado()) {
            int opcion = preguntarGuardarAlCerrar();
            if (opcion == JOptionPane.YES_OPTION) controlador.guardar();
            if (opcion == JOptionPane.CANCEL_OPTION
                || opcion == JOptionPane.CLOSED_OPTION) return;
        }
        torneo.quitarObservador(this);
        torneo.quitarObservador(vistaLiga.getPanelClasificacion().getModelo());
        torneo.quitarObservador(vistaLiga.getPanelHistorial().getModelo());
        controlador.cerrarVentana();
        dispose();
        if (alCerrar != null) alCerrar.run();
    }

    private void refrescar() {
        SwingUtilities.invokeLater(() -> {
            setTitle("Torneo " + ranura
                + (torneo.isModificado() ? "*" : ""));
            comboEnfrentamientos.removeAllItems();
            for (Enfrentamiento enfrentamiento : torneo.getFase().getPendientes()) {
                comboEnfrentamientos.addItem(enfrentamiento);
            }
            deshacer.setEnabled(torneo.puedeDeshacer());
            rehacer.setEnabled(torneo.puedeRehacer());
            siguiente.setEnabled(torneo.puedeAvanzar());
            finalizar.setEnabled(torneo.puedeFinalizar());
        });
    }

    @Override
    public void torneoCambio(TorneoLectura torneoLectura, TipoEvento tipo) {
        refrescar();
    }

    @Override public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje,
            "ARENA CLANDESTINA", JOptionPane.ERROR_MESSAGE);
    }

    @Override
    public int preguntarGuardarAlCerrar() {
        return JOptionPane.showConfirmDialog(this,
            "Desea guardar los cambios antes de cerrar?",
            "Cerrar torneo",
            JOptionPane.YES_NO_CANCEL_OPTION);
    }

    @Override
    public boolean confirmarEliminar() {
        return JOptionPane.showConfirmDialog(this,
            "Esta seguro de eliminar este torneo? Se borrara permanentemente "
                + "de la sesion y de la base de datos.",
            "Eliminar torneo",
            JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    @Override
    public File elegirArchivoExportacion() {
        JFileChooser chooser = new JFileChooser();
        chooser.setAcceptAllFileFilterUsed(false);
        chooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Texto (*.txt)", "txt"));
        chooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "CSV (*.csv)", "csv"));
        return chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION
            ? chooser.getSelectedFile() : null;
    }

    @Override
    public DialogoProgreso mostrarProgreso(String titulo) {
        DialogoProgreso dialogo = new DialogoProgreso();
        dialogo.setTitle(titulo);
        dialogo.setLocationRelativeTo(this);
        return dialogo;
    }

    @Override
    public void cerrar() {
        cerrarConConfirmacion();
    }
}
