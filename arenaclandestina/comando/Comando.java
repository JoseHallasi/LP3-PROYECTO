package arenaclandestina.comando;

public interface Comando {
    void ejecutar();
    void deshacer();
    String getDescripcion();
}
