package arenaclandestina.estrategia;

import arenaclandestina.modelo.ResultadoParticipante;

public class PuntajeClasico implements EstrategiaPuntaje {
    @Override public String getClave() { return "CLASICO"; }
    @Override public String getNombre() { return "Puntaje clásico"; }
    @Override public double puntos(ResultadoParticipante resultado) {
        return switch (resultado) {
            case VICTORIA -> 1.0;
            case EMPATE -> 0.5;
            case DERROTA -> 0.0;
        };
    }
}
