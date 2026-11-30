package edu.udistrital.ChibchaWeb;

import edu.udistrital.ChibchaWeb.presentation.principal.VentanaPrincipal;
import edu.udistrital.ChibchaWeb.presentation.simulado.ServiciosSimulados;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.SwingUtilities;

/**
 * Composition root de ChibchaWeb: crea las implementaciones concretas y abre la interfaz Swing (ADR-003).
 * Mientras dure la migración, los puertos de las pantallas los implementan los servicios simulados
 * de {@code presentation.simulado}; cada CU migrado los reemplaza por su interactor (docs/plan-migracion-gui.md).
 */
public final class App {
    private App() {
    }

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> {
            Tema.instalar();
            VentanaPrincipal ventana = new VentanaPrincipal(new ServiciosSimulados());
            ventana.setVisible(true);
        });
    }
}
