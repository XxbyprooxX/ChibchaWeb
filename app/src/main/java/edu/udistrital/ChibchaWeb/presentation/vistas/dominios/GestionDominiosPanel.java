package edu.udistrital.ChibchaWeb.presentation.vistas.dominios;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Dominio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.presentation.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.time.LocalDate;

/** DOM-001 Gestionar Dominios: Solicitar Registro de Dominio y Transferir Dominio Existente. */
public class GestionDominiosPanel extends Vista {
    private final ModeloTabla<Dominio> modelo = new ModeloTabla<Dominio>()
            .columna("Dominio", Dominio::getUrl)
            .columna("Origen", d -> d.getOrigen().getEtiqueta())
            .columna("Registrado", d -> Formatos.fecha(d.getFechaRegistro()))
            .columna("Vence", d -> Formatos.fecha(d.getFechaVencimiento()))
            .columna("Estado", d -> d.getFechaVencimiento().isBefore(LocalDate.now().plusMonths(1))
                    ? new Insignia("Por vencer", Insignia.Tono.ADVERTENCIA) : new Insignia("Vigente", Insignia.Tono.EXITO));

    public GestionDominiosPanel(Navegador nav) {
        super(nav, "Dominios", "DOM-001 · Gestione el registro y la transferencia de sus dominios.", Rutas.INICIO);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 20));
        cuerpo.setOpaque(false);
        MenuOpciones menu = new MenuOpciones(3)
                .agregar("RD", "Solicitar Registro de Dominio",
                        "Proponga tres URL; se genera un XML y se envía al registrador.", "DOM-002",
                        () -> nav.ir(Rutas.DOM_REGISTRO))
                .agregar("TD", "Transferir Dominio Existente",
                        "Traiga a ChibchaWeb un dominio registrado con otro proveedor.", "DOM-003",
                        () -> nav.ir(Rutas.DOM_TRANSFERIR))
                .agregar("MS", "Mis solicitudes", "Estado de las solicitudes enviadas al registrador externo.",
                        "RF-18 · RF-20", () -> nav.ir(Rutas.DOM_SOLICITUDES));
        cuerpo.add(menu, BorderLayout.NORTH);
        PanelTarjeta tarjeta = new PanelTarjeta(new BorderLayout(0, 10));
        tarjeta.add(Componentes.cabeceraSeccion("Mis dominios", "Dominios asociados a su cuenta", null), BorderLayout.NORTH);
        tarjeta.add(Componentes.envolverTabla(Componentes.tabla(modelo)), BorderLayout.CENTER);
        cuerpo.add(tarjeta, BorderLayout.CENTER);
        getContenido().add(cuerpo, BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        modelo.setDatos(((Cliente) Sesion.persona()).getDominios());
    }
}
