package arenaclandestina.vista.tareas;

import javax.swing.SwingWorker;
import java.util.List;
import arenaclandestina.persistencia.ProgresoListener;

public abstract class TareaConProgreso<T> extends SwingWorker<T, Integer>
    implements ProgresoListener {
    protected final DialogoProgreso dialogo;

    protected TareaConProgreso(DialogoProgreso dialogo) {
        this.dialogo = dialogo;
    }

    @Override
    public void avance(int porcentaje) {
        publish(porcentaje);
    }

    @Override
    protected void process(List<Integer> chunks) {
        if (!chunks.isEmpty()) dialogo.actualizarValor(chunks.get(chunks.size() - 1));
    }

    public void iniciar() {
        execute();
    }
}
