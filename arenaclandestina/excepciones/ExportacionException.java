package arenaclandestina.excepciones;

public class ExportacionException extends ArenaException {
    public ExportacionException(String mensaje, Throwable causa) {
        super(mensaje);
        initCause(causa);
    }
}
