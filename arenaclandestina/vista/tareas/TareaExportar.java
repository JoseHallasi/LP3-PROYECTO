package arenaclandestina.vista.tareas;

import arenaclandestina.estrategia.Exportador;
import arenaclandestina.modelo.Torneo;
import java.io.File;

public class TareaExportar extends TareaConProgreso<Void> {
    private final Torneo torneo;
    private final File archivo;
    private final Exportador exportador;

    public TareaExportar(Torneo torneo, File archivo,
                        Exportador exportador, DialogoProgreso dialogo) {
        super(dialogo);
        this.torneo = torneo;
        this.archivo = archivo;
        this.exportador = exportador;
    }

    @Override
    protected Void doInBackground() throws Exception {
        avance(30);
        exportador.exportar(torneo, archivo);
        avance(100);
        return null;
    }

    @Override
    protected void done() {
        dialogo.dispose();
    }
}
