package arenaclandestina.vista;

import arenaclandestina.controlador.ControladorCreacion;
import arenaclandestina.controlador.ControladorInicio;
import arenaclandestina.controlador.GestorVentanas;
import arenaclandestina.persistencia.TorneoDAO;
import arenaclandestina.persistencia.TorneoDAOSqlite;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

public class PantallaInicio extends JFrame {
    private final JButton btnCrear = new JButton("Crear nuevo torneo");
    private final JButton btnAbrir = new JButton("Abrir torneo existente");
    private final GestorVentanas gestor = new GestorVentanas();
    private final TorneoDAO dao = new TorneoDAOSqlite();
    private final ControladorInicio controlador;

    public PantallaInicio() {
        super("ARENA CLANDESTINA");
        EstiloArena.configurarTema();
        ControladorCreacion creacion = new ControladorCreacion();
        controlador = new ControladorInicio(this, dao, gestor, creacion);

        btnCrear.addActionListener(evento -> controlador.nuevoTorneo());
        btnAbrir.addActionListener(evento -> controlador.abrirTorneo());

        EstiloArena.configurarBoton(btnCrear, true);
        EstiloArena.configurarBoton(btnAbrir, false);

        JPanel raiz = new JPanel(new BorderLayout());
        raiz.setBackground(EstiloArena.FONDO);

        JPanel encabezado = new JPanel(new java.awt.GridLayout(2, 1, 0, 4));
        encabezado.setOpaque(false);
        JLabel titulo = EstiloArena.etiquetaTitulo("ARENA CLANDESTINA");
        titulo.setHorizontalAlignment(SwingConstants.CENTER);
        JLabel subtitulo = EstiloArena.etiquetaSecundaria(
            "Gestor profesional de torneos de ajedrez");
        subtitulo.setHorizontalAlignment(SwingConstants.CENTER);
        encabezado.add(titulo);
        encabezado.add(subtitulo);

        JPanel tarjeta = EstiloArena.panelTarjeta();
        tarjeta.setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.gridy = 0;
        c.insets = new Insets(12, 12, 12, 12);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.weightx = 1;
        c.anchor = GridBagConstraints.CENTER;
        tarjeta.add(btnCrear, c);
        c.gridy = 1;
        tarjeta.add(btnAbrir, c);

        raiz.add(encabezado, BorderLayout.NORTH);
        raiz.add(tarjeta, BorderLayout.CENTER);
        raiz.setBorder(javax.swing.BorderFactory.createEmptyBorder(28, 44, 28, 44));
        setContentPane(raiz);

        JPanel botones = new JPanel(new java.awt.FlowLayout());
        botones.add(btnCrear);
        botones.add(btnAbrir);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(520, 360));
        setSize(620, 420);
        setLocationRelativeTo(null);
    }

    public void mostrar() {
        setVisible(true);
    }

    public GestorVentanas getGestor() {
        return gestor;
    }

    public TorneoDAO getDao() {
        return dao;
    }
}
