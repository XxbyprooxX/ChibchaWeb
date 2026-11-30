package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilCliente;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.RegistroEnCurso;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarRegistroCliente;
import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCrearPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Cliente;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;

import java.util.Objects;
import java.util.function.Function;

/**
 * Adaptador de entrada de la GUI para ACC-004, uno por formulario de registro. Conserva el {@link RegistroEnCurso},
 * pasa los datos a la Capa de Servicios ({@link ValidarRegistroCliente}, {@link CrearPerfilCliente}) con la
 * verificación del correo que hizo ACC-006, y traduce el resultado a lo que entiende {@code CrearPerfilPanel}.
 *
 * @trace CU-ACC-004 DS-ACC-004
 */
public class CrearPerfilControlador implements PuertoCrearPerfil {
    private final ValidarRegistroCliente validarRegistro;
    private final CrearPerfilCliente crearPerfil;
    private final VerificacionesRecientes verificaciones;
    private final Function<String, Cliente> clientePorUsuario;
    private RegistroEnCurso registro = RegistroEnCurso.nuevo();

    public CrearPerfilControlador(ValidarRegistroCliente validarRegistro, CrearPerfilCliente crearPerfil,
                                  VerificacionesRecientes verificaciones, Function<String, Cliente> clientePorUsuario) {
        this.validarRegistro = Objects.requireNonNull(validarRegistro, "validarRegistro");
        this.crearPerfil = Objects.requireNonNull(crearPerfil, "crearPerfil");
        this.verificaciones = Objects.requireNonNull(verificaciones, "verificaciones");
        this.clientePorUsuario = Objects.requireNonNull(clientePorUsuario, "clientePorUsuario");
    }

    @Override
    public void nuevoRegistro() {
        registro = RegistroEnCurso.nuevo();
    }

    @Override
    public ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir) {
        return ValidacionMapper.aPantalla(validarRegistro.ejecutar(registro, ValidacionMapper.aSolicitud(datos, rol, excluir)));
    }

    @Override
    public boolean registroCerrado() {
        return registro.cerrado();
    }

    @Override
    public Cliente crearCliente(DatosPerfil datos) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoCrearPerfil r = crearPerfil.ejecutar(ValidacionMapper.aSolicitud(datos, Rol.CLIENTE, null),
                verificaciones.ultimaPara(datos.correo).orElse(null));
        if (r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (!r.exitoso()) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        return clientePorUsuario.apply(datos.nombreUsuario.trim());
    }
}
