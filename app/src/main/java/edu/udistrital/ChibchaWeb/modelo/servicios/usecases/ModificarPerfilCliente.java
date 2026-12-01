package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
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
 * CU-CLI-002 Modificar Perfil Cliente ({@code ServicioPerfilCliente.modificarPerfil} del modelo v15). «Capturar datos
 * modificados» → «ACC-005 Validar Datos» («include») → «¿Datos Válidos?» → «Guardar Datos del Cliente en la Base de
 * Datos». Por la decisión U1 = a aplica lo que deja editar la GUI presentada: datos personales, usuario, contraseña
 * (opcional), paquete y plan de pago, y una tarjeta nueva (opcional), que pasa a ser la predeterminada.
 *
 * @trace CU-CLI-002 DA-CLI-002
 */
public class ModificarPerfilCliente {
    static final String MENSAJE_SIN_CLIENTE = "No se encontró el perfil de cliente de la sesión.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final CatalogosPerfil catalogos;
    private final ValidarDatos validarDatos;
    private final GeneradorSal generadorSal;

    public ModificarPerfilCliente(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, CatalogosPerfil catalogos,
                                  ValidarDatos validarDatos, GeneradorSal generadorSal) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.catalogos = Objects.requireNonNull(catalogos, "catalogos");
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
        this.generadorSal = Objects.requireNonNull(generadorSal, "generadorSal");
    }

    /** @param nombreUsuario cuenta del cliente en sesión (los ids de la GUI no son los de PostgreSQL) */
    public ResultadoModificacionPerfil ejecutar(String nombreUsuario, DatosPerfil datos) {
        try {
            return modificar(Objects.requireNonNullElse(nombreUsuario, ""), Objects.requireNonNull(datos, "datos"));
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-CLI-002/FE-2: «Error al conectar a la base de datos».
            return new ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoModificacionPerfil modificar(String nombreUsuario, DatosPerfil datos) {
        Optional<Cliente> encontrado = usuarios.buscarPorNombreUsuario(nombreUsuario).flatMap(personas::buscarPorCuenta)
                .filter(Cliente.class::isInstance).map(Cliente.class::cast);
        if (encontrado.isEmpty()) {
            return new ResultadoModificacionPerfil(Codigo.CLIENTE_NO_ENCONTRADO, MENSAJE_SIN_CLIENTE);
        }
        Cliente cliente = encontrado.get();
        ResultadoValidacion validacion = validarDatos.ejecutar(
                SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, datos, cliente.id().orElse(null)));
        if (validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            return new ResultadoModificacionPerfil(Codigo.ERROR_CONEXION_BD, validacion.mensaje());
        }
        if (!validacion.valido()) {
            // @trace CU-CLI-002/FE-1: «¿Datos Válidos?» = No.
            return new ResultadoModificacionPerfil(Codigo.DATOS_NO_VALIDOS, validacion.mensaje());
        }
        aplicarDatosPersonales(cliente, datos);
        aplicarCuenta(cliente.cuenta(), datos);
        aplicarModoDePago(cliente, datos);
        personas.guardar(cliente);
        return new ResultadoModificacionPerfil(Codigo.CAMBIOS_GUARDADOS, "");
    }

    private void aplicarDatosPersonales(Cliente cliente, DatosPerfil d) {
        TipoIdentificacion tipo = catalogos.tiposIdentificacion().buscarPorCodigo(d.codigoTipoIdentificacion)
                .orElseThrow(() -> new CatalogoIncompleto("Falta el tipo de identificación " + d.codigoTipoIdentificacion + "."));
        cliente.actualizarDatosPersonales(tipo, d.identificacion, d.nombreCompleto, d.correo, d.telefono,
                new Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, d.direccionPais,
                        d.direccionCodigoPostal));
    }

    private void aplicarCuenta(Usuario cuenta, DatosPerfil d) {
        if (d.nombreUsuario != null && !d.nombreUsuario.isBlank() && !cuenta.nombreUsuario().equals(d.nombreUsuario.trim())) {
            cuenta.cambiarNombreUsuario(d.nombreUsuario);
        }
        if (d.incluyeCredencial && d.credencial != null && !d.credencial.isEmpty()) {
            // @trace CU-CLI-002/FA-1 (U1 = a): contraseña nueva con sal nueva (RNF-07).
            cuenta.cambiarCredencial(d.credencial, generadorSal.generar());
        }
    }

    /** «Modo de Pago»: paquete y plan de pago de sus sitios y, si la trae, una tarjeta nueva predeterminada. */
    private void aplicarModoDePago(Cliente cliente, DatosPerfil d) {
        Optional<PlanHosting> plan = buscar(d.codigoPlan, catalogos.planes()::buscarPorCodigo);
        Optional<PeriodoPago> periodo = buscar(d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo);
        if (plan.isPresent() && periodo.isPresent()) {
            cliente.sitiosWeb().forEach(s -> s.cambiarPlan(plan.get(), periodo.get()));
        }
        if (d.incluyeTarjeta) {
            // @trace CU-CLI-002/FA-2 (U1 = a): tarjeta nueva, ya verificada por ACC-005.
            FranquiciaTarjeta franquicia = buscar(d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo)
                    .orElseThrow(() -> new CatalogoIncompleto("Falta la franquicia " + d.codigoFranquicia + "."));
            cliente.establecerTarjetaPredeterminada(new TarjetaCredito(null, d.numeroTarjeta, d.nombreTitular,
                    d.mesVencimiento, d.anioVencimiento, franquicia));
        }
    }

    private static <T> Optional<T> buscar(String codigo, java.util.function.Function<String, Optional<T>> repositorio) {
        return codigo == null || codigo.isBlank() ? Optional.empty() : repositorio.apply(codigo);
    }
}
