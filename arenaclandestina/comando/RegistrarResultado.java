package arenaclandestina.comando;

import arenaclandestina.modelo.Enfrentamiento;
import arenaclandestina.modelo.Partida;
import arenaclandestina.modelo.Torneo;

public class RegistrarResultado implements Comando {
    private final Torneo torneo;
    private final Enfrentamiento enfrentamiento;
    private final Partida partida;

    public RegistrarResultado(Torneo torneo, Enfrentamiento enfrentamiento, Partida partida) {
        this.torneo = torneo;
        this.enfrentamiento = enfrentamiento;
        this.partida = partida;
    }

    @Override public void ejecutar() {
        torneo.registrarPartida(enfrentamiento, partida);
    }

    @Override public void deshacer() {
        torneo.retirarPartida(enfrentamiento, partida);
    }

    @Override public String getDescripcion() {
        return "Registrar resultado";
    }
}
