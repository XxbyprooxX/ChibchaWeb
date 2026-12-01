package edu.udistrital.ChibchaWeb.vista.vistas.distribuidores;

import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.componentes.FormularioPerfil;
import edu.udistrital.ChibchaWeb.vista.componentes.Insignia;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.VistaModificarPerfil;

import java.util.List;

/** DIST-003 Modificar Perfil Distribuidor. */
public class ModificarDistribuidorPanel extends VistaModificarPerfil<Distribuidor> {
    private final PuertoModificarPerfilDistribuidor servicio;

    public ModificarDistribuidorPanel(Navegador nav) {
        super(nav, "Modificar Perfil Distribuidor", "DIST-003 · Seleccione el distribuidor y elija la información a cambiar.",
                Rutas.DISTRIBUIDORES, "Distribuidores", "MD", FormularioPerfil.Modo.EDITAR_DISTRIBUIDOR);
        this.servicio = nav.servicios().modificarPerfilDistribuidor();
    }

    static ModeloTabla<Distribuidor> modeloDistribuidores() {
        return new ModeloTabla<Distribuidor>()
                .columna("ID", Distribuidor::getCodigoDistribuidor)
                .columna("Razón social", Distribuidor::getNombreCompleto)
                .columna("Ventas activas", Long.class, Distribuidor::getVentasActivas)
                .columna("Categoría", d -> new Insignia(d.getCategoria().getNombre(),
                        Insignia.tonoPara(d.getCategoria().getNombre())));
    }

    @Override
    protected ModeloTabla<Distribuidor> columnas() {
        return modeloDistribuidores();
    }

    @Override
    protected List<Distribuidor> cargarLista() {
        try {
            return servicio.distribuidores();
        } catch (ExcepcionBaseDatos ex) {
            Mensajes.errorBaseDatos(this, ex.getMessage());
            return List.of();
        }
    }

    @Override
    protected Rol rolValidacion(Distribuidor persona) {
        return Rol.DISTRIBUIDOR;
    }

    @Override
    protected void actualizar(Distribuidor persona, DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio {
        servicio.actualizarDistribuidor(persona, datos);
    }

    @Override
    protected String nombreEntidad() {
        return "distribuidor";
    }
}
