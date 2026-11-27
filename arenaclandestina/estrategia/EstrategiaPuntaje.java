package arenaclandestina.estrategia;

import arenaclandestina.modelo.ResultadoParticipante;

public interface EstrategiaPuntaje {
    String getClave();
    String getNombre();
    double puntos(ResultadoParticipante resultado);
}
