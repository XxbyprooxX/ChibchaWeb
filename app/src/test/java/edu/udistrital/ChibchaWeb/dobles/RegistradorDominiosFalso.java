package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ErrorRed;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IRegistradorDominios;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Registrador de dominios de prueba: solo están disponibles las URL indicadas; puede simular que no responde. */
public final class RegistradorDominiosFalso implements IRegistradorDominios {
    private final Set<String> disponibles;
    private final List<String> enviados = new ArrayList<>();
    private boolean caido;

    public RegistradorDominiosFalso(String... disponibles) {
        this.disponibles = Set.of(disponibles);
    }

    public void simularCaida() {
        caido = true;
    }

    @Override
    public boolean verificarDisponibilidad(String url) {
        return disponibles.contains(url);
    }

    @Override
    public void enviarSolicitud(String contenidoXml) {
        if (caido) {
            throw new ErrorRed("El registrador externo no responde.");
        }
        enviados.add(contenidoXml);
    }

    public List<String> enviados() {
        return List.copyOf(enviados);
    }
}
