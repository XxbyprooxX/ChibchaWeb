package edu.udistrital.ChibchaWeb.vista.vistas.pagos;

import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import java.awt.BorderLayout;

/** PAG-001 Gestionar Pagos y Facturación. */
public class GestionPagosPanel extends Vista {
    public GestionPagosPanel(Navegador nav) {
        super(nav, "Pagos y Facturación", "PAG-001 · Cobros de hosting y registro de cobros a distribuidores.", Rutas.INICIO);
        MenuOpciones menu = new MenuOpciones(3)
                .agregar("CP", "Cargar Pago a Tarjeta de Crédito",
                        "Cobrar a un cliente o distribuidor con VISA, MASTERCARD o DINERS.", "PAG-002",
                        () -> nav.ir(Rutas.PAG_CARGAR))
                .agregar("HC", "Historial de cobros", "Consultar los cargos aprobados y rechazados por la franquicia.",
                        "RF-16 · RF-17", () -> nav.ir(Rutas.PAG_HISTORIAL));
        getContenido().add(Componentes.desplazable(menu), BorderLayout.NORTH);
    }
}
