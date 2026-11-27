package arenaclandestina.modelo;

public class FilaClasificacion {
    private final Participante participante;
    private int posicion;
    private double puntos;
    private int jugadas;
    private int victorias;
    private int empates;
    private int derrotas;
    private double sonnebornBerger;
    private boolean empatadoAbsoluto;

    public FilaClasificacion(Participante participante) {
        this.participante = participante;
    }

    public Participante getParticipante() {
        return participante;
    }

    public int getPosicion() {
        return posicion;
    }

    public void setPosicion(int posicion) {
        this.posicion = posicion;
    }

    public double getPuntos() {
        return puntos;
    }

    public void setPuntos(double puntos) {
        this.puntos = puntos;
    }

    public int getJugadas() {
        return jugadas;
    }

    public void setJugadas(int jugadas) {
        this.jugadas = jugadas;
    }

    public int getVictorias() {
        return victorias;
    }

    public void setVictorias(int victorias) {
        this.victorias = victorias;
    }

    public int getEmpates() {
        return empates;
    }

    public void setEmpates(int empates) {
        this.empates = empates;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void setDerrotas(int derrotas) {
        this.derrotas = derrotas;
    }

    public double getSonnebornBerger() {
        return sonnebornBerger;
    }

    public void setSonnebornBerger(double sonnebornBerger) {
        this.sonnebornBerger = sonnebornBerger;
    }

    public boolean isEmpatadoAbsoluto() {
        return empatadoAbsoluto;
    }

    public void setEmpatadoAbsoluto(boolean empatadoAbsoluto) {
        this.empatadoAbsoluto = empatadoAbsoluto;
    }
}
