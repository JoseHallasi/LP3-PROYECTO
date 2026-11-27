package arenaclandestina.modelo.fase;

import arenaclandestina.modelo.Enfrentamiento;
import arenaclandestina.modelo.Partida;
import arenaclandestina.modelo.TipoFase;
import java.util.List;

public interface Fase {
    List<Enfrentamiento> getEnfrentamientos();
    List<Enfrentamiento> getPendientes();
    void registrarPartida(Enfrentamiento enfrentamiento, Partida partida);
    void retirarPartida(Enfrentamiento enfrentamiento, Partida partida);
    boolean estaCompleta();
    TipoFase getTipo();
}
