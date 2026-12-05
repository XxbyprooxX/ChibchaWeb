package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoModificarPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilDistribuidor;

import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

/**
 * Controlador de DIST-003 ({@code ModificarDistribuidorPanel}). La lista de distribuidores sale de la copia de la GUI,
 * que el espejo mantiene al día (T3 = a). «Actualizar datos en el almacén Distribuidor» va a la Capa de Servicios
 * ({@link ModificarPerfilDistribuidor}); después el mismo cambio se deja en la GUI, salvo la contraseña (la cuenta se
 * sigue resolviendo por PostgreSQL, como en CLI-002 y EMP-003).
 *
 * @trace CU-DIST-003 DA-DIST-003
 */
public class ModificarPerfilDistribuidorControlador implements PuertoModificarPerfilDistribuidor {
    private static final Logger LOG = Logger.getLogger(ModificarPerfilDistribuidorControlador.class.getName());

    private final ModificarPerfilDistribuidor modificar;
    private final ServicioPerfiles espejoGui;

    public ModificarPerfilDistribuidorControlador(ModificarPerfilDistribuidor modificar, ServicioPerfiles espejoGui) {
        this.modificar = Objects.requireNonNull(modificar, "modificar");
        this.espejoGui = Objects.requireNonNull(espejoGui, "espejoGui");
    }

    /** «Mostrar lista de distribuidores con opción Seleccionar». */
    @Override
    public List<Distribuidor> distribuidores() throws ExcepcionBaseDatos {
        return espejoGui.distribuidores();
    }

    @Override
    public void actualizarDistribuidor(Distribuidor ds, DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoModificacionPerfil r = modificar.modificarPerfilDistribuidor(ds.getNombreUsuario(), ValidacionMapper.aDatos(d));
        switch (r.codigo()) {
            case CAMBIOS_GUARDADOS -> reflejarEnLaGui(ds, d);
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            default -> throw new ExcepcionNegocio(r.mensaje());
        }
    }

    /** Ya guardado en PostgreSQL: un fallo aquí no se informa como «no se guardó». */
    private void reflejarEnLaGui(Distribuidor ds, DatosPerfil d) {
        boolean incluyeCredencial = d.incluyeCredencial;
        try {
            d.incluyeCredencial = false;
            espejoGui.actualizarDistribuidor(ds, d);
        } catch (ExcepcionBaseDatos | RuntimeException ex) {
            LOG.warning("DIST-003 guardó en PostgreSQL pero no se pudo reflejar en la GUI: " + ex.getMessage());
        } finally {
            d.incluyeCredencial = incluyeCredencial;
        }
    }
}
