package arenaclandestina.estrategia;

import arenaclandestina.modelo.Torneo;

public interface EstrategiaExportacion {
    String getNombre();
    String getExtension();
    String formatear(Torneo torneo);
}
