package arenaclandestina.vista.dialogos;

import arenaclandestina.estrategia.CatalogoEstrategias;
import arenaclandestina.modelo.*;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.Dimension;
import java.awt.Font;
import arenaclandestina.vista.EstiloArena;
import java.util.ArrayList;
import java.util.List;

public class FormularioCreacion extends JDialog {
    private final JTextField txtNombre = new JTextField();
    private final JComboBox<Modalidad> comboModalidad =
        new JComboBox<>(Modalidad.values());
    private final JComboBox<FormatoTorneo> comboFormato =
        new JComboBox<>(FormatoTorneo.values());
    private final JSpinner spinnerK = new JSpinner(
        new SpinnerNumberModel(2, 2, 5, 1));
    private final JTextArea participantes = new JTextArea(10, 28);
    private boolean aceptado;

    public FormularioCreacion(JFrame owner) {
        super(owner, "Crear nuevo torneo", true);
        EstiloArena.configurarTema();
        getContentPane().setBackground(EstiloArena.FONDO);

        JPanel campos = EstiloArena.panelTarjeta();
        campos.setLayout(new java.awt.GridBagLayout());
        java.awt.GridBagConstraints c = new java.awt.GridBagConstraints();
        c.insets = new java.awt.Insets(7, 7, 7, 7);
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.weightx = 1;

        JLabel titulo = EstiloArena.etiquetaTitulo("Nuevo torneo");
        c.gridx = 0;
        c.gridy = 0;
        c.gridwidth = 2;
        campos.add(titulo, c);
        c.gridwidth = 1;

        agregarCampo(campos, c, 1, "Nombre del torneo", txtNombre);
        agregarCampo(campos, c, 2, "Modalidad", comboModalidad);
        agregarCampo(campos, c, 3, "Formato", comboFormato);
        agregarCampo(campos, c, 4, "Integrantes por equipo", spinnerK);

        c.gridx = 0;
        c.gridy = 5;
        c.anchor = java.awt.GridBagConstraints.NORTHWEST;
        campos.add(EstiloArena.etiquetaSecundaria("Participantes (uno por línea)"), c);
        c.gridx = 1;
        c.weighty = 1;
        c.fill = java.awt.GridBagConstraints.BOTH;
        participantes.setBorder(EstiloArena.bordeCampo());
        participantes.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        campos.add(new JScrollPane(participantes), c);

        JButton aceptar = new JButton("Crear torneo");
        JButton cancelar = new JButton("Cancelar");
        EstiloArena.configurarBoton(aceptar, true);
        EstiloArena.configurarBoton(cancelar, false);
        aceptar.addActionListener(evento -> {
            aceptado = true;
            dispose();
        });
        cancelar.addActionListener(evento -> dispose());

        JPanel botones = new JPanel();
        botones.setOpaque(false);
        botones.add(aceptar);
        botones.add(cancelar);
        setLayout(new BorderLayout());
        add(campos, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        setMinimumSize(new Dimension(520, 520));
        pack();
        setLocationRelativeTo(owner);
    }

    private void agregarCampo(JPanel panel,
                              java.awt.GridBagConstraints c,
                              int fila,
                              String texto,
                              java.awt.Component campo) {
        c.gridx = 0;
        c.gridy = fila;
        c.weighty = 0;
        c.fill = java.awt.GridBagConstraints.HORIZONTAL;
        c.anchor = java.awt.GridBagConstraints.WEST;
        panel.add(EstiloArena.etiquetaSecundaria(texto), c);
        c.gridx = 1;
        campo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        panel.add(campo, c);
    }

    public ConfiguracionTorneo obtenerConfiguracion() {
        if (!aceptado) return null;
        if (txtNombre.getText().isBlank()) {
            throw new IllegalArgumentException("El nombre del torneo no puede estar vacío.");
        }
        Modalidad modalidad = (Modalidad) comboModalidad.getSelectedItem();
        FormatoTorneo formato = (FormatoTorneo) comboFormato.getSelectedItem();
        int k = (Integer) spinnerK.getValue();
        List<Participante> lista = new ArrayList<>();
        for (String linea : participantes.getText().split("\\R")) {
            String nombre = linea.trim();
            if (!nombre.isEmpty()) {
                if (modalidad == Modalidad.EQUIPOS) {
                    Equipo equipo = new Equipo(nombre);
                    for (int tablero = 1; tablero <= k; tablero++) {
                        equipo.agregarIntegrante(new Jugador(
                            nombre + " - Tablero " + tablero, 1000, tablero));
                    }
                    lista.add(equipo);
                } else {
                    lista.add(new Jugador(nombre, 1000, lista.size() + 1));
                }
            }
        }
        if (lista.size() < 4 || (lista.size() & 1) != 0) {
            throw new IllegalArgumentException(
                "Debe ingresar al menos 4 participantes y un total par.");
        }
        if (formato == FormatoTorneo.ELIMINACION_DIRECTA
            && lista.size() != 4 && lista.size() != 8 && lista.size() != 16) {
            throw new IllegalArgumentException(
                "La eliminación directa requiere 4, 8 o 16 participantes.");
        }
        if (formato == FormatoTorneo.MIXTO
            && (lista.size() < 6 || lista.size() > 20)) {
            throw new IllegalArgumentException(
                "El formato mixto requiere entre 6 y 20 participantes.");
        }
        if (modalidad == Modalidad.EQUIPOS) {
            if (k < 2 || k > 5) {
                throw new IllegalArgumentException(
                    "K debe estar entre 2 y 5.");
            }
            if (lista.size() < 2) {
                throw new IllegalArgumentException(
                    "Debe ingresar al menos dos equipos.");
            }
        }
        return new ConfiguracionTorneo(
            txtNombre.getText().trim(),
            modalidad,
            formato,
            modalidad == Modalidad.EQUIPOS ? k : 1,
            CatalogoEstrategias.puntajes().get(0),
            CatalogoEstrategias.criterios(modalidad).get(0),
            lista);
    }
}
