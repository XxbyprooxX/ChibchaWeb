package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.ValidarDatos;
import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoValidarDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Persona;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Rol;

import java.util.Objects;

/**
 * Adaptador de entrada de la GUI para ACC-005: recibe el formulario de la pantalla, lo pasa a la Capa de Servicios
 * ({@link ValidarDatos}) y devuelve el resultado en el formato de la pantalla. Primer paso del orden
 * GUI → Capa de Servicios → Modelo de dominio → Base de datos (ADR-005).
 *
 * @trace CU-ACC-005 DS-ACC-005
 */
public class ValidarDatosControlador implements PuertoValidarDatos {
    private final ValidarDatos validarDatos;

    public ValidarDatosControlador(ValidarDatos validarDatos) {
        this.validarDatos = Objects.requireNonNull(validarDatos, "validarDatos");
    }

    @Override
    public ResultadoValidacion validar(DatosPerfil datos, Rol rol, Persona excluir) {
        return ValidacionMapper.aPantalla(validarDatos.validarDatos(ValidacionMapper.aSolicitud(datos, rol, excluir)));
    }
}
