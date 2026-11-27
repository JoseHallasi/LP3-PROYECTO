package arenaclandestina.controlador;

import arenaclandestina.modelo.Torneo;
import arenaclandestina.persistencia.*;
import arenaclandestina.vista.PantallaInicio;
import arenaclandestina.vista.VentanaTorneo;
import arenaclandestina.vista.dialogos.DialogoAbrir;
import arenaclandestina.vista.dialogos.FormularioCreacion;
import arenaclandestina.vista.tareas.DialogoProgreso;
import arenaclandestina.vista.tareas.TareaCargar;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.util.List;

public class ControladorInicio {
    private final PantallaInicio pantalla;
    private final TorneoDAO dao;
    private final GestorVentanas gestor;
    private final ControladorCreacion creacion;

    public ControladorInicio(PantallaInicio pantalla, TorneoDAO dao,
                             GestorVentanas gestor,
                             ControladorCreacion creacion) {
        this.pantalla = pantalla;
        this.dao = dao;
        this.gestor = gestor;
        this.creacion = creacion;
    }

    public void nuevoTorneo() {
        int ranura = -1;
        try {
            ranura = gestor.reservarRanura(null);
            FormularioCreacion formulario =
                new FormularioCreacion(pantalla);
            formulario.setVisible(true);
            Torneo torneo = creacion.crear(
                creacion.obtenerDesde(formulario));
            if (torneo == null) {
                gestor.liberarRanura(ranura);
                return;
            }
            abrirVentana(torneo, ranura);
        } catch (Exception error) {
            if (ranura > 0) gestor.liberarRanura(ranura);
            JOptionPane.showMessageDialog(pantalla, error.getMessage(),
                "ARENA CLANDESTINA", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void abrirTorneo() {
        try {
            List<ResumenTorneo> resumenes = dao.listar();
            if (resumenes.isEmpty()) {
                JOptionPane.showMessageDialog(pantalla,
                    "No hay torneos guardados.", "ARENA CLANDESTINA",
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            DialogoAbrir dialogo = new DialogoAbrir(pantalla, resumenes);
            dialogo.setVisible(true);
            ResumenTorneo resumen = dialogo.obtenerSeleccion();
            if (resumen == null) return;
            if (gestor.yaEstaAbierto(resumen.getId())) {
                JOptionPane.showMessageDialog(pantalla,
                    "El torneo seleccionado ya está abierto.",
                    "ARENA CLANDESTINA", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            int ranura = gestor.reservarRanura(resumen.getId());
            DialogoProgreso progreso = new DialogoProgreso();
            progreso.setTitle("Cargando torneo");
            TareaCargar tarea = new TareaCargar(resumen.getId(), dao, progreso);
            tarea.addPropertyChangeListener(evento -> {
                if ("state".equals(evento.getPropertyName())
                    && evento.getNewValue() == javax.swing.SwingWorker.StateValue.DONE) {
                    try {
                        Torneo torneo = tarea.get();
                        progreso.dispose();
                        if (torneo != null) {
                            SwingUtilities.invokeLater(() ->
                                abrirVentana(torneo, ranura));
                        }
                    } catch (Exception error) {
                        gestor.liberarRanura(ranura);
                        JOptionPane.showMessageDialog(pantalla,
                            "Error al cargar: " + error.getMessage(),
                            "ARENA CLANDESTINA", JOptionPane.ERROR_MESSAGE);
                    }
                }
            });
            tarea.iniciar();
            progreso.setVisible(true);
        } catch (Exception error) {
            JOptionPane.showMessageDialog(pantalla,
                error.getMessage(), "ARENA CLANDESTINA",
                JOptionPane.ERROR_MESSAGE);
        }
    }

    private void abrirVentana(Torneo torneo, int ranura) {
        gestor.registrarId(ranura, torneo.getId() == null ? -ranura : torneo.getId());
        pantalla.setVisible(false);
        VentanaTorneo ventana = new VentanaTorneo(
            torneo, dao, gestor, ranura,
            () -> {
                if (gestor.getAbiertas() == 0) pantalla.setVisible(true);
            });
        ventana.setVisible(true);
    }
}
