package arenaclandestina.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Equipo extends Participante {
    private final List<Jugador> integrantes = new ArrayList<>();

    public Equipo(String nombre) {
        super(nombre);
    }

    public void agregarIntegrante(Jugador jugador) {
        integrantes.add(jugador);
    }

    public List<Jugador> getIntegrantes() {
        return Collections.unmodifiableList(integrantes);
    }

    @Override
    public Jugador getTablero(int numero) {
        for (Jugador jugador : integrantes) {
            if (jugador.getNumeroTablero() == numero) {
                return jugador;
            }
        }
        return null;
    }
}
