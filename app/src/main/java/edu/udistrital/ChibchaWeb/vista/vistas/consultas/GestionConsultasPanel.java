package edu.udistrital.ChibchaWeb.vista.vistas.consultas;

import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioConsultas;
import edu.udistrital.ChibchaWeb.vista.componentes.Componentes;
import edu.udistrital.ChibchaWeb.vista.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.navegacion.Vista;

import java.awt.BorderLayout;

/** CONS-001 Gestionar Consultas: Consultar Cliente, Consultar Distribuidor y Consultar Empleado. */
public class GestionConsultasPanel extends Vista {
    public GestionConsultasPanel(Navegador nav) {
        super(nav, "Consultas", "CONS-001 · Consulte la información básica y detallada de los perfiles.", Rutas.INICIO);
        PuertoConsultas servicio = nav.servicios().consultas();
        MenuOpciones menu = new MenuOpciones(3);
        menu.agregar("CC", "Consultar Cliente", servicio.soloPropio(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente.class)
                        ? "Consultar sus propios datos de cliente." : "Buscar clientes por ID, usuario, correo o teléfono.",
                "CONS-002", () -> nav.ir(Rutas.CONS_CLIENTES));
        if (servicio.puedeConsultarDistribuidores()) {
            menu.agregar("CD", "Consultar Distribuidor", servicio.soloPropio(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor.class)
                            ? "Consultar sus propios datos de distribuidor."
                            : "Buscar distribuidores por ID, usuario, correo o teléfono.",
                    "CONS-003", () -> nav.ir(Rutas.CONS_DISTRIBUIDORES));
        }
        if (servicio.puedeConsultarEmpleados()) {
            menu.agregar("CE", "Consultar Empleado", servicio.soloPropio(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Empleado.class)
                            ? "Consultar sus propios datos de empleado."
                            : "Buscar empleados por cédula, usuario, correo o teléfono.",
                    "CONS-004", () -> nav.ir(Rutas.CONS_EMPLEADOS));
        }
        getContenido().add(Componentes.desplazable(menu), BorderLayout.NORTH);
    }
}
