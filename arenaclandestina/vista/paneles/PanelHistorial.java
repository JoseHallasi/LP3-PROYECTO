package arenaclandestina.vista.paneles;

import arenaclandestina.vista.tablas.ModeloTablaHistorial;

import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.JScrollPane;
import java.awt.BorderLayout;
import java.awt.Dimension;

public class PanelHistorial extends JPanel {
    private final ModeloTablaHistorial modelo = new ModeloTablaHistorial();
    private final JTable tabla = new JTable(modelo);

    public PanelHistorial() {
        super(new BorderLayout());
        tabla.setRowHeight(24);
        tabla.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 13));
        tabla.getTableHeader().setFont(
            new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 13));
        tabla.setFillsViewportHeight(true);
        tabla.setPreferredScrollableViewportSize(new Dimension(640, 180));
        add(new JScrollPane(tabla), BorderLayout.CENTER);
    }

    public ModeloTablaHistorial getModelo() {
        return modelo;
    }

    public void configurarTabla() {
        tabla.setRowHeight(22);
    }
}
