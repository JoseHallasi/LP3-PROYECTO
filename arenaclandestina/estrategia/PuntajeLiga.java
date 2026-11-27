package arenaclandestina.estrategia;

import arenaclandestina.modelo.ResultadoParticipante;

public class PuntajeLiga implements EstrategiaPuntaje {
    @Override public String getClave() { return "LIGA"; }
    @Override public String getNombre() { return "Puntaje liga"; }
    @Override public double puntos(ResultadoParticipante resultado) {
        return switch (resultado) {
            case VICTORIA -> 3.0;
            case EMPATE -> 1.0;
            case DERROTA -> 0.0;
        };
    }
}
