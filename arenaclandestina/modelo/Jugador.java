package arenaclandestina.modelo;

public class Jugador extends Participante {
    private int elo;
    private int numeroTablero;

    public Jugador(String nombre, int elo, int numeroTablero) {
        super(nombre);
        this.elo = elo;
        this.numeroTablero = numeroTablero;
    }

    public int getElo() {
        return elo;
    }

    public int getNumeroTablero() {
        return numeroTablero;
    }

    @Override
    public Jugador getTablero(int numero) {
        return numero == numeroTablero ? this : null;
    }
}
