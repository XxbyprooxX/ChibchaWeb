package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.InformeEstructura;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * CU-ACC-005 Validar Datos (ValidadorPerfil / IValidadorPerfil y ServicioVerificacionTarjeta del modelo v15). Caso de
 * uso incluido por ACC-004, CLI-002, EMP-002, EMP-003, DIST-002 y DIST-003; PAG-002 usa la verificación de la
 * tarjeta. Implementa {@link ValidarDatos} y sigue el orden de DA-ACC-005, delegando cada regla en el dominio:
 * <ol>
 *   <li>estructura según el rol: método plantilla {@code Persona.verificarEstructura()} (Template Method) y las reglas
 *       de la cuenta de {@link Usuario};</li>
 *   <li>que los datos no estén registrados, con los Repository del dominio;</li>
 *   <li>si es Cliente, la tarjeta ({@link #verificarTarjeta}): verificaciones atómicas de {@link TarjetaCredito} y, al
 *       final, la validación ante la franquicia por {@link IPasarelaPago} (Adapter);</li>
 *   <li>si la base de datos no responde, ERROR_CONEXION_BD (evento de interrupción).</li>
 * </ol>
 *
 * @trace CU-ACC-005 DS-ACC-005 DA-ACC-005
 */
public class ServicioValidarDatos implements ValidarDatos {
    static final String MENSAJE_FRANQUICIA = "Seleccione la franquicia de la tarjeta (VISA, MASTERCARD o DINERS).";
    static final String MENSAJE_RECHAZO = "La franquicia rechazó la tarjeta.";

    private final EnsambladorPersona ensamblador;
    private final IRepositorioPersonas personas;
    private final IRepositorioUsuarios usuarios;
    private final IPasarelaPago pasarela;
    private final Reloj reloj;

    public ServicioValidarDatos(CatalogosPerfil catalogos, IRepositorioPersonas personas, IRepositorioUsuarios usuarios,
                                IPasarelaPago pasarela, Reloj reloj) {
        this.personas = Objects.requireNonNull(personas, "personas");
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.ensamblador = new EnsambladorPersona(Objects.requireNonNull(catalogos, "catalogos"), personas);
        this.pasarela = Objects.requireNonNull(pasarela, "pasarela");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    @Override
    public ResultadoValidacion validarDatos(SolicitudValidacion solicitud) {
        try {
            return validar(solicitud);
        } catch (ErrorAccesoDatos | CatalogoIncompleto e) {
            // @trace CU-ACC-005/FE-4: "Error al conectar a la base de datos" interrumpe la región. Un catálogo sin datos
            // (p. ej. sin categorías de distribuidor) sale por la misma salida, como en ACC-002 (discrepancias.md).
            return new ResultadoValidacion(CodigoResultadoValidacion.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoValidacion validar(SolicitudValidacion solicitud) {
        EnsambladorPersona.Candidata candidata = ensamblador.ensamblar(solicitud);
        List<String> erroresEstructura = verificarEstructura(candidata, solicitud.datos());
        if (!erroresEstructura.isEmpty()) {
            // @trace CU-ACC-005/FE-1: ¿Estructura de datos válida? = No
            return new ResultadoValidacion(CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, String.join("\n", erroresEstructura));
        }
        List<String> registrados = verificarNoRegistrado(solicitud, candidata.personaExistente().orElse(null));
        if (!registrados.isEmpty()) {
            // @trace CU-ACC-005/FE-2: ¿Datos ya están registrados? = Sí
            return new ResultadoValidacion(CodigoResultadoValidacion.DATOS_YA_REGISTRADOS,
                    "Ya existe un perfil registrado con: " + String.join(", ", registrados) + ".");
        }
        if (esCliente(solicitud) && solicitud.datos().incluyeTarjeta) {
            // @trace CU-ACC-005/FP y CU-ACC-005/FE-3: ¿Es Cliente? = Sí → ¿Tarjeta válida?
            ResultadoValidacion tarjeta = verificarTarjetaNueva(candidata, solicitud.datos());
            if (!tarjeta.valido()) {
                return tarjeta;
            }
        }
        // @trace CU-ACC-005/FA-1: ¿Es Cliente? = No → datos válidos sin verificar tarjeta
        return ResultadoValidacion.datosValidos();
    }

    /** "Verificar estructura de los datos según el rol": método plantilla de la Persona y reglas de la cuenta. */
    private static List<String> verificarEstructura(EnsambladorPersona.Candidata candidata, DatosPerfil d) {
        if (!candidata.construida()) {
            return candidata.errores();
        }
        InformeEstructura informe = new InformeEstructura();
        candidata.persona().verificarEstructura(informe);
        informe.exigir(Usuario.esNombreUsuarioValido(d.nombreUsuario), Usuario.MENSAJE_USUARIO);
        if (d.incluyeCredencial && informe.exigir(Usuario.esCredencialSegura(d.credencial), Usuario.MENSAJE_CLAVE)) {
            informe.exigir(d.credencial.equals(d.confirmacionCredencial), Usuario.MENSAJE_CONFIRMACION);
        }
        return informe.errores();
    }

    /**
     * "Verificar que los datos registrados por el usuario no estén en la base de datos". Al modificar, solo se
     * consultan los datos que cambiaron, para no contar al propio perfil.
     */
    private List<String> verificarNoRegistrado(SolicitudValidacion solicitud, Persona existente) {
        DatosPerfil d = solicitud.datos();
        List<String> registrados = new ArrayList<>();
        if (cambiaIdentificacion(existente, d) && personas.existeIdentificacion(d.codigoTipoIdentificacion, d.identificacion.trim())) {
            registrados.add("identificación");
        }
        if (cambiaCorreo(existente, d) && personas.existeCorreo(d.correo.trim())) {
            registrados.add("correo electrónico");
        }
        if (cambiaUsuario(existente, d) && usuarios.existeNombreUsuario(d.nombreUsuario.trim())) {
            registrados.add("usuario");
        }
        if (solicitud.tipo() == TipoPerfil.EMPLEADO && cambiaCodigoEmpleado(existente, d)
                && personas.existeCodigoEmpleado(d.codigoEmpleado.trim())) {
            registrados.add("ID de empleado");
        }
        if (solicitud.tipo() == TipoPerfil.DISTRIBUIDOR && cambiaCodigoDistribuidor(existente, d)
                && personas.existeCodigoDistribuidor(d.codigoDistribuidor.trim())) {
            registrados.add("ID de distribuidor");
        }
        return registrados;
    }

    private static boolean cambiaIdentificacion(Persona existente, DatosPerfil d) {
        return existente == null || !existente.tieneIdentificacion(d.codigoTipoIdentificacion, d.identificacion);
    }

    private static boolean cambiaCorreo(Persona existente, DatosPerfil d) {
        return existente == null || !existente.tieneCorreo(d.correo);
    }

    private static boolean cambiaUsuario(Persona existente, DatosPerfil d) {
        return existente == null || !existente.tieneNombreUsuario(d.nombreUsuario);
    }

    private static boolean cambiaCodigoEmpleado(Persona existente, DatosPerfil d) {
        return !(existente instanceof Empleado e && e.tieneCodigoEmpleado(d.codigoEmpleado));
    }

    private static boolean cambiaCodigoDistribuidor(Persona existente, DatosPerfil d) {
        return !(existente instanceof Distribuidor ds && ds.tieneCodigoDistribuidor(d.codigoDistribuidor));
    }

    /**
     * "Verificar datos de la Tarjeta de Crédito". Sin franquicia la tarjeta no se puede armar: como en DS-ACC-005
     * (validarTarjeta), es TARJETA_NO_VALIDA (D6, decisión (a) de ADR-006).
     */
    private ResultadoValidacion verificarTarjetaNueva(EnsambladorPersona.Candidata candidata, DatosPerfil d) {
        if (candidata.tarjetaNueva() == null) {
            return new ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, MENSAJE_FRANQUICIA);
        }
        return verificarTarjeta(candidata.tarjetaNueva(), d.codigoSeguridad);
    }

    /** Decisión "¿Es Cliente?" de DA-ACC-005. */
    private static boolean esCliente(SolicitudValidacion solicitud) {
        return solicitud.tipo() == TipoPerfil.CLIENTE;
    }

    /**
     * «Verificar datos de la Tarjeta de Crédito» (@trace CU-ACC-005/FE-3).
     *
     * @param codigoSeguridad CVV [0..1]: se verifica si se recibe y nunca se guarda
     */
    @Override
    public ResultadoValidacion verificarTarjeta(TarjetaCredito tarjeta, String codigoSeguridad) {
        String nombre = tarjeta.franquicia().nombre();
        if (!tarjeta.numeroSoloDigitos()) {
            return rechazo("El número de tarjeta solo debe contener dígitos.");
        }
        if (!tarjeta.verificarNumeroDigitos()) {
            return rechazo("La longitud del número no corresponde a " + nombre + ".");
        }
        if (!tarjeta.verificarFranquicia()) {
            return rechazo("El número no corresponde a una tarjeta " + nombre + ".");
        }
        if (!tarjeta.verificarDigitoControl()) {
            return rechazo("El número de tarjeta no supera la verificación de dígito de control.");
        }
        if (!tarjeta.tieneTitular()) {
            return rechazo("Ingrese el nombre del titular de la tarjeta.");
        }
        if (!tarjeta.tieneMesVencimientoValido()) {
            return rechazo("Mes de vencimiento inválido.");
        }
        if (!tarjeta.verificarVigencia(reloj.hoy())) {
            return rechazo("La tarjeta está vencida.");
        }
        if (codigoSeguridad != null && !tarjeta.verificarCodigoSeguridad(codigoSeguridad)) {
            return rechazo("El código de seguridad debe tener " + tarjeta.franquicia().longitudCodigoSeguridad() + " dígitos.");
        }
        if (!pasarela.validarTarjeta(tarjeta)) {
            return rechazo(MENSAJE_RECHAZO);
        }
        return ResultadoValidacion.datosValidos();
    }

    private static ResultadoValidacion rechazo(String mensaje) {
        return new ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje);
    }
}
