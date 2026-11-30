package edu.udistrital.ChibchaWeb.presentation.navegacion;

import edu.udistrital.ChibchaWeb.presentation.puertos.ServiciosPresentacion;

import javax.swing.JPanel;
import java.awt.CardLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;

/** Gestor de vistas basado en CardLayout: permite alternar entre todas las pantallas sin cerrar la ventana. */
public class Navegador {
    private final CardLayout tarjetas = new CardLayout();
    private final JPanel contenedor = new JPanel(tarjetas);
    private final Map<String, Vista> vistas = new HashMap<>();
    private final List<Consumer<Vista>> oyentes = new ArrayList<>();
    private final ServiciosPresentacion servicios;
    private Vista actual;

    public Navegador(ServiciosPresentacion servicios) {
        this.servicios = servicios;
        contenedor.setOpaque(false);
    }

    /** Puertos que las vistas usan en lugar de crear servicios (ADR-003). */
    public ServiciosPresentacion servicios() {
        return servicios;
    }

    public JPanel getContenedor() {
        return contenedor;
    }

    public void registrar(String ruta, Vista vista) {
        vistas.put(ruta, vista);
        vista.setRuta(ruta);
        contenedor.add(vista, ruta);
    }

    public boolean existe(String ruta) {
        return vistas.containsKey(ruta);
    }

    public void ir(String ruta) {
        Vista v = vistas.get(ruta);
        if (v == null) {
            return;
        }
        actual = v;
        v.alMostrar();
        tarjetas.show(contenedor, ruta);
        oyentes.forEach(o -> o.accept(v));
    }

    public Vista getActual() {
        return actual;
    }

    public void alCambiar(Consumer<Vista> oyente) {
        oyentes.add(oyente);
    }
}
