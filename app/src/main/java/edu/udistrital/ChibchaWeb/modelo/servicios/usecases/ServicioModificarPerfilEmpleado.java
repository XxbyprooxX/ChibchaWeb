package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoModificacionPerfil.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.GeneradorSal;

import java.util.Objects;
import java.util.Optional;

/**
 * CU-EMP-003 Modificar Perfil Empleado ({@code ServicioPerfilEmpleado.modificarPerfil} del modelo v15). «Capturar
 * datos» → «ACC-005 Validar Datos» («include») → «¿Resultado?» → «Actualizar datos en el almacén Empleado». Por la
 * decisión V1 = a aplica lo que deja editar la GUI presentada: datos personales, usuario, contraseña (opcional),
 * código, área y nivel de soporte; al cambiar de área la cuenta recibe el rol del área nueva.
 *
 * @trace CU-EMP-003 DA-EMP-003
 */
public class ServicioModificarPerfilEmpleado implements ModificarPerfilEmpleado {
    static final String MENSAJE_SIN_EMPLEADO = "No se encontró el perfil del empleado seleccionado.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final CatalogosPerfil catalogos;
    private final ValidarDatos validarDatos;
    private final GeneradorSal generadorSal;

    public ServicioModificarPerfilEmpleado(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, CatalogosPerfil catalogos,
                                   ValidarDatos validarDatos, GeneradorSal generadorSal) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.catalogos = Objects.requireNonNull(catalogos, "catalogos");
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    /** @param nombreUsuario cuenta del empleado elegido en la lista (los ids de la GUI no son los de PostgreSQL) */
    @Override
    public ResultadoModificacionPerfil modificarPerfilEmpleado(String nombreUsuario, DatosPerfil datos) {
        try {
            return modificar(Objects.requireNonNullElse(nombreUsuario, ""), Objects.requireNonNull(datos, "datos"));
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-EMP-003/FE-2: «Error al conectar a la base de datos».
            return new ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoModificacionPerfil modificar(String nombreUsuario, DatosPerfil datos) {
        Optional<Empleado> encontrado = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Empleado.class::isInstance).map(Empleado.class::cast);
        if (encontrado.isEmpty()) {
            return new ResultadoModificacionPerfil(Codigo.PERFIL_NO_ENCONTRADO, MENSAJE_SIN_EMPLEADO);
        }
        Empleado empleado = encontrado.get();
        ResultadoValidacion validacion = validarDatos.validarDatos(
                SolicitudValidacion.alModificar(TipoPerfil.EMPLEADO, datos, empleado.id().orElse(null)));
        if (validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            return new ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, validacion.mensaje());
        }
        if (!validacion.valido()) {
            // @trace CU-EMP-003/FE-1: «¿Resultado?» = False.
            return new ResultadoModificacionPerfil(Codigo.DATOS_NO_VALIDOS, validacion.mensaje());
        }
        AplicadorDatosPerfil.aplicarDatosPersonales(empleado, datos, catalogos);
        // @trace CU-EMP-003/FA-1 (V1 = a): usuario y, si la trae, contraseña nueva con sal nueva (RNF-07).
        AplicadorDatosPerfil.aplicarCuenta(empleado.cuenta(), datos, generadorSal);
        aplicarDatosLaborales(empleado, datos);
        personas.guardar(empleado);
        return new ResultadoModificacionPerfil(Codigo.CAMBIOS_GUARDADOS, "");
    }

    /** @trace CU-EMP-003/FA-2 (V1 = a): código, área (con su rol) y nivel de soporte. */
    private void aplicarDatosLaborales(Empleado empleado, DatosPerfil d) {
        AreaEmpleado area = catalogos.areas().buscarPorCodigo(d.codigoArea)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el área " + d.codigoArea + "."));
        NivelSoporte nivel = d.numeroNivelSoporte == null ? null
                : catalogos.niveles().buscarPorNumero(d.numeroNivelSoporte)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el nivel de soporte " + d.numeroNivelSoporte + "."));
        empleado.cambiarDatosLaborales(d.codigoEmpleado, area, nivel);
        empleado.cuenta().asignarRol(area.rolAsociado());
    }
}
