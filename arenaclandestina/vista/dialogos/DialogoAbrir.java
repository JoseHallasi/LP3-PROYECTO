package arenaclandestina.vista.dialogos;

import arenaclandestina.persistencia.ResumenTorneo;

import javax.swing.*;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.util.List;

public class DialogoAbrir extends JDialog {
    private final JList<ResumenTorneo> lista;
    private boolean aceptado;

    public DialogoAbrir(JFrame owner, List<ResumenTorneo> torneos) {
        super(owner, "Abrir torneo existente", true);
        lista = new JList<>(torneos.toArray(new ResumenTorneo[0]));
        lista.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JButton abrir = new JButton("Abrir");
        abrir.addActionListener(evento -> {
            aceptado = true;
            dispose();
        });
        JButton cancelar = new JButton("Cancelar");
        cancelar.addActionListener(evento -> dispose());

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(abrir);
        botones.add(cancelar);
        setLayout(new BorderLayout());
        add(new JScrollPane(lista), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
        setSize(420, 260);
        setLocationRelativeTo(owner);
    }

    public ResumenTorneo obtenerSeleccion() {
        return aceptado ? lista.getSelectedValue() : null;
    }
}
