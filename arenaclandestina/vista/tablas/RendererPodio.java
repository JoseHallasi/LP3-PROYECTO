package arenaclandestina.vista.tablas;

import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.Color;
import java.awt.Component;

public class RendererPodio extends DefaultTableCellRenderer {
    @Override
    public Component getTableCellRendererComponent(JTable tabla, Object valor,
        boolean seleccionado, boolean foco, int fila, int columna) {
        Component componente = super.getTableCellRendererComponent(
            tabla, valor, seleccionado, foco, fila, columna);
        if (!seleccionado) {
            componente.setBackground(switch (fila) {
                case 0 -> new Color(255, 215, 0);
                case 1 -> new Color(192, 192, 192);
                case 2 -> new Color(205, 127, 50);
                default -> Color.WHITE;
            });
        }
        return componente;
    }
}
