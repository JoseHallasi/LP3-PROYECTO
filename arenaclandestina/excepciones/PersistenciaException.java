package arenaclandestina.excepciones;

public class PersistenciaException extends ArenaException {
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje);
        initCause(causa);
    }
}
