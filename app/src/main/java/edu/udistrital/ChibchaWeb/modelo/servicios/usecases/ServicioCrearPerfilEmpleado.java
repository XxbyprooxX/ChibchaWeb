package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;

import java.util.Objects;

/**
 * CU-EMP-002 Crear Perfil Empleado ({@code ServicioPerfilEmpleado.crearPerfil} del modelo v15). «Capturar información»
 * → «ACC-005 Validar Datos» («include») → «¿Resultado?» → «Guardar credenciales en el almacén Usuario» → «Guardar datos
 * del empleado en el almacén Empleado». La cuenta recibe una sal nueva (RNF-07) y el rol asociado al área
 * ({@code AreaEmpleado.rolAsociado}); cuenta y empleado se guardan en una transacción.
 *
 * @trace CU-EMP-002 DA-EMP-002
 */
public class ServicioCrearPerfilEmpleado implements CrearPerfilEmpleado {
    static final String MENSAJE_CREADO = "El empleado %s fue registrado.";

    private final ValidarDatos validarDatos;
    private final EnsambladorPersona ensamblador;
    private final IRepositorioPersonas personas;
    private final GeneradorSal generadorSal;

    public ServicioCrearPerfilEmpleado(ValidarDatos validarDatos, CatalogosPerfil catalogos, IRepositorioPersonas personas,
                               GeneradorSal generadorSal) {
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.ensamblador = new EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas);
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    @Override
    public ResultadoCrearPerfil crearPerfilEmpleado(DatosPerfil datos) {
        try {
            return crear(SolicitudValidacion.alCrear(TipoPerfil.EMPLEADO, Objects.requireNonNull(datos, "datos")));
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-EMP-002/FE-2: «Error al conectar a la base de datos».
            return new ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoCrearPerfil crear(SolicitudValidacion solicitud) {
        ResultadoValidacion validacion = validarDatos.validarDatos(solicitud);
        if (validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            return new ResultadoCrearPerfil(CodigoCrearPerfil.ERROR_CONEXION_BD, validacion.mensaje());
        }
        if (!validacion.valido()) {
            // @trace CU-EMP-002/FE-1: «¿Resultado?» = False.
            return new ResultadoCrearPerfil(CodigoCrearPerfil.DATOS_NO_VALIDOS, validacion.mensaje());
        }
        Empleado empleado = (Empleado) ensamblador.ensamblar(solicitud).persona();
        Usuario cuenta = empleado.cuenta();
        cuenta.cambiarCredencial(solicitud.datos().credencial, generadorSal.generar());
        cuenta.asignarRol(empleado.area().rolAsociado());
        cuenta.activar();
        personas.guardar(empleado);
        return new ResultadoCrearPerfil(CodigoCrearPerfil.PERFIL_CREADO, MENSAJE_CREADO.formatted(empleado.nombreCompleto()));
    }
}
