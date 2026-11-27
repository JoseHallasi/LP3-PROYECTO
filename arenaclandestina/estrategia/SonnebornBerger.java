package arenaclandestina.estrategia;

import arenaclandestina.modelo.Modalidad;
import arenaclandestina.modelo.Participante;
import arenaclandestina.modelo.fase.RoundRobin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SonnebornBerger implements CriterioDesempate {
    @Override public String getClave() { return "SONNEBORN"; }
    @Override public String getNombre() { return "Sonneborn-Berger"; }
    @Override public boolean aplicaA(Modalidad modalidad) { return true; }

    @Override
    public List<List<Participante>> desempatar(List<Participante> empatados, RoundRobin liga) {
        List<Participante> ordenados = new ArrayList<>(empatados);
        ordenados.sort(Comparator.comparingDouble(liga::getSonnebornBerger).reversed());
        List<List<Participante>> grupos = new ArrayList<>();
        grupos.add(ordenados);
        return grupos;
    }
}
