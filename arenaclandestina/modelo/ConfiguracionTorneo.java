package arenaclandestina.modelo;

import arenaclandestina.estrategia.CriterioDesempate;
import arenaclandestina.estrategia.EstrategiaPuntaje;

import java.util.List;

public record ConfiguracionTorneo(
    String nombre,
    Modalidad modalidad,
    FormatoTorneo formato,
    int integrantesPorEquipo,
    EstrategiaPuntaje estrategiaPuntaje,
    CriterioDesempate criterioDesempate,
    List<Participante> participantes
) {
}
