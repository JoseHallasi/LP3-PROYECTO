package arenaclandestina.vista.tareas;

import arenaclandestina.modelo.Torneo;
import arenaclandestina.persistencia.TorneoDAO;

public class TareaCargar extends TareaConProgreso<Torneo> {
    private final int id;
    private final TorneoDAO dao;

    public TareaCargar(int id, TorneoDAO dao, DialogoProgreso dialogo) {
        super(dialogo);
        this.id = id;
        this.dao = dao;
    }

    @Override
    protected Torneo doInBackground() throws Exception {
        return dao.cargar(id, this);
    }
}
