package arenaclandestina.estrategia;

import arenaclandestina.modelo.FilaClasificacion;
import arenaclandestina.modelo.Torneo;
import java.util.StringJoiner;

public class ExportadorTxt implements EstrategiaExportacion {
    @Override public String getNombre() { return "Texto plano"; }
    @Override public String getExtension() { return "txt"; }
    @Override public String formatear(Torneo torneo) {
        StringJoiner salida = new StringJoiner(System.lineSeparator());
        salida.add("ARENA CLANDESTINA");
        salida.add("Torneo: " + torneo.getNombre());
        salida.add("Clasificación:");
        for (FilaClasificacion fila : torneo.getTabla()) {
            salida.add(fila.getPosicion() + ". " + fila.getParticipante().getNombre()
                + " - " + fila.getPuntos() + " puntos");
        }
        return salida.toString();
    }
}
