package edu.udistrital.ChibchaWeb.presentation.principal;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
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
import java.awt.GridLayout;
import java.math.BigDecimal;

/** Ventana principal tras iniciar sesión: indicadores del rol y accesos a los módulos habilitados. */
public class PanelInicio extends Vista {
    private final JPanel metricas = new JPanel(new GridLayout(1, 4, 16, 0));
    private final PuertoResumen almacen;

    public PanelInicio(Navegador nav) {
        super(nav, "Inicio", "", null);
        this.almacen = nav.servicios().resumen();
        getEncabezado().setDescripcion("Bienvenido(a), " + Sesion.persona().getNombreCompleto()
                + ". Estos son los módulos habilitados para su perfil.");
        JPanel cuerpo = new JPanel(new BorderLayout(0, 24));
        cuerpo.setOpaque(false);
        metricas.setOpaque(false);
        cuerpo.add(metricas, BorderLayout.NORTH);

        JPanel accesos = new JPanel(new BorderLayout());
        accesos.setOpaque(false);
        accesos.add(Componentes.cabeceraSeccion("Accesos rápidos", "Seleccione un módulo para comenzar", null),
                BorderLayout.NORTH);
        MenuOpciones menu = new MenuOpciones(3);
        for (Modulo m : Modulo.values()) {
            if (m != Modulo.INICIO && m.permite(Sesion.rol())) {
                menu.agregar(m.getSigla(), m.getTitulo(), m.getDescripcion(), "MÓDULO", () -> nav.ir(Rutas.rutaDe(m)));
            }
        }
        accesos.add(menu, BorderLayout.CENTER);
        cuerpo.add(accesos, BorderLayout.CENTER);
        getContenido().add(Componentes.desplazable(cuerpo), BorderLayout.CENTER);
    }

    @Override
    public void alMostrar() {
        metricas.removeAll();
        Rol rol = Sesion.rol();
        Persona p = Sesion.persona();
        if (rol == Rol.CLIENTE && p instanceof Cliente c) {
            metricas.add(new TarjetaMetrica("Plan de hosting", c.getPlan() == null ? "—" : c.getPlan().getNombre(),
                    c.getPeriodoPago() == null ? "" : "Pago " + c.getPeriodoPago().getNombre().toLowerCase(), Tema.PRIMARIO));
            metricas.add(new TarjetaMetrica("Sitios web", String.valueOf(c.getSitiosWeb().size()), "activos", Tema.EXITO));
            metricas.add(new TarjetaMetrica("Dominios", String.valueOf(c.getDominios().size()), "registrados", Tema.ACENTO));
            long abiertos = almacen.tickets().stream().filter(t -> t.getReportante() == c
                    && t.getEstado() == EstadoTicket.PENDIENTE).count();
            metricas.add(new TarjetaMetrica("Tickets abiertos", String.valueOf(abiertos), "en atención", Tema.ERROR));
        } else if (rol == Rol.DISTRIBUIDOR && p instanceof Distribuidor d) {
            metricas.add(new TarjetaMetrica("Categoría", d.getCategoria().getNombre(),
                    "Comisión " + Formatos.porcentaje(d.getCategoria().getPorcentajeComision()), Tema.ACENTO));
            metricas.add(new TarjetaMetrica("Ventas activas", String.valueOf(d.getVentasActivas()),
                    "de " + d.getVentas().size() + " ventas", Tema.EXITO));
            BigDecimal total = d.getVentas().stream().filter(v -> v.getEstado() == EstadoVenta.ACTIVA)
                    .map(Venta::getValor).reduce(BigDecimal.ZERO, BigDecimal::add);
            metricas.add(new TarjetaMetrica("Valor ventas activas", Formatos.moneda(total), "base de comisión", Tema.PRIMARIO));
            long cheques = almacen.cheques().stream().filter(ch -> ch.getBeneficiario() == d).count();
            metricas.add(new TarjetaMetrica("Cheques recibidos", String.valueOf(cheques), "comisiones pagadas", Tema.INFO));
        } else if (rol == Rol.SOPORTE) {
            long pendientes = almacen.tickets().stream().filter(t -> t.getEstado() == EstadoTicket.PENDIENTE).count();
            metricas.add(new TarjetaMetrica("Tickets pendientes", String.valueOf(pendientes), "todos los niveles", Tema.ERROR));
            for (int n = 1; n <= 3; n++) {
                int nivel = n;
                long c = almacen.tickets().stream().filter(t -> t.getNivelActual().getNumero() == nivel
                        && t.getEstado() == EstadoTicket.PENDIENTE).count();
                metricas.add(new TarjetaMetrica("Nivel " + n, String.valueOf(c), "pendientes",
                        n == 1 ? Tema.INFO : n == 2 ? Tema.ACENTO : Tema.PRIMARIO));
            }
        } else {
            metricas.add(new TarjetaMetrica("Clientes", String.valueOf(almacen.clientes().size()), "perfiles registrados", Tema.PRIMARIO));
            metricas.add(new TarjetaMetrica("Distribuidores", String.valueOf(almacen.distribuidores().size()),
                    almacen.distribuidores().stream().filter(d -> d.getCategoria().getCodigo().equals("PREMIUM")).count()
                            + " Premium", Tema.ACENTO));
            metricas.add(new TarjetaMetrica("Empleados", String.valueOf(almacen.empleados().size()), "en 3 áreas", Tema.EXITO));
            long solicitudes = almacen.solicitudesEliminacion().stream()
                    .filter(s -> s.getEstado() == EstadoSolicitudEliminacion.PENDIENTE).count();
            long aprobados = almacen.cargos().stream().filter(c -> c.getEstado() == EstadoCargo.APROBADO).count();
            metricas.add(rol == Rol.ADMINISTRADOR
                    ? new TarjetaMetrica("Solicitudes de eliminación", String.valueOf(solicitudes), "pendientes", Tema.ERROR)
                    : new TarjetaMetrica("Cobros aprobados", String.valueOf(aprobados), "registrados", Tema.ERROR));
        }
        metricas.revalidate();
        metricas.repaint();
    }
}
