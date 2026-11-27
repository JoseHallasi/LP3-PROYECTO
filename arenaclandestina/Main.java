package arenaclandestina;

import arenaclandestina.persistencia.ConexionSqlite;
import arenaclandestina.vista.PantallaInicio;

import javax.swing.SwingUtilities;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                ConexionSqlite.inicializarTablas();
                new PantallaInicio().mostrar();
            } catch (Exception error) {
                JOptionPane.showMessageDialog(null,
                    "No se pudo inicializar SQLite: " + error.getMessage(),
                    "ARENA CLANDESTINA", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
