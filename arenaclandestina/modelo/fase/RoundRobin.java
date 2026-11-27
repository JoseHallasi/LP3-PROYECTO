package arenaclandestina.modelo.fase;

import arenaclandestina.estrategia.CriterioDesempate;
import arenaclandestina.estrategia.EstrategiaPuntaje;
import arenaclandestina.modelo.*;
import java.util.*;

public class RoundRobin implements Fase {
    private final List<Participante> participantes;
    private final List<Enfrentamiento> enfrentamientos = new ArrayList<>();
    private final List<Enfrentamiento> desempates = new ArrayList<>();
    private final int puestosClave;

    public RoundRobin(List<Participante> participantes, int puestosClave, Modalidad modalidad) {
        this.participantes = new ArrayList<>(participantes);
        this.puestosClave = puestosClave;

        Collections.shuffle(this.participantes);
        for (int i = 0; i < this.participantes.size(); i++) {
            for (int j = i + 1; j < this.participantes.size(); j++) {
                int requeridas = modalidad == Modalidad.EQUIPOS
                    ? Math.max(((Equipo) this.participantes.get(i)).getIntegrantes().size(),
                               ((Equipo) this.participantes.get(j)).getIntegrantes().size())
                    : 1;
                enfrentamientos.add(new Enfrentamiento(
                    this.participantes.get(i), this.participantes.get(j),
                    requeridas, true, false));
            }
        }
    }

    public List<Participante> getParticipantes() {
        return Collections.unmodifiableList(participantes);
    }

    public int getPuestosClave() {
        return puestosClave;
    }

    @Override public List<Enfrentamiento> getEnfrentamientos() {
        List<Enfrentamiento> todas = new ArrayList<>(enfrentamientos);
        todas.addAll(desempates);
        return Collections.unmodifiableList(todas);
    }

    @Override public List<Enfrentamiento> getPendientes() {
        return enfrentamientos.stream().filter(e -> !e.estaCompleto()).toList();
    }

    @Override
    public void registrarPartida(Enfrentamiento enfrentamiento, Partida partida) {
        if (!enfrentamientos.contains(enfrentamiento) && !desempates.contains(enfrentamiento)) {
            throw new IllegalArgumentException("El enfrentamiento no pertenece a esta fase.");
        }
        enfrentamiento.agregarPartida(partida);
    }

    @Override
    public void retirarPartida(Enfrentamiento enfrentamiento, Partida partida) {
        enfrentamiento.retirarPartida(partida);
    }

    @Override
    public boolean estaCompleta() {
        return enfrentamientos.stream().allMatch(Enfrentamiento::estaCompleto);
    }

    @Override public TipoFase getTipo() { return TipoFase.LIGA; }

    public List<FilaClasificacion> calcularTabla(EstrategiaPuntaje puntaje,
                                                 CriterioDesempate criterio) {
        Map<Participante, FilaClasificacion> filas = new LinkedHashMap<>();
        for (Participante participante : participantes) {
            filas.put(participante, new FilaClasificacion(participante));
        }

        for (Enfrentamiento enfrentamiento : enfrentamientos) {
            for (Participante participante : List.of(
                enfrentamiento.getParticipanteA(), enfrentamiento.getParticipanteB())) {
                FilaClasificacion fila = filas.get(participante);
                if (enfrentamiento.estaCompleto()) {
                    ResultadoParticipante resultado = enfrentamiento.resultadoPara(participante);
                    fila.setJugadas(fila.getJugadas() + 1);
                    fila.setPuntos(fila.getPuntos() + puntaje.puntos(resultado));
                    switch (resultado) {
                        case VICTORIA -> fila.setVictorias(fila.getVictorias() + 1);
                        case EMPATE -> fila.setEmpates(fila.getEmpates() + 1);
                        case DERROTA -> fila.setDerrotas(fila.getDerrotas() + 1);
                    }
                }
            }
        }

        for (FilaClasificacion fila : filas.values()) {
            fila.setSonnebornBerger(getSonnebornBerger(fila.getParticipante()));
        }

        List<FilaClasificacion> resultado = new ArrayList<>(filas.values());
        resultado.sort(Comparator
            .comparingDouble(FilaClasificacion::getPuntos).reversed()
            .thenComparing(FilaClasificacion::getSonnebornBerger, Comparator.reverseOrder()));

        int posicion = 1;
        for (FilaClasificacion fila : resultado) {
            fila.setPosicion(posicion++);
        }
        return resultado;
    }

    public double getSonnebornBerger(Participante participante) {
        double total = 0;
        for (Enfrentamiento e : enfrentamientos) {
            if (!e.estaCompleto()) continue;
            Participante rival = null;
            if (e.getParticipanteA() == participante) rival = e.getParticipanteB();
            if (e.getParticipanteB() == participante) rival = e.getParticipanteA();
            if (rival != null) {
                ResultadoParticipante resultado = e.resultadoPara(participante);
                double puntosRival = 0;
                for (Enfrentamiento rivalEncuentro : enfrentamientos) {
                    if (rivalEncuentro.estaCompleto()
                        && (rivalEncuentro.getParticipanteA() == rival
                            || rivalEncuentro.getParticipanteB() == rival)) {
                        puntosRival += rivalEncuentro.resultadoPara(rival) == ResultadoParticipante.VICTORIA ? 1 : 0.5;
                    }
                }
                if (resultado == ResultadoParticipante.VICTORIA) total += puntosRival;
                if (resultado == ResultadoParticipante.EMPATE) total += puntosRival / 2.0;
            }
        }
        return total;
    }

    public double getDiferenciaTableros(Participante participante) {
        double diferencia = 0;
        for (Enfrentamiento e : enfrentamientos) {
            if (e.getParticipanteA() == participante) {
                diferencia += e.puntosTableros(participante)
                    - e.puntosTableros(e.getParticipanteB());
            } else if (e.getParticipanteB() == participante) {
                diferencia += e.puntosTableros(participante)
                    - e.puntosTableros(e.getParticipanteA());
            }
        }
        return diferencia;
    }

    public void agregarDesempate(Enfrentamiento enfrentamiento) {
        desempates.add(enfrentamiento);
    }
}
