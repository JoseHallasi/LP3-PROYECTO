package arenaclandestina.modelo.fase;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Ronda {
    private final String nombre;
    private final List<Llave> llaves = new ArrayList<>();

    public Ronda(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Llave> getLlaves() {
        return Collections.unmodifiableList(llaves);
    }

    public void agregarLlave(Llave llave) {
        llaves.add(llave);
    }
}
