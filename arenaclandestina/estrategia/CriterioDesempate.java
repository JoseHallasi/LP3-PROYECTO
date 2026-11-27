package arenaclandestina.estrategia;

import arenaclandestina.modelo.Modalidad;
import arenaclandestina.modelo.Participante;
import arenaclandestina.modelo.fase.RoundRobin;
import java.util.List;

public interface CriterioDesempate {
    String getClave();
    String getNombre();
    boolean aplicaA(Modalidad modalidad);
    List<List<Participante>> desempatar(List<Participante> empatados, RoundRobin liga);
}
