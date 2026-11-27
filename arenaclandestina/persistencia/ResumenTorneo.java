package arenaclandestina.persistencia;

import arenaclandestina.modelo.EstadoTorneo;
import arenaclandestina.modelo.FormatoTorneo;

public class ResumenTorneo {
    private final int id;
    private final String nombre;
    private final FormatoTorneo formato;
    private final EstadoTorneo estado;
    private final String fechaGuardado;

    public ResumenTorneo(int id, String nombre, FormatoTorneo formato,
                         EstadoTorneo estado, String fechaGuardado) {
        this.id = id;
        this.nombre = nombre;
        this.formato = formato;
        this.estado = estado;
        this.fechaGuardado = fechaGuardado;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public FormatoTorneo getFormato() { return formato; }
    public EstadoTorneo getEstado() { return estado; }
    public String getFechaGuardado() { return fechaGuardado; }

    @Override public String toString() { return nombre; }
}
