package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoEliminarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoEliminacionDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.EliminarPerfilDistribuidor;

import java.util.List;
import java.util.Objects;

/**
 * Controlador de DIST-004 ({@code EliminarDistribuidorPanel}). La lista sale de la copia de la GUI; «Eliminar perfil»
 * va a la Capa de Servicios ({@link EliminarPerfilDistribuidor}) y, si se borró, el distribuidor y su cuenta salen
 * también de la GUI (T3 = a). «Cancelar» es de la pantalla.
 *
 * @trace CU-DIST-004 DA-DIST-004
 */
public class EliminarPerfilDistribuidorControlador implements PuertoEliminarPerfilDistribuidor {
    private final EliminarPerfilDistribuidor eliminar;
    private final ServicioPerfiles listaGui;
    private final AlmacenDatos almacen;

    public EliminarPerfilDistribuidorControlador(EliminarPerfilDistribuidor eliminar, ServicioPerfiles listaGui,
                                                 AlmacenDatos almacen) {
        this.eliminar = Objects.requireNonNull(eliminar, "eliminar");
        this.listaGui = Objects.requireNonNull(listaGui, "listaGui");
        this.almacen = Objects.requireNonNull(almacen, "almacen");
    }

    /** «Mostrar lista de distribuidores con opción Seleccionar». */
    @Override
    public List<Distribuidor> distribuidores() throws ExcepcionBaseDatos {
        return listaGui.distribuidores();
    }

    @Override
    public void eliminarDistribuidor(Distribuidor ds) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoEliminacionDistribuidor r = eliminar.eliminarPerfilDistribuidor(ds.getNombreUsuario());
        switch (r.codigo()) {
            case PERFIL_ELIMINADO -> {
                almacen.distribuidores.remove(ds);
                almacen.usuarios.remove(ds.getUsuario());
            }
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            default -> throw new ExcepcionNegocio(r.mensaje());
        }
    }
}
