package edu.udistrital.ChibchaWeb.presentation.vistas.clientes;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.EstadoSolicitudEliminacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Sesion;
import edu.udistrital.ChibchaWeb.presentation.componentes.Componentes;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.MenuOpciones;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelTarjeta;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.presentation.navegacion.Vista;

import javax.swing.JPanel;
import java.awt.BorderLayout;

/** CLI-001 Gestionar Perfil Cliente: Modificar Perfil, Ordenar Eliminación y Solicitudes de Eliminación. */
public class GestionClientePanel extends Vista {
    private final PanelDetalle resumen = new PanelDetalle(4);
    private final PanelTarjeta tarjetaResumen = new PanelTarjeta(new BorderLayout());

    public GestionClientePanel(Navegador nav) {
        super(nav, "Gestión del Cliente", "CLI-001 · Seleccione la operación que desea realizar sobre el perfil.",
                Rutas.INICIO);
        JPanel cuerpo = new JPanel(new BorderLayout(0, 20));
        cuerpo.setOpaque(false);
        MenuOpciones menu = new MenuOpciones(3);
        if (Sesion.rol() == Rol.CLIENTE) {
            tarjetaResumen.add(Componentes.cabeceraSeccion("Mi perfil", "Datos registrados actualmente", null),
                    BorderLayout.NORTH);
            tarjetaResumen.add(resumen, BorderLayout.CENTER);
            cuerpo.add(tarjetaResumen, BorderLayout.NORTH);
            menu.agregar("MP", "Modificar Perfil", "Editar datos personales, ubicación, paquete y modo de pago.",
                    "CLI-002", () -> nav.ir(Rutas.CLI_MODIFICAR));
            menu.agregar("OE", "Ordenar Eliminación de Perfil",
                    "Solicitar al administrador la eliminación definitiva de su perfil.", "CLI-004",
                    () -> nav.ir(Rutas.CLI_ORDENAR_ELIMINACION));
        }
        if (Sesion.rol() == Rol.ADMINISTRADOR) {
            menu.agregar("SE", "Solicitudes de Eliminación",
                    "Revisar y atender las solicitudes de eliminación enviadas por los clientes.", "CLI-003",
                    () -> nav.ir(Rutas.CLI_SOLICITUDES));
        }
        cuerpo.add(menu, BorderLayout.CENTER);
        getContenido().add(Componentes.desplazable(cuerpo), BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        if (Sesion.persona() instanceof Cliente c) {
            resumen.limpiar();
            resumen.dato("Nombre", c.getNombreCompleto())
                    .dato("Identificación", c.getTipoIdentificacion().getCodigo() + " " + c.getIdentificacion())
                    .dato("Correo", c.getCorreo())
                    .dato("Teléfono", c.getTelefono())
                    .dato("Paquete", c.getPlan() == null ? "—" : c.getPlan().getNombre())
                    .dato("Plan de pago", c.getPeriodoPago() == null ? "—" : c.getPeriodoPago().getNombre())
                    .dato("Tarjeta", c.getTarjetaPredeterminada() == null ? "—" : c.getTarjetaPredeterminada().toString());
            boolean pendiente = nav.servicios().resumen().solicitudesEliminacion().stream()
                    .anyMatch(s -> s.getSolicitante() == c && s.getEstado() == EstadoSolicitudEliminacion.PENDIENTE);
            resumen.dato("Estado del perfil", pendiente
                    ? new Insignia("Eliminación pendiente", Insignia.Tono.ADVERTENCIA)
                    : new Insignia("Activo", Insignia.Tono.EXITO));
            resumen.terminar();
        }
    }
}
