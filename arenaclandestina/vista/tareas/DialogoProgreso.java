package arenaclandestina.vista.tareas;

import javax.swing.JDialog;
import javax.swing.JProgressBar;

public class DialogoProgreso extends JDialog {
    private final JProgressBar barra = new JProgressBar(0, 100);

    public DialogoProgreso() {
        barra.setStringPainted(true);
        add(barra);
        setModal(true);
        setSize(320, 90);
        setLocationRelativeTo(null);
    }

    public void actualizarValor(int porcentaje) {
        barra.setValue(porcentaje);
    }
}
