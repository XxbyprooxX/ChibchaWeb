package edu.udistrital.ChibchaWeb.presentation.vistas.distribuidores;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.presentation.componentes.TarjetaMetrica;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GridLayout;

/** DIST-001 Gestionar Distribuidores y Comisiones. */
public class GestionDistribuidoresPanel extends Vista {
    private final JPanel metricas = new JPanel(new GridLayout(1, 3, 16, 0));

    public GestionDistribuidoresPanel(Navegador nav) {
        super(nav, "Distribuidores y Comisiones",
                "DIST-001 · Perfiles de distribuidores, clasificación Básico/Premium y cheques de comisión.", Rutas.INICIO);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 22));
        cuerpo.setOpaque(false);
        metricas.setOpaque(false);
        cuerpo.add(metricas, BorderLayout.NORTH);
        MenuOpciones menu = new MenuOpciones(2)
                .agregar("CD", "Crear Perfil Distribuidor", "Registrar un nuevo distribuidor autorizado.",
                        "DIST-002", () -> nav.ir(Rutas.DIST_CREAR))
                .agregar("MD", "Modificar Perfil Distribuidor", "Actualizar los datos de un distribuidor.",
                        "DIST-003", () -> nav.ir(Rutas.DIST_MODIFICAR))
                .agregar("ED", "Eliminar Perfil Distribuidor", "Retirar un distribuidor y sus credenciales.",
                        "DIST-004", () -> nav.ir(Rutas.DIST_ELIMINAR))
                .agregar("GC", "Generar Cheques por Comisiones",
                        "Clasificar (DIST-007), calcular la comisión (DIST-006) y emitir el cheque.",
                        "DIST-005", () -> nav.ir(Rutas.DIST_CHEQUES));
        cuerpo.add(menu, BorderLayout.CENTER);
        getContenido().add(Componentes.desplazable(cuerpo), BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        metricas.removeAll();
        PuertoResumen a = nav.servicios().resumen();
        PuertoCatalogos catalogos = nav.servicios().catalogos();
        metricas.add(new TarjetaMetrica("Distribuidores", String.valueOf(a.distribuidores().size()), "registrados", Tema.PRIMARIO));
        for (CategoriaDistribuidor c : catalogos.categorias()) {
            long n = a.distribuidores().stream().filter(d -> d.getCategoria() == c).count();
            String rango = c.getVentasActivasMaximas() == Integer.MAX_VALUE
                    ? "más de " + (c.getVentasActivasMinimas() - 1) + " ventas activas"
                    : "hasta " + c.getVentasActivasMaximas() + " ventas activas";
            metricas.add(new TarjetaMetrica(c.getNombre() + " · " + Formatos.porcentaje(c.getPorcentajeComision()),
                    String.valueOf(n), rango, c.getCodigo().equals("PREMIUM") ? Tema.ACENTO : Tema.EXITO));
        }
        metricas.revalidate();
        metricas.repaint();
    }
}
