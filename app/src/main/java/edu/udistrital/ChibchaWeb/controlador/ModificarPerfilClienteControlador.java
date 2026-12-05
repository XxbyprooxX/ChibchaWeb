package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoModificarPerfilCliente;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoValidarDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ServicioPerfiles;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ModificarPerfilCliente;

import java.util.Objects;
import java.util.logging.Logger;

/**
 * Controlador de CLI-002 ({@code ModificarPerfilClientePanel}). «ACC-005 Validar Datos» lo pide la pantalla antes de
 * guardar ({@link #validar}); «Guardar Datos del Cliente» va a la Capa de Servicios ({@link ModificarPerfilCliente}),
 * que vuelve a validar contra PostgreSQL y guarda. Después deja el mismo cambio en la copia de la GUI (U2 = a), salvo
 * la contraseña: la GUI conserva el hash que tenía, así el inicio de sesión sigue tomando la cuenta de PostgreSQL
 * ({@code UsuariosEnTransicion}), que ya tiene la clave nueva con su sal.
 *
 * @trace CU-CLI-002 DA-CLI-002
 */
public class ModificarPerfilClienteControlador implements PuertoModificarPerfilCliente {
    private static final Logger LOG = Logger.getLogger(ModificarPerfilClienteControlador.class.getName());

    private final ModificarPerfilCliente modificar;
    private final PuertoValidarDatos validarDatos;
    private final ServicioPerfiles espejoGui;

    public ModificarPerfilClienteControlador(ModificarPerfilCliente modificar, PuertoValidarDatos validarDatos,
                                             ServicioPerfiles espejoGui) {
        this.modificar = Objects.requireNonNull(modificar, "modificar");
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.espejoGui = Objects.requireNonNull(espejoGui, "espejoGui");
    }

    /** «ACC-005 Validar Datos» («include») sobre la copia de la GUI, que tiene los ids de la pantalla. */
    @Override
    public ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir) {
        return validarDatos.validar(datos, rol, excluir);
    }

    @Override
    public void actualizarCliente(Cliente c, DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoModificacionPerfil r = modificar.modificarPerfilCliente(c.getNombreUsuario(), ValidacionMapper.aDatos(d));
        switch (r.codigo()) {
            case CAMBIOS_GUARDADOS -> reflejarEnLaGui(c, d);
            case ERROR_CONEXION_BD -> throw new ExcepcionBaseDatos(r.mensaje());
            default -> throw new ExcepcionNegocio(r.mensaje());
        }
    }

    /**
     * Ya guardado en PostgreSQL: un fallo aquí no puede mostrarse como «no se guardó». Una tarjeta con el mismo número
     * se reemplaza, como en el dominio ({@code Pagador.establecerTarjetaPredeterminada}).
     */
    private void reflejarEnLaGui(Cliente c, DatosPerfil d) {
        boolean incluyeCredencial = d.incluyeCredencial;
        try {
            d.incluyeCredencial = false;
            if (d.incluyeTarjeta) {
                c.getTarjetas().removeIf((TarjetaCredito t) -> t.getNumero().equals(d.numeroTarjeta));
            }
            espejoGui.actualizarCliente(c, d);
        } catch (ExcepcionBaseDatos | RuntimeException e) {
            LOG.warning("CLI-002 guardó en PostgreSQL pero no se pudo reflejar en la GUI: " + e.getMessage());
        } finally {
            d.incluyeCredencial = incluyeCredencial;
        }
    }
}
