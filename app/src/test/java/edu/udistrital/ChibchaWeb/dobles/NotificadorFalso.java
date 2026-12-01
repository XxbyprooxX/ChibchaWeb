package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.INotificador;

import java.util.ArrayList;
import java.util.List;

/** Gateway de correo de prueba: guarda los códigos enviados o simula el error de red. */
public final class NotificadorFalso implements INotificador {
    private final List<String> codigos = new ArrayList<>();
    private final List<String> enlaces = new ArrayList<>();
    private boolean sinRed;

    public void simularErrorDeRed() {
        sinRed = true;
    }

    @Override
    public void enviarCodigoVerificacion(String correo, String codigo) {
        if (sinRed) {
            throw new ErrorRed("No fue posible contactar el servidor de correo.");
        }
        codigos.add(correo + ":" + codigo);
    }

    @Override
    public void enviarEnlaceRecuperacion(String correo, String enlace) {
        if (sinRed) {
            throw new ErrorRed("No fue posible contactar el servidor de correo.");
        }
        enlaces.add(correo + ":" + enlace);
    }

    private final List<String> avisosAdministrador = new ArrayList<>();

    @Override
    public void notificarSolicitudEliminacion(String nombreCliente) {
        if (sinRed) {
            throw new ErrorRed("No fue posible contactar el servidor de correo.");
        }
        avisosAdministrador.add(nombreCliente);
    }

    public List<String> avisosAdministrador() {
        return List.copyOf(avisosAdministrador);
    }

    public List<String> enlaces() {
        return List.copyOf(enlaces);
    }

    public List<String> enviados() {
        return List.copyOf(codigos);
    }
}
