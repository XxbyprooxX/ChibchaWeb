package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.AreaEmpleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.CategoriaDistribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Distribuidor;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Empleado;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.FranquiciaTarjeta;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.NivelSoporte;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Pagador;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PeriodoPago;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Persona;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.PlanHosting;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.SitioWeb;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TipoIdentificacion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Usuario;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.CatalogoIncompleto;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IRepositorioPersonas;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Assembler (Fowler, Data Transfer Object, p. 401): convierte el DTO del formulario en la Persona candidata del
 * subtipo correcto, resolviendo los códigos con los Repository de catálogos. Es la Capa de Servicios la que crea las
 * entidades, nunca la GUI (ADR-005). Al modificar, parte de la persona guardada para conservar sus tarjetas.
 *
 * @trace CU-ACC-005 DS-ACC-005
 */
class EnsambladorPersona {
    static final String MENSAJE_TIPO_IDENTIFICACION = "Seleccione el tipo de identificación.";
    static final String MENSAJE_AREA = "Seleccione el rol dentro de la empresa.";

    /** Persona construida, o los motivos por los que no se pudo construir; y la tarjeta nueva del formulario, si la hay. */
    record Candidata(Persona persona, Persona existente, TarjetaCredito tarjetaNueva, List<String> errores) {
        boolean construida() {
            return persona != null;
        }

        Optional<Persona> personaExistente() {
            return Optional.ofNullable(existente);
        }
    }

    private final CatalogosPerfil catalogos;
    private final IRepositorioPersonas personas;

    EnsambladorPersona(CatalogosPerfil catalogos, IRepositorioPersonas personas) {
        this.catalogos = catalogos;
        this.personas = personas;
    }

    Candidata ensamblar(SolicitudValidacion solicitud) {
        DatosPerfil d = solicitud.datos();
        Persona existente = solicitud.idExistente().flatMap(personas::buscarPorId).orElse(null);
        List<String> errores = new ArrayList<>();
        Optional<TipoIdentificacion> tipo = buscar(d.codigoTipoIdentificacion, catalogos.tiposIdentificacion()::buscarPorCodigo);
        if (tipo.isEmpty()) {
            errores.add(MENSAJE_TIPO_IDENTIFICACION);
        }
        Usuario cuenta = new Usuario(null, Objects.requireNonNullElse(d.nombreUsuario, ""));
        Direccion direccion = new Direccion(d.direccionLinea, d.direccionCiudad, d.direccionDepartamento,
                d.direccionPais, d.direccionCodigoPostal);
        Long id = existente == null ? null : existente.id().orElse(null);
        return switch (solicitud.tipo()) {
            case CLIENTE -> cliente(d, id, tipo, direccion, cuenta, existente, errores);
            case EMPLEADO -> empleado(d, id, tipo, direccion, cuenta, existente, errores);
            case DISTRIBUIDOR -> distribuidor(d, id, tipo, direccion, cuenta, existente, errores);
        };
    }

    private Candidata cliente(DatosPerfil d, Long id, Optional<TipoIdentificacion> tipo, Direccion direccion,
                              Usuario cuenta, Persona existente, List<String> errores) {
        if (!errores.isEmpty()) {
            return new Candidata(null, existente, null, errores);
        }
        Cliente cliente = new Cliente(id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo, d.telefono,
                direccion, cuenta);
        Optional<PlanHosting> plan = buscar(d.codigoPlan, catalogos.planes()::buscarPorCodigo);
        Optional<PeriodoPago> periodo = buscar(d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo);
        if (plan.isPresent() && periodo.isPresent()) {
            cliente.agregarSitio(new SitioWeb(null, "", plan.get(), periodo.get(), true));
        }
        TarjetaCredito nueva = tarjetaNueva(d).orElse(null);
        conservarTarjetas(existente, cliente, nueva);
        if (nueva != null) {
            cliente.agregarTarjeta(nueva);
        }
        return new Candidata(cliente, existente, nueva, errores);
    }

    private Candidata empleado(DatosPerfil d, Long id, Optional<TipoIdentificacion> tipo, Direccion direccion,
                               Usuario cuenta, Persona existente, List<String> errores) {
        Optional<AreaEmpleado> area = buscar(d.codigoArea, catalogos.areas()::buscarPorCodigo);
        if (area.isEmpty()) {
            errores.add(MENSAJE_AREA);
        }
        if (!errores.isEmpty()) {
            return new Candidata(null, existente, null, errores);
        }
        NivelSoporte nivel = d.numeroNivelSoporte == null ? null
                : catalogos.niveles().buscarPorNumero(d.numeroNivelSoporte).orElse(null);
        Empleado empleado = new Empleado(id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo, d.telefono,
                direccion, cuenta, d.codigoEmpleado, area.get(), nivel);
        return new Candidata(empleado, existente, null, errores);
    }

    private Candidata distribuidor(DatosPerfil d, Long id, Optional<TipoIdentificacion> tipo, Direccion direccion,
                                   Usuario cuenta, Persona existente, List<String> errores) {
        if (!errores.isEmpty()) {
            return new Candidata(null, existente, null, errores);
        }
        CategoriaDistribuidor categoria = existente instanceof Distribuidor actual ? actual.categoria()
                : CategoriaDistribuidor.inicial(catalogos.categorias().listarActivos())
                .orElseThrow(() -> new CatalogoIncompleto("No hay categorías de distribuidor activas."));
        Distribuidor distribuidor = new Distribuidor(id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo,
                d.telefono, direccion, cuenta, d.codigoDistribuidor, categoria);
        TarjetaCredito nueva = tarjetaNueva(d).orElse(null);
        conservarTarjetas(existente, distribuidor, nueva);
        if (nueva != null) {
            distribuidor.agregarTarjeta(nueva);
        }
        return new Candidata(distribuidor, existente, nueva, errores);
    }

    /** Tarjeta que trae el formulario (solo si el usuario la diligenció y eligió franquicia). */
    private Optional<TarjetaCredito> tarjetaNueva(DatosPerfil d) {
        if (!d.incluyeTarjeta) {
            return Optional.empty();
        }
        Optional<FranquiciaTarjeta> franquicia = buscar(d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo);
        return franquicia.map(f -> new TarjetaCredito(null, d.numeroTarjeta, d.nombreTitular, d.mesVencimiento,
                d.anioVencimiento, f));
    }

    /**
     * Al modificar, si el formulario no trae una tarjeta que se pueda armar, el perfil conserva las que ya tenía
     * (copias, sin compartir objetos con la persona guardada). Una tarjeta diligenciada pero incompleta no queda
     * oculta: ValidarDatos la rechaza en el paso de la tarjeta (FE-3).
     */
    private static void conservarTarjetas(Persona existente, Pagador candidato, TarjetaCredito nueva) {
        if (nueva == null && existente instanceof Pagador anterior) {
            anterior.tarjetas().forEach(t -> candidato.restaurarTarjeta(t.copia()));
        }
    }

    private static <T> Optional<T> buscar(String codigo, java.util.function.Function<String, Optional<T>> repositorio) {
        return codigo == null || codigo.isBlank() ? Optional.empty() : repositorio.apply(codigo);
    }
}
