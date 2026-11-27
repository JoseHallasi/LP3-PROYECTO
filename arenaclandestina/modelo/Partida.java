package arenaclandestina.modelo;

public class Partida {
    private final Jugador jugadorA;
    private final Jugador jugadorB;
    private final ResultadoPartida resultado;
    private final TipoPartida tipo;
    private final int orden;

    public Partida(Jugador jugadorA, Jugador jugadorB,
                   ResultadoPartida resultado, TipoPartida tipo, int orden) {
        this.jugadorA = jugadorA;
        this.jugadorB = jugadorB;
        this.resultado = resultado;
        this.tipo = tipo;
        this.orden = orden;
    }

    public Jugador getJugadorA() {
        return jugadorA;
    }

    public Jugador getJugadorB() {
        return jugadorB;
    }

    public ResultadoPartida getResultado() {
        return resultado;
    }

    public TipoPartida getTipo() {
        return tipo;
    }

    public int getOrden() {
        return orden;
    }
}
