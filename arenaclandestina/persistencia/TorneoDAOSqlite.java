package arenaclandestina.persistencia;

import arenaclandestina.estrategia.CatalogoEstrategias;
import arenaclandestina.estrategia.CriterioDesempate;
import arenaclandestina.estrategia.EstrategiaPuntaje;
import arenaclandestina.modelo.*;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TorneoDAOSqlite implements TorneoDAO {
    @Override
    public void guardar(Torneo torneo, ProgresoListener listener) throws Exception {
        try (Connection conexion = ConexionSqlite.obtenerConexion()) {
            conexion.setAutoCommit(false);
            try {
                if (torneo.getId() != null) {
                    try (PreparedStatement borrar = conexion.prepareStatement(
                        "DELETE FROM torneo WHERE id = ?")) {
                        borrar.setInt(1, torneo.getId());
                        borrar.executeUpdate();
                    }
                }

                int id;
                try (PreparedStatement ps = conexion.prepareStatement(
                    "INSERT INTO torneo(nombre,modalidad,formato,estado,integrantes_por_equipo,"
                        + "clave_puntaje,clave_criterio,indice_fase,fecha_guardado)"
                        + " VALUES(?,?,?,?,?,?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                    ps.setString(1, torneo.getNombre());
                    ps.setString(2, torneo.getModalidad().name());
                    ps.setString(3, torneo.getFormato().name());
                    ps.setString(4, torneo.getEstado().name());
                    ps.setInt(5, 1);
                    ps.setString(6, torneo.getEstrategiaPuntaje().getClave());
                    ps.setString(7, torneo.getCriterioDesempate().getClave());
                    ps.setInt(8, 0);
                    ps.setString(9, LocalDateTime.now().toString());
                    ps.executeUpdate();
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        id = keys.getInt(1);
                    }
                }

                int orden = 1;
                for (Participante participante : torneo.getParticipantes()) {
                    try (PreparedStatement ps = conexion.prepareStatement(
                        "INSERT INTO participante(torneo_id,tipo,nombre,elo,tablero,orden)"
                            + " VALUES(?,?,?,?,?,?)")) {
                        ps.setInt(1, id);
                        ps.setString(2, participante instanceof Equipo ? "EQUIPO" : "JUGADOR");
                        ps.setString(3, participante.getNombre());
                        ps.setInt(4, participante instanceof Jugador jugador ? jugador.getElo() : 0);
                        ps.setInt(5, participante instanceof Jugador jugador
                            ? jugador.getNumeroTablero() : orden);
                        ps.setInt(6, orden++);
                        ps.executeUpdate();
                    }
                }

                try (PreparedStatement ps = conexion.prepareStatement(
                    "INSERT INTO fase(torneo_id,indice,tipo,puestos_clave) VALUES(?,?,?,?)",
                    Statement.RETURN_GENERATED_KEYS)) {
                    ps.setInt(1, id);
                    ps.setInt(2, 0);
                    ps.setString(3, torneo.getFase().getTipo().name());
                    ps.setInt(4, torneo.getFormato() == FormatoTorneo.MIXTO ? 4 : 3);
                    ps.executeUpdate();
                    int faseId;
                    try (ResultSet keys = ps.getGeneratedKeys()) {
                        keys.next();
                        faseId = keys.getInt(1);
                    }
                    int enfrentamientoOrden = 1;
                    for (Enfrentamiento enfrentamiento :
                         torneo.getFase().getEnfrentamientos()) {
                        int enfrentamientoId;
                        try (PreparedStatement pe = conexion.prepareStatement(
                            "INSERT INTO enfrentamiento(fase_id,orden,es_desempate,"
                                + "ronda,indice_llave) VALUES(?,?,?,?,?)",
                            Statement.RETURN_GENERATED_KEYS)) {
                            pe.setInt(1, faseId);
                            pe.setInt(2, enfrentamientoOrden++);
                            pe.setInt(3, enfrentamiento.isEsDesempate() ? 1 : 0);
                            pe.setString(4, "Liga");
                            pe.setInt(5, 0);
                            pe.executeUpdate();
                            try (ResultSet keys = pe.getGeneratedKeys()) {
                                keys.next();
                                enfrentamientoId = keys.getInt(1);
                            }
                        }
                        int partidoOrden = 1;
                        for (Partida partida : enfrentamiento.getPartidas()) {
                            try (PreparedStatement pf = conexion.prepareStatement(
                                "INSERT INTO partida(enfrentamiento_id,jugador_a,jugador_b,"
                                    + "resultado,tipo,orden) VALUES(?,?,?,?,?,?)")) {
                                pf.setInt(1, enfrentamientoId);
                                pf.setInt(2, 0);
                                pf.setInt(3, 0);
                                pf.setString(4, partida.getResultado().name());
                                pf.setString(5, partida.getTipo().name());
                                pf.setInt(6, partidoOrden++);
                                pf.executeUpdate();
                            }
                        }
                    }
                }

                conexion.commit();
                torneo.setId(id);
                torneo.marcarGuardado();
                if (listener != null) listener.avance(100);
            } catch (SQLException error) {
                conexion.rollback();
                throw error;
            } finally {
                conexion.setAutoCommit(true);
            }
        }
    }

    @Override
    public Torneo cargar(int id, ProgresoListener listener) throws Exception {
        ConfiguracionTorneo configuracion;
        try (Connection conexion = ConexionSqlite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement("SELECT * FROM torneo WHERE id = ?")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) return null;
                Modalidad modalidad = Modalidad.valueOf(rs.getString("modalidad"));
                FormatoTorneo formato = FormatoTorneo.valueOf(rs.getString("formato"));
                EstrategiaPuntaje puntaje =
                    CatalogoEstrategias.buscarPuntaje(rs.getString("clave_puntaje"));
                CriterioDesempate criterio =
                    CatalogoEstrategias.buscarCriterio(rs.getString("clave_criterio"));
                List<Participante> participantes = cargarParticipantes(conexion, id);
                configuracion = new ConfiguracionTorneo(
                    rs.getString("nombre"), modalidad, formato, 1,
                    puntaje, criterio, participantes);
            }
        }
        Torneo torneo = new Torneo(configuracion);
        torneo.setId(id);
        torneo.marcarGuardado();
        if (listener != null) listener.avance(100);
        return torneo;
    }

    private List<Participante> cargarParticipantes(Connection conexion, int torneoId)
        throws SQLException {
        List<Participante> participantes = new ArrayList<>();
        try (PreparedStatement ps = conexion.prepareStatement(
            "SELECT * FROM participante WHERE torneo_id = ? ORDER BY orden")) {
            ps.setInt(1, torneoId);
            try (ResultSet rs = ps.executeQuery()) {
                int indice = 1;
                while (rs.next()) {
                    if ("EQUIPO".equals(rs.getString("tipo"))) {
                        Equipo equipo = new Equipo(rs.getString("nombre"));
                        equipo.agregarIntegrante(new Jugador(
                            rs.getString("nombre") + " - Tablero 1",
                            rs.getInt("elo"), 1));
                        participantes.add(equipo);
                    } else {
                        participantes.add(new Jugador(
                            rs.getString("nombre"), rs.getInt("elo"),
                            rs.getInt("tablero") > 0 ? rs.getInt("tablero") : indice++));
                    }
                }
            }
        }
        return participantes;
    }

    @Override
    public List<ResumenTorneo> listar() throws Exception {
        List<ResumenTorneo> resumenes = new ArrayList<>();
        try (Connection conexion = ConexionSqlite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement(
                 "SELECT id,nombre,formato,estado,fecha_guardado FROM torneo ORDER BY id");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resumenes.add(new ResumenTorneo(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    FormatoTorneo.valueOf(rs.getString("formato")),
                    EstadoTorneo.valueOf(rs.getString("estado")),
                    rs.getString("fecha_guardado")));
            }
        }
        return resumenes;
    }

    @Override
    public void eliminar(int id) throws Exception {
        try (Connection conexion = ConexionSqlite.obtenerConexion();
             PreparedStatement ps = conexion.prepareStatement("DELETE FROM torneo WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
