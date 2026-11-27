package arenaclandestina.modelo;

import java.util.Objects;

public abstract class Participante {
    private String nombre;

    protected Participante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public abstract Jugador getTablero(int numero);

    @Override
    public String toString() {
        return nombre;
    }

    @Override
    public boolean equals(Object objeto) {
        return objeto instanceof Participante participante
            && Objects.equals(nombre, participante.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre);
    }
}
