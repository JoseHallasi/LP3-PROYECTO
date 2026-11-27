package arenaclandestina.controlador;

import arenaclandestina.comando.EditarNombre;
import arenaclandestina.comando.RegistrarResultado;
import arenaclandestina.estrategia.*;
import arenaclandestina.modelo.*;
import arenaclandestina.persistencia.*;
import arenaclandestina.vista.VistaTorneo;
import arenaclandestina.vista.tareas.DialogoProgreso;
import arenaclandestina.vista.tareas.TareaGuardar;
import java.io.File;
import java.util.List;

public class ControladorTorneo {
    private final Torneo torneo;
    private final TorneoDAO dao;
    private final Exportador exportador = new Exportador();
    private final GestorVentanas gestor;
    private final int ranura;
    private final VistaTorneo vista;

    public ControladorTorneo(Torneo torneo, TorneoDAO dao,
                             GestorVentanas gestor, int ranura, VistaTorneo vista) {
        this.torneo = torneo;
        this.dao = dao;
        this.gestor = gestor;
        this.ranura = ranura;
        this.vista = vista;
    }

    public void registrarResultado(Enfrentamiento enfrentamiento,
                                  int tablero, ResultadoPartida resultado) {
        if (torneo.getEstado() == EstadoTorneo.FINALIZADO) {
            vista.mostrarError("No se puede modificar un torneo finalizado.");
            return;
        }
        Partida partida;
        if (torneo.getModalidad() == Modalidad.INDIVIDUAL) {
            if (enfrentamiento.getParticipanteA() instanceof Jugador a
                && enfrentamiento.getParticipanteB() instanceof Jugador b) {
                partida = new Partida(a, b, resultado, TipoPartida.NORMAL,
                    torneo.getHistorial().size() + 1);
            } else {
                vista.mostrarError("Resultado inválido.");
                return;
            }
        } else {
            Equipo equipoA = (Equipo) enfrentamiento.getParticipanteA();
            Equipo equipoB = (Equipo) enfrentamiento.getParticipanteB();
            Jugador jugadorA = equipoA.getTablero(tablero);
            Jugador jugadorB = equipoB.getTablero(tablero);
            if (jugadorA == null || jugadorB == null) {
                vista.mostrarError("Tablero inválido.");
                return;
            }
            partida = new Partida(jugadorA, jugadorB, resultado,
                TipoPartida.NORMAL, torneo.getHistorial().size() + 1);
        }
        torneo.ejecutarComando(new RegistrarResultado(torneo, enfrentamiento, partida));
    }

    public void registrarBlitz(Enfrentamiento enfrentamiento,
                               ResultadoPartida resultado) {
        if (resultado == ResultadoPartida.TABLAS) {
            vista.mostrarError("El desempate Blitz no permite tablas.");
            return;
        }
        registrarResultado(enfrentamiento, 1, resultado);
    }

    public void editarNombre(Participante participante, String nuevo) {
        if (nuevo == null || nuevo.isBlank()) {
            vista.mostrarError("El nombre no puede estar vacío.");
            return;
        }
        torneo.ejecutarComando(new EditarNombre(torneo, participante, nuevo));
    }

    public void deshacer() { torneo.deshacer(); }
    public void rehacer() { torneo.rehacer(); }
    public void cambiarPuntaje(EstrategiaPuntaje estrategia) {
        torneo.cambiarPuntaje(estrategia);
    }
    public void cambiarCriterio(CriterioDesempate criterio) {
        torneo.cambiarCriterio(criterio);
    }
    public void siguiente() { torneo.avanzarFase(); }
    public void finalizar() { torneo.finalizar(); }

    public void guardar() {
        DialogoProgreso progreso = vista.mostrarProgreso("Guardando torneo");
        new TareaGuardar(torneo, dao, progreso).iniciar();
        progreso.setVisible(true);
    }

    public void eliminar() {
        if (!vista.confirmarEliminar()) return;
        try {
            if (torneo.getId() != null) dao.eliminar(torneo.getId());
            gestor.liberarRanura(ranura);
            vista.cerrar();
        } catch (Exception error) {
            vista.mostrarError("Error al eliminar: " + error.getMessage());
        }
    }

    public void exportar() {
        File archivo = vista.elegirArchivoExportacion();
        if (archivo == null) return;
        String nombre = archivo.getName().toLowerCase();
        exportador.setEstrategia(nombre.endsWith(".csv")
            ? new ExportadorCsv() : new ExportadorTxt());
        try {
            DialogoProgreso progreso = vista.mostrarProgreso("Exportando resultados");
            new arenaclandestina.vista.tareas.TareaExportar(
                torneo, archivo, exportador, progreso).iniciar();
            progreso.setVisible(true);
        } catch (Exception error) {
            vista.mostrarError("Error al exportar: " + error.getMessage());
        }
    }

    public void cerrarVentana() {
        gestor.liberarRanura(ranura);
    }

    public Torneo getTorneo() { return torneo; }
}
