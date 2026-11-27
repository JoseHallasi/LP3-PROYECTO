package arenaclandestina.vista;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.UIManager;
import javax.swing.border.Border;
import java.awt.Color;
import java.awt.Font;

public final class EstiloArena {
    public static final Color FONDO = new Color(18, 24, 32);
    public static final Color SUPERFICIE = new Color(28, 38, 49);
    public static final Color SUPERFICIE_CLARA = new Color(38, 49, 62);
    public static final Color ACENTO = new Color(199, 161, 91);
    public static final Color TEXTO = new Color(238, 242, 247);
    public static final Color TEXTO_SECUNDARIO = new Color(169, 181, 194);

    private EstiloArena() {
    }

    public static void configurarTema() {
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception ignorado) {
            // Se conserva el look and feel disponible del sistema.
        }
        UIManager.put("control", FONDO);
        UIManager.put("info", SUPERFICIE);
        UIManager.put("nimbusBase", SUPERFICIE_CLARA);
        UIManager.put("nimbusLightBackground", FONDO);
        UIManager.put("text", TEXTO);
        UIManager.put("nimbusBlueGrey", SUPERFICIE_CLARA);
        UIManager.put("controlText", TEXTO);
        UIManager.put("Table.alternateRowColor", new Color(33, 43, 55));
    }

    public static void configurarBoton(JButton boton, boolean primario) {
        boton.setFont(new Font("Segoe UI", Font.BOLD, 13));
        boton.setForeground(primario ? FONDO : TEXTO);
        boton.setBackground(primario ? ACENTO : SUPERFICIE_CLARA);
        boton.setBorder(BorderFactory.createEmptyBorder(9, 16, 9, 16));
        boton.setFocusPainted(false);
        boton.setOpaque(true);
        boton.setContentAreaFilled(true);
        boton.setPreferredSize(new java.awt.Dimension(240, 48));
        boton.setMaximumSize(new java.awt.Dimension(500, 48));
    }

    public static JLabel etiquetaTitulo(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(TEXTO);
        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 24));
        return etiqueta;
    }

    public static JLabel etiquetaSecundaria(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setForeground(TEXTO_SECUNDARIO);
        etiqueta.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        return etiqueta;
    }

    public static JPanel panelTarjeta() {
        JPanel panel = new JPanel();
        panel.setBackground(SUPERFICIE);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(57, 70, 84)),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        return panel;
    }

    public static Border bordeCampo() {
        return BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(74, 88, 104)),
            BorderFactory.createEmptyBorder(7, 9, 7, 9));
    }
}
