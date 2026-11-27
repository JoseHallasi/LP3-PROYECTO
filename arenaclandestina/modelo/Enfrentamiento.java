package arenaclandestina.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Enfrentamiento {
    private final Participante participanteA;
    private final Participante participanteB;
    private final int partidasRequeridas;
    private final boolean permiteEmpate;
    private final boolean esDesempate;
    private final List<Partida> partidas = new ArrayList<>();

    public Enfrentamiento(Participante participanteA, Participante participanteB,
                          int partidasRequeridas, boolean permiteEmpate, boolean esDesempate) {
        this.participanteA = participanteA;
        this.participanteB = participanteB;
        this.partidasRequeridas = partidasRequeridas;
        this.permiteEmpate = permiteEmpate;
        this.esDesempate = esDesempate;
    }

    public Participante getParticipanteA() {
        return participanteA;
    }

    public Participante getParticipanteB() {
        return participanteB;
    }

    public int getPartidasRequeridas() {
        return partidasRequeridas;
    }

    public boolean isPermiteEmpate() {
        return permiteEmpate;
    }

    public boolean isEsDesempate() {
        return esDesempate;
    }

    public List<Partida> getPartidas() {
        return Collections.unmodifiableList(partidas);
    }

    public void agregarPartida(Partida partida) {
        partidas.add(partida);
    }

    public void retirarPartida(Partida partida) {
        partidas.remove(partida);
    }

    public boolean estaCompleto() {
        if (partidas.size() < partidasRequeridas) {
            return false;
        }
        if (!permiteEmpate) {
            if (partidasRequeridas > 1) {
                double puntosA = puntosTableros(participanteA);
                double puntosB = puntosTableros(participanteB);
                return puntosA != puntosB;
            }
            return partidas.stream().anyMatch(p -> p.getResultado() != ResultadoPartida.TABLAS);
        }
        return true;
    }

    public ResultadoParticipante resultadoPara(Participante participante) {
        double puntos = puntosTableros(participante);
        double puntosRival = puntosTableros(
            participante == participanteA ? participanteB : participanteA);
        if (puntos > puntosRival) return ResultadoParticipante.VICTORIA;
        if (puntos < puntosRival) return ResultadoParticipante.DERROTA;
        return ResultadoParticipante.EMPATE;
    }

    public double puntosTableros(Participante participante) {
        double puntos = 0;
        for (Partida partida : partidas) {
            Jugador jugador = participante == participanteA
                ? partida.getJugadorA()
                : partida.getJugadorB();
            if (partida.getJugadorA() == jugador
                && partida.getResultado() == ResultadoPartida.GANA_A) {
                puntos++;
            } else if (partida.getJugadorB() == jugador
                && partida.getResultado() == ResultadoPartida.GANA_B) {
                puntos++;
            } else if (partida.getResultado() == ResultadoPartida.TABLAS
                && (partida.getJugadorA() == jugador || partida.getJugadorB() == jugador)) {
                puntos += 0.5;
            }
        }
        return puntos;
    }

    @Override
    public String toString() {
        return participanteA + " vs " + participanteB;
    }
}
