package arenaclandestina.observer;

import arenaclandestina.modelo.TorneoLectura;

public interface ObservadorTorneo {
    void torneoCambio(TorneoLectura torneo, TipoEvento tipo);
}
