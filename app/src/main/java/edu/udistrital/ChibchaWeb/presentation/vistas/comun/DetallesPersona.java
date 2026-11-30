package edu.udistrital.ChibchaWeb.presentation.vistas.comun;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Empleado;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.TarjetaCredito;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.componentes.Insignia;
import edu.udistrital.ChibchaWeb.presentation.componentes.PanelDetalle;

/** Rellena un {@link PanelDetalle} con los datos básicos o detallados de cualquier perfil. */
public final class DetallesPersona {
    private DetallesPersona() {
    }

    public static void basicos(PanelDetalle p, Persona persona) {
        p.seccion("Datos básicos")
                .dato("Nombre", persona.getNombreCompleto())
                .dato("Identificación", persona.getTipoIdentificacion().getCodigo() + " " + persona.getIdentificacion())
                .dato("Usuario", persona.getNombreUsuario())
                .dato("Correo", persona.getCorreo())
                .dato("Teléfono", persona.getTelefono());
        if (persona instanceof Empleado e) {
            p.dato("ID empleado", e.getCodigoEmpleado())
                    .dato("Área / rol", e.getArea() == null ? "Administración" : e.getArea().getNombre());
        }
        if (persona instanceof Distribuidor d) {
            p.dato("ID distribuidor", d.getCodigoDistribuidor())
                    .dato("Categoría", new Insignia(d.getCategoria().getNombre(),
                            Insignia.tonoPara(d.getCategoria().getNombre())));
        }
        if (persona instanceof Cliente c) {
            p.dato("Paquete", c.getPlan() == null ? "—" : c.getPlan().getNombre());
        }
    }

    public static void detallados(PanelDetalle p, Persona persona) {
        basicos(p, persona);
        p.seccion("Ubicación y cuenta")
                .dato("Dirección", persona.getDireccion().toString())
                .dato("Código postal", persona.getDireccion().getCodigoPostal())
                .dato("Estado de la cuenta", persona.getUsuario() == null ? "—"
                        : persona.getUsuario().getEstadoCuenta().getEtiqueta())
                .dato("Último acceso", persona.getUsuario() == null ? "—"
                        : Formatos.fechaHora(persona.getUsuario().getFechaUltimoAcceso()))
                .dato("Perfil creado", Formatos.fechaHora(persona.getFechaCreacion()));
        if (persona instanceof Cliente c) {
            p.seccion("Servicio y pago")
                    .dato("Plan de pago", c.getPeriodoPago() == null ? "—" : c.getPeriodoPago().getNombre())
                    .dato("Precio mensual", c.getPlan() == null ? "—" : Formatos.moneda(c.getPlan().getPrecioMensual()))
                    .dato("Sitios web", String.valueOf(c.getSitiosWeb().size()))
                    .dato("Dominios", String.valueOf(c.getDominios().size()));
            for (TarjetaCredito t : c.getTarjetas()) {
                p.dato(t.isPredeterminada() ? "Tarjeta predeterminada" : "Tarjeta", t + " · vence " + t.getVencimiento());
            }
        }
        if (persona instanceof Distribuidor d) {
            p.seccion("Comercial")
                    .dato("Ventas totales", String.valueOf(d.getVentas().size()))
                    .dato("Ventas activas", String.valueOf(d.getVentasActivas()))
                    .dato("Porcentaje de comisión", Formatos.porcentaje(d.getCategoria().getPorcentajeComision()))
                    .dato("Tarjeta registrada", d.getTarjetaPredeterminada() == null ? "—"
                            : d.getTarjetaPredeterminada().toString());
        }
        if (persona instanceof Empleado e && e.getNivelSoporte() != null) {
            p.seccion("Soporte técnico")
                    .dato("Nivel de soporte", e.getNivelSoporte().getNombre())
                    .dato("Responsabilidad", e.getNivelSoporte().getDescripcion());
        }
    }
}
