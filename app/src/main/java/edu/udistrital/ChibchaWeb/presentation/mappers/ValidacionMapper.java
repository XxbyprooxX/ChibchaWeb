package edu.udistrital.ChibchaWeb.presentation.mappers;

import edu.udistrital.ChibchaWeb.application.dto.DatosPerfil;
import edu.udistrital.ChibchaWeb.application.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.application.dto.SolicitudValidacion;
import edu.udistrital.ChibchaWeb.application.dto.TipoPerfil;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.Rol;

/**
 * Traduce el formulario de perfil de la GUI al DTO de la Capa de Servicios y el resultado de vuelta. Solo copia datos
 * y códigos de catálogo: no construye entidades ni aplica reglas (ADR-005).
 *
 * @trace CU-ACC-005
 */
public final class ValidacionMapper {
    private ValidacionMapper() {
    }

    public static SolicitudValidacion aSolicitud(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil f,
                                                 Rol rol, Persona existente) {
        TipoPerfil tipo = rol == Rol.CLIENTE ? TipoPerfil.CLIENTE
                : rol == Rol.DISTRIBUIDOR ? TipoPerfil.DISTRIBUIDOR : TipoPerfil.EMPLEADO;
        DatosPerfil d = aDatos(f);
        return existente == null ? SolicitudValidacion.alCrear(tipo, d)
                : SolicitudValidacion.alModificar(tipo, d, existente.getId());
    }

    public static edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ResultadoValidacion aPantalla(ResultadoValidacion r) {
        return r.valido() ? edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ResultadoValidacion.valido()
                : new edu.udistrital.ChibchaWeb.presentation.simulado.modelo.ResultadoValidacion(
                CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje());
    }

    private static DatosPerfil aDatos(edu.udistrital.ChibchaWeb.presentation.simulado.modelo.DatosPerfil f) {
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
        // El combo de nivel solo está habilitado para el área de soporte: un campo deshabilitado no envía valor.
        d.numeroNivelSoporte = f.area != null && f.area.getRolAsociado() == Rol.SOPORTE && f.nivelSoporte != null
                ? f.nivelSoporte.getNumero() : null;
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
