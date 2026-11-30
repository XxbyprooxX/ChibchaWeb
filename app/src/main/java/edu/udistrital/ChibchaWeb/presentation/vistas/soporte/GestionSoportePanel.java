package edu.udistrital.ChibchaWeb.presentation.vistas.soporte;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoTicket;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.NivelSoporte;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.presentation.componentes.TarjetaMetrica;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.GridLayout;

/**
 * TCK-001 Gestionar Soporte Técnico: identifica el rol y muestra la pantalla de soporte con la opción
 * Generar ticket (cliente) o Consultar tickets (personal de soporte técnico).
 */
public class GestionSoportePanel extends Vista {
    private final JPanel metricas = new JPanel(new GridLayout(1, 4, 16, 0));

    public GestionSoportePanel(Navegador nav) {
        super(nav, "Soporte Técnico", Sesion.rol() == Rol.CLIENTE
                ? "TCK-001 · Reporte novedades de sus sitios web y haga seguimiento a sus tickets."
                : "TCK-001 · Consulte, escale y resuelva los tickets enrutados por niveles de servicio.", Rutas.INICIO);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 22));
        cuerpo.setOpaque(false);
        metricas.setOpaque(false);
        cuerpo.add(metricas, BorderLayout.NORTH);
        MenuOpciones menu = new MenuOpciones(3);
        if (Sesion.rol() == Rol.CLIENTE) {
            menu.agregar("GT", "Generar ticket", "Reportar una falla o comportamiento anómalo en un sitio web.",
                    "TCK-002", () -> nav.ir(Rutas.TCK_GENERAR));
            menu.agregar("MT", "Mis tickets", "Seguimiento del estado, nivel y solución de sus tickets.",
                    "RF-23", () -> nav.ir(Rutas.TCK_MIS_TICKETS));
        } else {
            menu.agregar("CT", "Consultar tickets",
                    "Filtrar por fecha, estado, ID y nivel; escalar (TCK-004) o resolver (TCK-005).",
                    "TCK-003", () -> nav.ir(Rutas.TCK_CONSULTAR));
        }
        cuerpo.add(menu, BorderLayout.CENTER);
        getContenido().add(Componentes.desplazable(cuerpo), BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        metricas.removeAll();
        PuertoResumen a = nav.servicios().resumen();
        PuertoCatalogos catalogos = nav.servicios().catalogos();
        boolean cliente = Sesion.rol() == Rol.CLIENTE;
        long pendientes = a.tickets().stream().filter(t -> (!cliente || t.getReportante() == Sesion.persona())
                && t.getEstado() == EstadoTicket.PENDIENTE).count();
        metricas.add(new TarjetaMetrica("Pendientes", String.valueOf(pendientes), cliente ? "sus tickets abiertos"
                : "por atender", Tema.ERROR));
        Color[] colores = {Tema.INFO, Tema.ACENTO, Tema.PRIMARIO};
        for (NivelSoporte n : catalogos.niveles()) {
            long c = a.tickets().stream().filter(t -> (!cliente || t.getReportante() == Sesion.persona())
                    && t.getNivelActual() == n).count();
            metricas.add(new TarjetaMetrica(n.getNombre(), String.valueOf(c), n.getDescripcion(),
                    colores[n.getNumero() - 1]));
        }
        metricas.revalidate();
        metricas.repaint();
    }
}
