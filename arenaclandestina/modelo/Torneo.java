package arenaclandestina.modelo;

import arenaclandestina.comando.HistorialComandos;
import arenaclandestina.estrategia.CatalogoEstrategias;
import arenaclandestina.estrategia.CriterioDesempate;
import arenaclandestina.estrategia.EstrategiaPuntaje;
import arenaclandestina.modelo.fase.*;
import arenaclandestina.observer.ObservadorTorneo;
import arenaclandestina.observer.TipoEvento;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Torneo implements TorneoLectura {
    private Integer id;
    private String nombre;
    private final Modalidad modalidad;
    private final FormatoTorneo formato;
    private EstadoTorneo estado = EstadoTorneo.EN_CURSO;
    private boolean modificado;
    private final List<Participante> participantes;
    private final List<Fase> fases;
    private int indiceFase;
    private final List<Partida> historial = new ArrayList<>();
    private final HistorialComandos historialComandos = new HistorialComandos();
    private EstrategiaPuntaje estrategiaPuntaje;
    private CriterioDesempate criterioDesempate;
    private final List<ObservadorTorneo> observadores = new ArrayList<>();

    public Torneo(ConfiguracionTorneo configuracion) {
        this.nombre = configuracion.nombre();
        this.modalidad = configuracion.modalidad();
        this.formato = configuracion.formato();
        this.participantes = new ArrayList<>(configuracion.participantes());
        this.estrategiaPuntaje = configuracion.estrategiaPuntaje();
        this.criterioDesempate = configuracion.criterioDesempate();
        this.fases = new ArrayList<>(FabricaFases.crearFases(
            formato, participantes, modalidad));
        this.indiceFase = 0;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; modificado = true; }
    @Override public String getNombre() { return nombre; }
    @Override public Modalidad getModalidad() { return modalidad; }
    @Override public FormatoTorneo getFormato() { return formato; }
    @Override public EstadoTorneo getEstado() { return estado; }
    @Override public Fase getFase() { return fases.get(indiceFase); }
    public List<Participante> getParticipantes() {
        return Collections.unmodifiableList(participantes);
    }
    public void setNombre(String nombre) { this.nombre = nombre; modificado = true; }

    public void registrarPartida(Enfrentamiento enfrentamiento, Partida partida) {
        if (estado == EstadoTorneo.FINALIZADO) return;
        getFase().registrarPartida(enfrentamiento, partida);
        historial.add(partida);
        modificado = true;
        notificar(TipoEvento.PARTIDA_REGISTRADA);
    }

    public void retirarPartida(Enfrentamiento enfrentamiento, Partida partida) {
        getFase().retirarPartida(enfrentamiento, partida);
        historial.remove(partida);
        modificado = true;
        notificar(TipoEvento.PARTIDA_RETIRADA);
    }

    public void editarNombre(Participante participante, String nuevo) {
        participante.setNombre(nuevo);
        modificado = true;
        notificar(TipoEvento.NOMBRE_EDITADO);
    }

    public boolean estaIniciado() {
        return getFase().getEnfrentamientos().stream()
            .anyMatch(e -> !e.getPartidas().isEmpty());
    }

    public void cambiarPuntaje(EstrategiaPuntaje estrategia) {
        this.estrategiaPuntaje = estrategia;
        modificado = true;
        notificar(TipoEvento.ESTRATEGIA_CAMBIADA);
    }

    public void cambiarCriterio(CriterioDesempate criterio) {
        this.criterioDesempate = criterio;
        modificado = true;
        notificar(TipoEvento.ESTRATEGIA_CAMBIADA);
    }

    public void ejecutarComando(arenaclandestina.comando.Comando comando) {
        historialComandos.ejecutar(comando);
    }

    public void deshacer() {
        historialComandos.deshacer();
    }

    public void rehacer() {
        historialComandos.rehacer();
    }

    @Override public boolean puedeDeshacer() {
        return historialComandos.puedeDeshacer();
    }

    @Override public boolean puedeRehacer() {
        return historialComandos.puedeRehacer();
    }

    public void limpiarComandos() {
        historialComandos.limpiar();
    }

    public String getDescripcionDeshacer() {
        return historialComandos.getDescripcionDeshacer();
    }

    public String getDescripcionRehacer() {
        return historialComandos.getDescripcionRehacer();
    }

    @Override
    public List<FilaClasificacion> getTabla() {
        if (getFase() instanceof RoundRobin roundRobin) {
            return roundRobin.calcularTabla(estrategiaPuntaje, criterioDesempate);
        }
        return new ArrayList<>();
    }

    @Override
    public List<Partida> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    @Override public EstrategiaPuntaje getEstrategiaPuntaje() {
        return estrategiaPuntaje;
    }

    @Override public CriterioDesempate getCriterioDesempate() {
        return criterioDesempate;
    }

    @Override
    public boolean hayEmpateAbsolutoClave() {
        if (!(getFase() instanceof RoundRobin)) return false;
        if (!getFase().estaCompleta()) return false;
        List<FilaClasificacion> tabla = getTabla();
        int puestos = formato == FormatoTorneo.MIXTO ? 4 : 3;
        if (tabla.size() < puestos) return false;
        double puntos = tabla.get(puestos - 1).getPuntos();
        for (FilaClasificacion fila : tabla) {
            if (fila.getPosicion() <= puestos
                && fila.getPuntos() == puntos) {
                fila.setEmpatadoAbsoluto(true);
            }
        }
        return tabla.stream().limit(puestos).anyMatch(FilaClasificacion::isEmpatadoAbsoluto);
    }

    @Override
    public List<Enfrentamiento> getParesBlitzPendientes() {
        if (!(getFase() instanceof RoundRobin roundRobin)) return List.of();
        List<Enfrentamiento> pares = new ArrayList<>();
        for (FilaClasificacion fila : getTabla()) {
            if (fila.isEmpatadoAbsoluto()) {
                for (Enfrentamiento enfrentamiento : roundRobin.getEnfrentamientos()) {
                    if (enfrentamiento.getParticipanteA() == fila.getParticipante()
                        || enfrentamiento.getParticipanteB() == fila.getParticipante()) {
                        pares.add(enfrentamiento);
                    }
                }
            }
        }
        return pares;
    }

    @Override
    public boolean puedeAvanzar() {
        return formato == FormatoTorneo.MIXTO
            && getFase() instanceof RoundRobin
            && getFase().estaCompleta()
            && !hayEmpateAbsolutoClave();
    }

    public void avanzarFase() {
        if (!puedeAvanzar()) return;
        List<Participante> clasificados = getTabla().stream()
            .limit(4)
            .map(FilaClasificacion::getParticipante)
            .toList();
        List<Participante> semilla = new ArrayList<>();
        semilla.add(clasificados.get(0));
        semilla.add(clasificados.get(3));
        semilla.add(clasificados.get(1));
        semilla.add(clasificados.get(2));
        fases.add(new EliminacionDirecta(semilla, modalidad));
        indiceFase = 1;
        historialComandos.limpiar();
        modificado = true;
        notificar(TipoEvento.FASE_AVANZADA);
    }

    @Override
    public boolean puedeFinalizar() {
        return getFase().estaCompleta()
            && estado == EstadoTorneo.EN_CURSO
            && (!hayEmpateAbsolutoClave());
    }

    public void finalizar() {
        if (!puedeFinalizar()) return;
        estado = EstadoTorneo.FINALIZADO;
        historialComandos.limpiar();
        modificado = false;
        notificar(TipoEvento.TORNEO_FINALIZADO);
    }

    public void marcarGuardado() {
        modificado = false;
        historialComandos.limpiar();
        notificar(TipoEvento.TORNEO_GUARDADO);
    }

    @Override public boolean isModificado() { return modificado; }

    public void agregarObservador(ObservadorTorneo observador) {
        observadores.add(observador);
    }

    public void quitarObservador(ObservadorTorneo observador) {
        observadores.remove(observador);
    }

    public void notificar(TipoEvento tipo) {
        for (ObservadorTorneo observador : new ArrayList<>(observadores)) {
            observador.torneoCambio(this, tipo);
        }
    }
}
