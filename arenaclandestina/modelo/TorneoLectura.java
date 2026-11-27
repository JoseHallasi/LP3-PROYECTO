package arenaclandestina.modelo;

import arenaclandestina.estrategia.CriterioDesempate;
import arenaclandestina.estrategia.EstrategiaPuntaje;
import arenaclandestina.modelo.fase.Fase;
import java.util.List;

public interface TorneoLectura {
    Integer getId();
    String getNombre();
    Modalidad getModalidad();
    FormatoTorneo getFormato();
    EstadoTorneo getEstado();
    Fase getFase();
    List<FilaClasificacion> getTabla();
    List<Partida> getHistorial();
    EstrategiaPuntaje getEstrategiaPuntaje();
    CriterioDesempate getCriterioDesempate();
    boolean hayEmpateAbsolutoClave();
    List<Enfrentamiento> getParesBlitzPendientes();
    boolean puedeAvanzar();
    boolean puedeFinalizar();
    boolean isModificado();
    boolean puedeDeshacer();
    boolean puedeRehacer();
}
