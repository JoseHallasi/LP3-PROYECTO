package arenaclandestina.vista.tablas;

import arenaclandestina.modelo.FilaClasificacion;
import arenaclandestina.modelo.TorneoLectura;
import arenaclandestina.observer.ObservadorTorneo;
import arenaclandestina.observer.TipoEvento;

import javax.swing.table.AbstractTableModel;
import javax.swing.table.TableColumn;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class ModeloTablaClasificacion extends AbstractTableModel implements ObservadorTorneo {
    private final String[] columnas =
        {"Pos.", "Participante", "Puntos", "PJ", "PG", "PE", "PP", "S-B"};
    private List<FilaClasificacion> filas = new ArrayList<>();

    @Override
    public int getRowCount() { return filas.size(); }

    @Override
    public int getColumnCount() { return columnas.length; }

    @Override
    public String getColumnName(int columna) { return columnas[columna]; }

    @Override
    public Object getValueAt(int fila, int columna) {
        FilaClasificacion registro = filas.get(fila);
        return switch (columna) {
            case 0 -> registro.getPosicion();
            case 1 -> registro.getParticipante().getNombre();
            case 2 -> registro.getPuntos();
            case 3 -> registro.getJugadas();
            case 4 -> registro.getVictorias();
            case 5 -> registro.getEmpates();
            case 6 -> registro.getDerrotas();
            case 7 -> registro.getSonnebornBerger();
            default -> "";
        };
    }

    @Override
    public void torneoCambio(TorneoLectura torneo, TipoEvento tipo) {
        filas = new ArrayList<>(torneo.getTabla());
        fireTableDataChanged();
    }
}
