package arenaclandestina.modelo.fase;

import arenaclandestina.modelo.ConfiguracionTorneo;
import arenaclandestina.modelo.Torneo;

public final class FabricaTorneo {
    private FabricaTorneo() {
    }

    public static Torneo crear(ConfiguracionTorneo configuracion) {
        return new Torneo(configuracion);
    }
}
