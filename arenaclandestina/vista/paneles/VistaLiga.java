package arenaclandestina.vista.paneles;

import javax.swing.JPanel;
import java.awt.BorderLayout;

public class VistaLiga extends JPanel {
    private final PanelClasificacion panelClasificacion = new PanelClasificacion();
    private final PanelHistorial panelHistorial = new PanelHistorial();

    public VistaLiga() {
        super(new BorderLayout());
        add(panelClasificacion, BorderLayout.CENTER);
        add(panelHistorial, BorderLayout.SOUTH);
    }

    public PanelClasificacion getPanelClasificacion() { return panelClasificacion; }
    public PanelHistorial getPanelHistorial() { return panelHistorial; }
}
