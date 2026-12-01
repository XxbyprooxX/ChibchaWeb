package edu.udistrital.ChibchaWeb.vista.tema;

import javax.swing.BorderFactory;
import javax.swing.LookAndFeel;
import javax.swing.UIManager;
import javax.swing.plaf.ColorUIResource;
import javax.swing.plaf.FontUIResource;
import javax.swing.plaf.InsetsUIResource;
import java.awt.Color;
import java.awt.Font;
import java.awt.GraphicsEnvironment;
import java.util.Arrays;
import java.util.List;

/**
 * Paleta, tipografía e instalación del Look & Feel.
 * Si FlatLaf (com.formdev:flatlaf) está en el classpath se usa FlatLightLaf; si no, Nimbus con la misma paleta.
 */
public final class Tema {
    public static final Color PRIMARIO = new Color(0x1F4E8C);
    public static final Color PRIMARIO_HOVER = new Color(0x183F72);
    public static final Color PRIMARIO_SUAVE = new Color(0xE6EEF8);
    public static final Color ACENTO = new Color(0xD4952B);
    public static final Color ACENTO_SUAVE = new Color(0xFBF1DE);
    public static final Color LATERAL = new Color(0x0F1E36);
    public static final Color LATERAL_HOVER = new Color(0x1A2D4C);
    public static final Color LATERAL_TEXTO = new Color(0xC5CEDD);
    public static final Color FONDO = new Color(0xF3F5F9);
    public static final Color SUPERFICIE = Color.WHITE;
    public static final Color BORDE = new Color(0xDCE1E9);
    public static final Color BORDE_FOCO = new Color(0x4C7FC4);
    public static final Color TEXTO = new Color(0x1C2533);
    public static final Color TEXTO_SECUNDARIO = new Color(0x667085);
    public static final Color TEXTO_SUAVE = new Color(0x98A2B3);
    public static final Color EXITO = new Color(0x1E7F4F);
    public static final Color EXITO_SUAVE = new Color(0xE3F4EA);
    public static final Color ERROR = new Color(0xB42318);
    public static final Color ERROR_SUAVE = new Color(0xFDECEA);
    public static final Color ADVERTENCIA = new Color(0xB54708);
    public static final Color ADVERTENCIA_SUAVE = new Color(0xFEF3E2);
    public static final Color INFO = new Color(0x175CD3);
    public static final Color INFO_SUAVE = new Color(0xE8F0FD);
    public static final Color FILA_ALTERNA = new Color(0xF8FAFC);
    public static final Color SELECCION = new Color(0xDCE8F7);

    public static final int RADIO = 10;
    private static String familia = Font.SANS_SERIF;
    private static boolean flatLaf;

    private Tema() {
    }

    public static Font fuente(int estilo, float tamano) {
        return new Font(familia, estilo, Math.round(tamano));
    }

    public static Font normal() { return fuente(Font.PLAIN, 13); }
    public static Font negrita() { return fuente(Font.BOLD, 13); }
    public static Font pequena() { return fuente(Font.PLAIN, 12); }
    public static Font titulo() { return fuente(Font.BOLD, 22); }
    public static Font subtitulo() { return fuente(Font.BOLD, 15); }

    public static boolean usaFlatLaf() {
        return flatLaf;
    }

    private static void elegirFamilia() {
        List<String> disponibles = Arrays.asList(
                GraphicsEnvironment.getLocalGraphicsEnvironment().getAvailableFontFamilyNames());
        for (String f : new String[]{"Segoe UI", "Inter", "SF Pro Text", "Roboto", "Noto Sans", "Ubuntu", "DejaVu Sans"}) {
            if (disponibles.contains(f)) {
                familia = f;
                return;
            }
        }
    }

    public static void instalar() {
        elegirFamilia();
        try {
            Class<?> clase = Class.forName("com.formdev.flatlaf.FlatLightLaf");
            UIManager.setLookAndFeel((LookAndFeel) clase.getDeclaredConstructor().newInstance());
            flatLaf = true;
        } catch (ReflectiveOperationException | ClassCastException | javax.swing.UnsupportedLookAndFeelException e) {
            flatLaf = false;
            try {
                for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        UIManager.put("control", new ColorUIResource(FONDO));
                        UIManager.put("nimbusBase", new ColorUIResource(PRIMARIO));
                        UIManager.put("nimbusBlueGrey", new ColorUIResource(new Color(0xC9D2DF)));
                        UIManager.put("nimbusFocus", new ColorUIResource(BORDE_FOCO));
                        UIManager.put("nimbusSelectionBackground", new ColorUIResource(PRIMARIO));
                        UIManager.put("nimbusSelectedText", new ColorUIResource(Color.WHITE));
                        UIManager.put("text", new ColorUIResource(TEXTO));
                        UIManager.put("info", new ColorUIResource(SUPERFICIE));
                        UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
                java.util.logging.Logger.getLogger(Tema.class.getName()).warning("No se pudo instalar Nimbus: " + ex.getMessage());
            }
        }
        aplicarValores();
    }

    private static void aplicarValores() {
        FontUIResource base = new FontUIResource(normal());
        for (Object clave : UIManager.getLookAndFeelDefaults().keySet().toArray()) {
            if (clave != null && clave.toString().endsWith(".font")) {
                UIManager.put(clave, base);
            }
        }
        UIManager.put("defaultFont", base);
        UIManager.put("Panel.background", new ColorUIResource(FONDO));
        UIManager.put("OptionPane.background", new ColorUIResource(SUPERFICIE));
        UIManager.put("OptionPane.messageFont", base);
        UIManager.put("OptionPane.buttonFont", new FontUIResource(negrita()));
        UIManager.put("Table.rowHeight", 32);
        UIManager.put("Table.selectionBackground", new ColorUIResource(SELECCION));
        UIManager.put("Table.selectionForeground", new ColorUIResource(TEXTO));
        UIManager.put("Table.gridColor", new ColorUIResource(BORDE));
        UIManager.put("TableHeader.background", new ColorUIResource(new Color(0xEEF2F7)));
        UIManager.put("ToolTip.border", BorderFactory.createLineBorder(BORDE));
        UIManager.put("ScrollBar.width", 12);
        UIManager.put("TabbedPane.tabInsets", new InsetsUIResource(8, 16, 8, 16));
        if (flatLaf) {
            UIManager.put("Button.arc", RADIO);
            UIManager.put("Component.arc", RADIO);
            UIManager.put("TextComponent.arc", RADIO);
            UIManager.put("ScrollBar.thumbArc", 999);
            UIManager.put("ScrollBar.thumbInsets", new InsetsUIResource(2, 2, 2, 2));
            UIManager.put("Component.focusColor", new ColorUIResource(BORDE_FOCO));
            UIManager.put("Component.accentColor", new ColorUIResource(PRIMARIO));
            UIManager.put("Table.showHorizontalLines", true);
            UIManager.put("Table.showVerticalLines", false);
            UIManager.put("TitlePane.unifiedBackground", true);
        }
    }
}
