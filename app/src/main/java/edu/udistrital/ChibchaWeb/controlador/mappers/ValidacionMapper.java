package edu.udistrital.ChibchaWeb.controlador.mappers;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;

/**
 * Traduce el formulario de perfil de la GUI al DTO de la Capa de Servicios y el resultado de vuelta. Solo copia datos
 * y códigos de catálogo: no construye entidades ni aplica reglas (ADR-005).
 *
 * @trace CU-ACC-005
 */
public final class ValidacionMapper {
    private ValidacionMapper() {
    }

    public static SolicitudValidacion aSolicitud(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil f,
                                                 Rol rol, Persona existente) {
        TipoPerfil tipo = rol == Rol.CLIENTE ? TipoPerfil.CLIENTE
                : rol == Rol.DISTRIBUIDOR ? TipoPerfil.DISTRIBUIDOR : TipoPerfil.EMPLEADO;
        DatosPerfil d = aDatos(f);
        return existente == null ? SolicitudValidacion.alCrear(tipo, d)
                : SolicitudValidacion.alModificar(tipo, d, existente.getId());
    }

    public static edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion aPantalla(ResultadoValidacion r) {
        return r.valido() ? edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion.valido()
                : new edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion(
                CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje());
    }

    /** Datos del formulario de la GUI como DTO de la Capa de Servicios (ACC-005, CLI-002). */
    public static DatosPerfil aDatos(edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil f) {
        DatosPerfil d = new DatosPerfil();
        d.codigoTipoIdentificacion = f.tipoIdentificacion == null ? null : f.tipoIdentificacion.getCodigo();
        d.identificacion = f.identificacion;
        d.nombreCompleto = f.nombreCompleto;
        d.correo = f.correo;
        d.telefono = f.telefono;
        if (f.direccion != null) {
            d.direccionLinea = f.direccion.getLinea();
            d.direccionCiudad = f.direccion.getCiudad();
            d.direccionDepartamento = f.direccion.getDepartamento();
            d.direccionPais = f.direccion.getPais();
            d.direccionCodigoPostal = f.direccion.getCodigoPostal();
        }
        d.nombreUsuario = f.nombreUsuario;
        d.credencial = f.credencial;
        d.confirmacionCredencial = f.confirmacionCredencial;
        d.incluyeCredencial = f.incluyeCredencial;
        d.codigoArea = f.area == null ? null : f.area.getCodigo();
        d.numeroNivelSoporte = f.nivelSoporte == null ? null : f.nivelSoporte.getNumero();
        d.codigoEmpleado = f.codigoEmpleado;
        d.codigoDistribuidor = f.codigoDistribuidor;
        d.codigoPlan = f.plan == null ? null : f.plan.getCodigo();
        d.codigoPeriodoPago = f.periodoPago == null ? null : f.periodoPago.getCodigo();
        d.incluyeTarjeta = f.incluyeTarjeta;
        d.codigoFranquicia = f.franquicia == null ? null : f.franquicia.getCodigo();
        d.numeroTarjeta = f.numeroTarjeta;
        d.nombreTitular = f.nombreTitular;
        d.mesVencimiento = f.mesVencimiento;
        d.anioVencimiento = f.anioVencimiento;
        d.codigoSeguridad = f.codigoSeguridad;
        return d;
    }
}
