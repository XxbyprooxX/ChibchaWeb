package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cargo;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioCargos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioUsuarios;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCargo.Codigo;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.Reloj;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ResultadoTransaccion;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.Optional;

/**
 * CU-PAG-002 Cargar Pago a Tarjeta de Crédito ({@code ServicioPagos.cargarPago} del modelo v15). Sigue DA-PAG-002:
 * «Capturar información» → «Buscar tarjeta según ID» → «Enviar el cargo a la franquicia (simulado)» → «¿Pago
 * aprobado?». Pagador y cobrador se buscan por nombre de usuario (los ids de la GUI no son los de PostgreSQL); la
 * tarjeta es la que se escogió en la pantalla o, si no, la predeterminada (G1); el cobrador es quien está en sesión (G2).
 *
 * @trace CU-PAG-002 DA-PAG-002
 */
public class CargarPago {
    static final String MENSAJE_SIN_PAGADOR = "Seleccione un cliente o distribuidor.";
    static final String MENSAJE_SIN_COBRADOR = "No se encontró a la persona que registra el cobro.";
    static final String MENSAJE_SIN_TARJETA = "La persona seleccionada no tiene una tarjeta de crédito registrada.";
    static final String MENSAJE_MONTO = "El monto debe ser mayor que cero.";
    static final String MENSAJE_MOTIVO = "Indique la razón o motivo del cobro.";
    static final String MENSAJE_APROBADO = "Pago registrado. Código de autorización %s.";
    static final String MENSAJE_RECHAZADO = "La franquicia rechazó el pago.";

    private final IRepositorioUsuarios usuarios;
    private final IRepositorioPersonas personas;
    private final IRepositorioCargos cargos;
    private final VerificarTarjeta verificarTarjeta;
    private final IPasarelaPago pasarela;
    private final Reloj reloj;

    public CargarPago(IRepositorioUsuarios usuarios, IRepositorioPersonas personas, IRepositorioCargos cargos,
                      VerificarTarjeta verificarTarjeta, IPasarelaPago pasarela, Reloj reloj) {
        this.usuarios = Objects.requireNonNull(usuarios, "usuarios");
        this.personas = Objects.requireNonNull(personas, "personas");
        this.cargos = Objects.requireNonNull(cargos, "cargos");
        this.verificarTarjeta = Objects.requireNonNull(verificarTarjeta, "verificarTarjeta");
        this.pasarela = Objects.requireNonNull(pasarela, "pasarela");
        this.reloj = Objects.requireNonNull(reloj, "reloj");
    }

    /** Datos del formulario de cobro. {@code numeroTarjeta} vacío = la tarjeta predeterminada. */
    public record Solicitud(String usuarioPagador, String usuarioCobrador, String numeroTarjeta, String motivo,
                            BigDecimal monto) {
    }

    public ResultadoCargo ejecutar(Solicitud s) {
        try {
            return cargar(s);
        } catch (ErrorAccesoDatos e) {
            // @trace CU-PAG-002/FE-2: «Error al conectar a la base de datos».
            return ResultadoCargo.de(Codigo.ERROR_CONEXION_BD, e.getMessage());
        }
    }

    private ResultadoCargo cargar(Solicitud s) {
        Optional<Pagador> pagador = persona(s.usuarioPagador()).filter(Pagador.class::isInstance)
                .map(Pagador.class::cast);
        if (pagador.isEmpty()) {
            return ResultadoCargo.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_PAGADOR);
        }
        Optional<Persona> cobrador = persona(s.usuarioCobrador());
        if (cobrador.isEmpty()) {
            return ResultadoCargo.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_COBRADOR);
        }
        // «Buscar tarjeta según ID» (G1).
        Optional<TarjetaCredito> tarjeta = buscarTarjeta(pagador.get(), s.numeroTarjeta());
        if (tarjeta.isEmpty()) {
            return ResultadoCargo.de(Codigo.DATOS_NO_VALIDOS, MENSAJE_SIN_TARJETA);
        }
        Cargo cargo = new Cargo(null, reloj.ahora(), Objects.requireNonNullElse(s.monto(), BigDecimal.ZERO),
                s.motivo(), pagador.get(), tarjeta.get(), cobrador.get());
        Optional<String> error = errorDeDatos(cargo);
        if (error.isPresent()) {
            return ResultadoCargo.de(Codigo.DATOS_NO_VALIDOS, error.get());
        }
        return enviarALaFranquicia(cargo);
    }

    private Optional<Persona> persona(String nombreUsuario) {
        return usuarios.buscarPorNombreUsuario(Objects.requireNonNullElse(nombreUsuario, ""))
                .flatMap(personas::buscarPorCuenta);
    }

    private static Optional<TarjetaCredito> buscarTarjeta(Pagador pagador, String numero) {
        String buscado = Objects.requireNonNullElse(numero, "").replaceAll("[\\s-]", "");
        if (buscado.isEmpty()) {
            return pagador.obtenerTarjetaPredeterminada();
        }
        return pagador.tarjetas().stream().filter(t -> t.numero().equals(buscado)).findFirst();
    }

    /** {@code Cargo.validarMonto()}, el motivo obligatorio de la GUI y {@code verificarTarjeta(tarjeta, null)}. */
    private Optional<String> errorDeDatos(Cargo cargo) {
        if (!cargo.validarMonto()) {
            return Optional.of(MENSAJE_MONTO);
        }
        if (cargo.motivo().isEmpty()) {
            return Optional.of(MENSAJE_MOTIVO);
        }
        ResultadoValidacion tarjeta = verificarTarjeta.ejecutar(cargo.tarjeta(), null);
        return tarjeta.valido() ? Optional.empty() : Optional.of(tarjeta.mensaje());
    }

    /** «Enviar el cargo a la franquicia» → «¿Pago aprobado?» → guardar el cargo. */
    private ResultadoCargo enviarALaFranquicia(Cargo cargo) {
        ResultadoTransaccion respuesta = pasarela.autorizarCargo(cargo.tarjeta(), cargo.monto(), referencia(cargo));
        if (respuesta.aprobado()) {
            cargo.aprobar(respuesta.codigoAutorizacion());
            cargo.tarjeta().descontarCupo(cargo.monto());
        } else {
            // @trace CU-PAG-002/FA-1: «¿Pago aprobado?» = No.
            cargo.rechazar();
        }
        cargos.guardar(cargo);
        String numero = cargo.tarjeta().numero();
        return cargo.estaAprobado()
                ? new ResultadoCargo(Codigo.PAGO_APROBADO, MENSAJE_APROBADO.formatted(respuesta.codigoAutorizacion()),
                        respuesta.codigoAutorizacion(), numero)
                : new ResultadoCargo(Codigo.PAGO_RECHAZADO, MENSAJE_RECHAZADO, "", numero);
    }

    private static String referencia(Cargo cargo) {
        return cargo.pagador().cuenta().nombreUsuario() + "-" + cargo.fecha();
    }
}
