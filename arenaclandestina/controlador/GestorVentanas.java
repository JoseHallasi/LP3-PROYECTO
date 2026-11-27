package arenaclandestina.controlador;

import java.util.HashMap;
import java.util.Map;

public class GestorVentanas {
    public static final int LIMITE_VENTANAS = 10;
    private final boolean[] ranurasOcupadas = new boolean[LIMITE_VENTANAS];
    private final Map<Integer, Integer> torneosAbiertos = new HashMap<>();

    public int reservarRanura(Integer idTorneo) throws Exception {
        for (int i = 0; i < ranurasOcupadas.length; i++) {
            if (!ranurasOcupadas[i]) {
                ranurasOcupadas[i] = true;
                if (idTorneo != null) torneosAbiertos.put(i + 1, idTorneo);
                return i + 1;
            }
        }
        throw new Exception("Limite maximo de torneos concurrentes alcanzado (10/10). "
            + "Cierre al menos uno para abrir otro.");
    }

    public void registrarId(int ranura, int id) {
        torneosAbiertos.put(ranura, id);
    }

    public void liberarRanura(int ranura) {
        ranurasOcupadas[ranura - 1] = false;
        torneosAbiertos.remove(ranura);
    }

    public boolean yaEstaAbierto(int id) {
        return torneosAbiertos.containsValue(id);
    }

    public int getAbiertas() {
        return torneosAbiertos.size();
    }
}
