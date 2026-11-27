package arenaclandestina.vista;

import arenaclandestina.vista.tareas.DialogoProgreso;
import java.io.File;

public interface VistaTorneo {
    void mostrarError(String mensaje);
    int preguntarGuardarAlCerrar();
    boolean confirmarEliminar();
    File elegirArchivoExportacion();
    DialogoProgreso mostrarProgreso(String titulo);
    void cerrar();
}
