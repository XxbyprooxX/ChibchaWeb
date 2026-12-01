package edu.udistrital.ChibchaWeb.vista.vistas.distribuidores;

import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.puertos.*;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.vista.componentes.Mensajes;
import edu.udistrital.ChibchaWeb.vista.componentes.ModeloTabla;
import edu.udistrital.ChibchaWeb.vista.navegacion.Navegador;
import edu.udistrital.ChibchaWeb.vista.navegacion.Rutas;
import edu.udistrital.ChibchaWeb.vista.vistas.comun.VistaEliminarPerfil;

import java.util.List;

/** DIST-004 Eliminar Perfil Distribuidor. */
public class EliminarDistribuidorPanel extends VistaEliminarPerfil<Distribuidor> {
    private final PuertoEliminarPerfilDistribuidor servicio;

    public EliminarDistribuidorPanel(Navegador nav) {
        super(nav, "Eliminar Perfil Distribuidor", "DIST-004 · Seleccione el distribuidor cuyo perfil desea eliminar.",
                Rutas.DISTRIBUIDORES, "Distribuidores", "ED");
        this.servicio = nav.servicios().eliminarPerfilDistribuidor();
    }

    @Override
    protected ModeloTabla<Distribuidor> columnas() {
        return ModificarDistribuidorPanel.modeloDistribuidores();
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
    protected void eliminar(Distribuidor persona) throws ExcepcionBaseDatos, ExcepcionNegocio {
        servicio.eliminarDistribuidor(persona);
    }
}
