package arenaclandestina.persistencia;

import arenaclandestina.modelo.Torneo;
import java.util.List;

public interface TorneoDAO {
    void guardar(Torneo torneo, ProgresoListener listener) throws Exception;
    Torneo cargar(int id, ProgresoListener listener) throws Exception;
    List<ResumenTorneo> listar() throws Exception;
    void eliminar(int id) throws Exception;
}
