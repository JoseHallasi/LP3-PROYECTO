package arenaclandestina.estrategia;

import arenaclandestina.modelo.FilaClasificacion;
import arenaclandestina.modelo.Torneo;
import java.util.StringJoiner;

public class ExportadorCsv implements EstrategiaExportacion {
    @Override public String getNombre() { return "CSV"; }
    @Override public String getExtension() { return "csv"; }
    @Override public String formatear(Torneo torneo) {
        StringJoiner salida = new StringJoiner(System.lineSeparator());
        salida.add("posicion,nombre,puntos,jugadas,victorias,empates,derrotas");
        for (FilaClasificacion fila : torneo.getTabla()) {
            salida.add(fila.getPosicion() + "," + fila.getParticipante().getNombre()
                + "," + fila.getPuntos() + "," + fila.getJugadas() + ","
                + fila.getVictorias() + "," + fila.getEmpates() + "," + fila.getDerrotas());
        }
        return salida.toString();
    }
}
