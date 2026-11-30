package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;

import java.util.Objects;

/**
 * CU-ACC-004, pasos 7–9 y 24–25 de DA-ACC-004: «Capturar datos» → «ACC-005 Validar Datos» («include») → «¿Resultado?».
 * Si los datos se rechazan suma un intento del {@link RegistroEnCurso}; un error de base de datos no cuenta, porque
 * va por el evento de interrupción y no por la decisión.
 *
 * @trace CU-ACC-004 DS-ACC-004 DA-ACC-004
 */
public class ValidarRegistroCliente {
    private final ValidarDatos validarDatos;

    public ValidarRegistroCliente(ValidarDatos validarDatos) {
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
    }

    public ResultadoValidacion ejecutar(RegistroEnCurso registro, SolicitudValidacion solicitud) {
        ResultadoValidacion resultado = validarDatos.ejecutar(solicitud);
        if (!resultado.valido() && resultado.codigo() != CodigoResultadoValidacion.ERROR_CONEXION_BD) {
            // @trace CU-ACC-004/FE-1: «¿Resultado?» = No → mensaje de error → «¿Intentos fallidos < 3?».
            registro.registrarRechazo();
        }
        return resultado;
    }
}
