package arenaclandestina.comando;

import java.util.ArrayDeque;
import java.util.Deque;

public class HistorialComandos {
    public static final int LIMITE = 20;
    private final Deque<Comando> pilaDeshacer = new ArrayDeque<>();
    private final Deque<Comando> pilaRehacer = new ArrayDeque<>();

    public void ejecutar(Comando comando) {
        comando.ejecutar();
        pilaDeshacer.push(comando);
        pilaRehacer.clear();
        while (pilaDeshacer.size() > LIMITE) {
            pilaDeshacer.removeLast();
        }
    }

    public void deshacer() {
        if (pilaDeshacer.isEmpty()) return;
        Comando comando = pilaDeshacer.pop();
        comando.deshacer();
        pilaRehacer.push(comando);
    }

    public void rehacer() {
        if (pilaRehacer.isEmpty()) return;
        Comando comando = pilaRehacer.pop();
        comando.ejecutar();
        pilaDeshacer.push(comando);
    }

    public void limpiar() {
        pilaDeshacer.clear();
        pilaRehacer.clear();
    }

    public boolean puedeDeshacer() { return !pilaDeshacer.isEmpty(); }
    public boolean puedeRehacer() { return !pilaRehacer.isEmpty(); }
    public String getDescripcionDeshacer() {
        return puedeDeshacer() ? pilaDeshacer.peek().getDescripcion() : "";
    }
    public String getDescripcionRehacer() {
        return puedeRehacer() ? pilaRehacer.peek().getDescripcion() : "";
    }
}
