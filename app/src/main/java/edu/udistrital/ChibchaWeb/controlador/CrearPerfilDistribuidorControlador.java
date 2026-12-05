package edu.udistrital.ChibchaWeb.controlador;

import edu.udistrital.ChibchaWeb.controlador.mappers.ValidacionMapper;
import edu.udistrital.ChibchaWeb.controlador.puertos.PuertoCrearPerfilDistribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.DatosPerfil;
import edu.udistrital.ChibchaWeb.controlador.simulado.modelo.Distribuidor;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.controlador.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.CodigoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.usecases.CrearPerfilDistribuidor;

import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;

/**
 * Controlador de DIST-002 ({@code CrearDistribuidorPanel}). La pantalla valida antes con ACC-005; aquí la Capa de
 * Servicios vuelve a validar contra PostgreSQL y guarda. El distribuidor nuevo también queda en la copia de la GUI
 * (T3 = a, la deja el Repository en transición), y es el que se devuelve a la pantalla.
 *
 * @trace CU-DIST-002 DA-DIST-002
 */
public class CrearPerfilDistribuidorControlador implements PuertoCrearPerfilDistribuidor {
    private final CrearPerfilDistribuidor crear;
    private final Function<String, Optional<Distribuidor>> distribuidorEnLaGui;

    public CrearPerfilDistribuidorControlador(CrearPerfilDistribuidor crear,
                                              Function<String, Optional<Distribuidor>> distribuidorEnLaGui) {
        this.crear = Objects.requireNonNull(crear, "crear");
        this.distribuidorEnLaGui = Objects.requireNonNull(distribuidorEnLaGui, "distribuidorEnLaGui");
    }

    @Override
    public Distribuidor crearDistribuidor(DatosPerfil d) throws ExcepcionBaseDatos, ExcepcionNegocio {
        ResultadoCrearPerfil r = crear.crearPerfilDistribuidor(ValidacionMapper.aDatos(d));
        if (r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD) {
            throw new ExcepcionBaseDatos(r.mensaje());
        }
        if (r.codigo() != CodigoCrearPerfil.PERFIL_CREADO) {
            throw new ExcepcionNegocio(r.mensaje());
        }
        return distribuidorEnLaGui.apply(d.nombreUsuario.trim()).orElseThrow(
                () -> new ExcepcionBaseDatos("El distribuidor se guardó, pero no se pudo mostrar en la pantalla."));
    }
}
