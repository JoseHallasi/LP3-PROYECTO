package arenaclandestina.modelo.fase;

import arenaclandestina.modelo.FormatoTorneo;
import arenaclandestina.modelo.Modalidad;
import arenaclandestina.modelo.Participante;
import java.util.List;

public final class FabricaFases {
    private FabricaFases() {
    }

    public static List<Fase> crearFases(FormatoTorneo formato,
                                        List<Participante> participantes,
                                        Modalidad modalidad) {
        return switch (formato) {
            case ROUND_ROBIN -> List.of(new RoundRobin(participantes,
                participantes.size() >= 4 ? 3 : 0, modalidad));
            case ELIMINACION_DIRECTA -> List.of(new EliminacionDirecta(participantes, modalidad));
            case MIXTO -> List.of(new RoundRobin(participantes, 4, modalidad));
        };
    }
}
