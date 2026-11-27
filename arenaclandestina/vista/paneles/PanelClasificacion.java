package arenaclandestina.vista.paneles;

import arenaclandestina.vista.tablas.ModeloTablaClasificacion;
import arenaclandestina.vista.tablas.RendererPodio;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

public class PanelClasificacion extends JPanel {
    private final JTable tabla;
    private final ModeloTablaClasificacion modelo;
    private final RendererPodio renderer = new RendererPodio();

    public PanelClasificacion() {
        super(new BorderLayout());
        modelo = new ModeloTablaClasificacion();
        tabla = new JTable(modelo);
        tabla.setDefaultRenderer(Object.class, renderer);
        tabla.setRowHeight(28);
        tabla.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        tabla.getTableHeader().setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        tabla.setFillsViewportHeight(true);
        tabla.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabla.setPreferredScrollableViewportSize(new Dimension(640, 300));
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public ModeloTablaClasificacion getModelo() {
        return modelo;
    }

    public void configurarTabla() {
        tabla.setRowHeight(24);
    }
}
