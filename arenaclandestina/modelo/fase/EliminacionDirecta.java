package arenaclandestina.modelo.fase;

import arenaclandestina.modelo.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EliminacionDirecta implements Fase {
    private final List<Ronda> rondas = new ArrayList<>();
    private final Modalidad modalidad;

    public EliminacionDirecta(List<Participante> participantes, Modalidad modalidad) {
        this.modalidad = modalidad;
        List<Participante> sembrados = new ArrayList<>(participantes);
        Collections.shuffle(sembrados);
        construirRondas(sembrados);
    }

    private void construirRondas(List<Participante> participantes) {
        int cantidad = participantes.size();
        int numeroRonda = 1;
        while (cantidad > 1) {
            Ronda ronda = new Ronda(nombreRonda(cantidad));
            for (int i = 0; i < cantidad; i += 2) {
                Participante a = participantes.get(i);
                Participante b = participantes.get(i + 1);
                int requeridas = modalidad == Modalidad.EQUIPOS
                    ? ((Equipo) a).getIntegrantes().size()
                    : 1;
                Enfrentamiento enfrentamiento = new Enfrentamiento(
                    a, b, requeridas, false, false);
                ronda.agregarLlave(new Llave(a, b, enfrentamiento));
            }
            rondas.add(ronda);
            cantidad /= 2;
            numeroRonda++;
        }
    }

    private String nombreRonda(int participantes) {
        return switch (participantes) {
            case 16 -> "Octavos";
            case 8 -> "Cuartos";
            case 4 -> "Semifinal";
            default -> "Final";
        };
    }

    public List<Ronda> getRondas() {
        return Collections.unmodifiableList(rondas);
    }

    @Override
    public List<Enfrentamiento> getEnfrentamientos() {
        List<Enfrentamiento> enfrentamientos = new ArrayList<>();
        for (Ronda ronda : rondas) {
            for (Llave llave : ronda.getLlaves()) {
                enfrentamientos.add(llave.getEnfrentamiento());
            }
        }
        return enfrentamientos;
    }

    @Override
    public List<Enfrentamiento> getPendientes() {
        return getEnfrentamientos().stream()
            .filter(e -> !e.estaCompleto())
            .toList();
    }

    @Override
    public void registrarPartida(Enfrentamiento enfrentamiento, Partida partida) {
        enfrentamiento.agregarPartida(partida);
    }

    @Override
    public void retirarPartida(Enfrentamiento enfrentamiento, Partida partida) {
        enfrentamiento.retirarPartida(partida);
    }

    @Override
    public boolean estaCompleta() {
        Ronda finalRonda = rondas.get(rondas.size() - 1);
        return finalRonda.getLlaves().stream()
            .allMatch(llave -> llave.getGanador() != null);
    }

    public Participante getCampeon() {
        Ronda finalRonda = rondas.get(rondas.size() - 1);
        Llave finalLlave = finalRonda.getLlaves().get(0);
        return finalLlave.getGanador();
    }

    @Override public TipoFase getTipo() { return TipoFase.ELIMINATORIA; }
}
