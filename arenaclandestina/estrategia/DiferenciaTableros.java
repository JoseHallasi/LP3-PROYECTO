package arenaclandestina.estrategia;

import arenaclandestina.modelo.Modalidad;
import arenaclandestina.modelo.Participante;
import arenaclandestina.modelo.fase.RoundRobin;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DiferenciaTableros implements CriterioDesempate {
    @Override public String getClave() { return "DIF_TABLEROS"; }
    @Override public String getNombre() { return "Diferencia de tableros"; }
    @Override public boolean aplicaA(Modalidad modalidad) { return modalidad == Modalidad.EQUIPOS; }

    @Override
    public List<List<Participante>> desempatar(List<Participante> empatados, RoundRobin liga) {
        List<Participante> ordenados = new ArrayList<>(empatados);
        ordenados.sort(Comparator.comparingDouble(liga::getDiferenciaTableros).reversed());
        List<List<Participante>> grupos = new ArrayList<>();
        grupos.add(ordenados);
        return grupos;
    }
}
