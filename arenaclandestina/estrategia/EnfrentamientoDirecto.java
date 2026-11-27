package arenaclandestina.estrategia;

import arenaclandestina.modelo.Modalidad;
import arenaclandestina.modelo.Participante;
import arenaclandestina.modelo.fase.RoundRobin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EnfrentamientoDirecto implements CriterioDesempate {
    @Override public String getClave() { return "DIRECTO"; }
    @Override public String getNombre() { return "Enfrentamiento directo"; }
    @Override public boolean aplicaA(Modalidad modalidad) { return modalidad == Modalidad.INDIVIDUAL; }

    @Override
    public List<List<Participante>> desempatar(List<Participante> empatados, RoundRobin liga) {
        List<Participante> ordenados = new ArrayList<>(empatados);
        ordenados.sort(Comparator.comparing(Participante::getNombre));
        List<List<Participante>> grupos = new ArrayList<>();
        grupos.add(ordenados);
        return grupos;
    }
}
