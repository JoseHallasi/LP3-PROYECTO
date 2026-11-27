package arenaclandestina.controlador;

import arenaclandestina.modelo.ConfiguracionTorneo;
import arenaclandestina.modelo.Torneo;
import arenaclandestina.modelo.fase.FabricaTorneo;
import arenaclandestina.vista.dialogos.FormularioCreacion;
import java.util.HashSet;
import java.util.Set;

public class ControladorCreacion {
    public Torneo crear(ConfiguracionTorneo configuracion) throws Exception {
        if (configuracion == null) return null;
        Set<String> nombres = new HashSet<>();
        for (var participante : configuracion.participantes()) {
            String nombre = participante.getNombre().trim();
            if (nombre.isEmpty() || !nombres.add(nombre.toLowerCase())) {
                throw new Exception("Los nombres no pueden estar vacíos ni repetidos.");
            }
        }
        if (configuracion.participantes().size() > 20) {
            throw new Exception("La cantidad máxima es 20 participantes.");
        }
        return FabricaTorneo.crear(configuracion);
    }

    public ConfiguracionTorneo obtenerDesde(FormularioCreacion formulario) {
        return formulario.obtenerConfiguracion();
    }
}
