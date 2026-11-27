package arenaclandestina.vista.tablas;

import arenaclandestina.modelo.Partida;
import arenaclandestina.modelo.TorneoLectura;
import arenaclandestina.observer.ObservadorTorneo;
import arenaclandestina.observer.TipoEvento;

import javax.swing.table.AbstractTableModel;
import java.util.ArrayList;
import java.util.List;

public class ModeloTablaHistorial extends AbstractTableModel implements ObservadorTorneo {
    private final String[] columnas = {"Orden", "Jugador A", "Resultado", "Jugador B", "Tipo"};
    private List<Partida> partidas = new ArrayList<>();

    @Override public int getRowCount() { return partidas.size(); }
    @Override public int getColumnCount() { return columnas.length; }
    @Override public String getColumnName(int columna) { return columnas[columna]; }

    @Override
    public Object getValueAt(int fila, int columna) {
        Partida partida = partidas.get(fila);
        return switch (columna) {
            case 0 -> partida.getOrden();
            case 1 -> partida.getJugadorA() == null ? "" : partida.getJugadorA().getNombre();
            case 2 -> partida.getResultado();
            case 3 -> partida.getJugadorB() == null ? "" : partida.getJugadorB().getNombre();
            case 4 -> partida.getTipo();
            default -> "";
        };
    }

    @Override
    public void torneoCambio(TorneoLectura torneo, TipoEvento tipo) {
        partidas = new ArrayList<>(torneo.getHistorial());
        fireTableDataChanged();
    }
}
