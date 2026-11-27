package arenaclandestina.persistencia;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public final class ConexionSqlite {
    private static final String URL = "jdbc:sqlite:arena_clandestina.db";

    private ConexionSqlite() {
    }

    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void inicializarTablas() throws SQLException {
        try (Connection conexion = obtenerConexion();
             Statement statement = conexion.createStatement()) {
            statement.execute("PRAGMA foreign_keys = ON");
            statement.execute("CREATE TABLE IF NOT EXISTS torneo ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "nombre TEXT NOT NULL,"
                + "modalidad TEXT NOT NULL,"
                + "formato TEXT NOT NULL,"
                + "estado TEXT NOT NULL,"
                + "integrantes_por_equipo INTEGER NOT NULL,"
                + "clave_puntaje TEXT NOT NULL,"
                + "clave_criterio TEXT NOT NULL,"
                + "indice_fase INTEGER NOT NULL,"
                + "fecha_guardado TEXT NOT NULL)");
            statement.execute("CREATE TABLE IF NOT EXISTS participante ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "torneo_id INTEGER NOT NULL,"
                + "tipo TEXT NOT NULL,"
                + "nombre TEXT NOT NULL,"
                + "elo INTEGER NOT NULL,"
                + "equipo_id INTEGER,"
                + "tablero INTEGER,"
                + "orden INTEGER,"
                + "FOREIGN KEY(torneo_id) REFERENCES torneo(id) ON DELETE CASCADE)");
            statement.execute("CREATE TABLE IF NOT EXISTS fase ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "torneo_id INTEGER NOT NULL,"
                + "indice INTEGER NOT NULL,"
                + "tipo TEXT NOT NULL,"
                + "puestos_clave INTEGER,"
                + "FOREIGN KEY(torneo_id) REFERENCES torneo(id) ON DELETE CASCADE)");
            statement.execute("CREATE TABLE IF NOT EXISTS enfrentamiento ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "fase_id INTEGER NOT NULL,"
                + "participante_a INTEGER,"
                + "participante_b INTEGER,"
                + "orden INTEGER,"
                + "es_desempate INTEGER,"
                + "ronda TEXT,"
                + "indice_llave INTEGER,"
                + "FOREIGN KEY(fase_id) REFERENCES fase(id) ON DELETE CASCADE)");
            statement.execute("CREATE TABLE IF NOT EXISTS partida ("
                + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                + "enfrentamiento_id INTEGER NOT NULL,"
                + "jugador_a INTEGER,"
                + "jugador_b INTEGER,"
                + "resultado TEXT NOT NULL,"
                + "tipo TEXT NOT NULL,"
                + "orden INTEGER,"
                + "FOREIGN KEY(enfrentamiento_id) REFERENCES enfrentamiento(id) ON DELETE CASCADE)");
        }
    }
}
