package arenaclandestina.comando;

import arenaclandestina.modelo.Participante;
import arenaclandestina.modelo.Torneo;

public class EditarNombre implements Comando {
    private final Torneo torneo;
    private final Participante participante;
    private final String nombreAnterior;
    private final String nombreNuevo;

    public EditarNombre(Torneo torneo, Participante participante, String nombreNuevo) {
        this.torneo = torneo;
        this.participante = participante;
        this.nombreAnterior = participante.getNombre();
        this.nombreNuevo = nombreNuevo;
    }

    @Override public void ejecutar() {
        torneo.editarNombre(participante, nombreNuevo);
    }

    @Override public void deshacer() {
        torneo.editarNombre(participante, nombreAnterior);
    }

    @Override public String getDescripcion() {
        return "Editar nombre";
    }
}
