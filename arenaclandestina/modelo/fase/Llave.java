package arenaclandestina.modelo.fase;

import arenaclandestina.modelo.Enfrentamiento;
import arenaclandestina.modelo.Participante;

public class Llave {
    private final Participante posicionA;
    private final Participante posicionB;
    private final Enfrentamiento enfrentamiento;
    private Llave llaveSiguiente;

    public Llave(Participante posicionA, Participante posicionB, Enfrentamiento enfrentamiento) {
        this.posicionA = posicionA;
        this.posicionB = posicionB;
        this.enfrentamiento = enfrentamiento;
    }

    public Participante getPosicionA() { return posicionA; }
    public Participante getPosicionB() { return posicionB; }
    public Enfrentamiento getEnfrentamiento() { return enfrentamiento; }
    public Llave getLlaveSiguiente() { return llaveSiguiente; }
    public void setLlaveSiguiente(Llave llaveSiguiente) { this.llaveSiguiente = llaveSiguiente; }

    public Participante getGanador() {
        if (!enfrentamiento.estaCompleto()) return null;
        if (enfrentamiento.puntosTableros(posicionA) > enfrentamiento.puntosTableros(posicionB)) {
            return posicionA;
        }
        if (enfrentamiento.puntosTableros(posicionB) > enfrentamiento.puntosTableros(posicionA)) {
            return posicionB;
        }
        return null;
    }
}
