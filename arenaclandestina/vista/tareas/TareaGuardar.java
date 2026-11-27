package arenaclandestina.vista.tareas;

import arenaclandestina.modelo.Torneo;
import arenaclandestina.persistencia.TorneoDAO;

public class TareaGuardar extends TareaConProgreso<Void> {
    private final Torneo torneo;
    private final TorneoDAO dao;

    public TareaGuardar(Torneo torneo, TorneoDAO dao, DialogoProgreso dialogo) {
        super(dialogo);
        this.torneo = torneo;
        this.dao = dao;
    }

    @Override
    protected Void doInBackground() throws Exception {
        dao.guardar(torneo, this);
        return null;
    }

    @Override
    protected void done() {
        dialogo.setVisible(false);
        dialogo.dispose();
    }
}
