package edu.udistrital.ChibchaWeb.modelo.servicios.usecases;

import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoCrearPerfil;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.ResultadoValidacion;
import edu.udistrital.ChibchaWeb.modelo.servicios.dto.SolicitudValidacion;

/**
 * Interfaz de la Capa de Servicios del caso de uso CU-ACC-004 Crear Perfil, con una operación por paso de sistema. La
 * GUI (controlador) depende solo de ella y {@link ServicioCrearPerfil} la implementa (plan v16, punto 1).
 *
 * @trace CU-ACC-004 DS-ACC-004 DA-ACC-004
 */
public interface CrearPerfil {
    /** «Capturar datos» → «ACC-005 Validar Datos» → «¿Resultado?»; un rechazo suma un intento del registro. */
    ResultadoValidacion validarRegistro(RegistroEnCurso registro, SolicitudValidacion solicitud);

    /** Con el correo verificado (ACC-006), guarda la cuenta y el cliente. */
    ResultadoCrearPerfil crearPerfilCliente(SolicitudValidacion solicitud, VerificacionEnCurso verificacion);
}
