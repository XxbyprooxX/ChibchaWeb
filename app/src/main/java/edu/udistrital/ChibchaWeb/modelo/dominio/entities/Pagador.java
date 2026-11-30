package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Persona a la que ChibchaWeb cobra con tarjeta (Cliente o Distribuidor). Raíz de la composición de sus tarjetas.
 *
 * @trace dominio:Pagador
 */
public abstract class Pagador extends Persona {
    private final List<TarjetaCredito> tarjetas = new ArrayList<>();

    protected Pagador(Long id, TipoIdentificacion tipoIdentificacion, String identificacion, String nombreCompleto,
                      String correo, String telefono, Direccion direccion, Usuario cuenta) {
        super(id, tipoIdentificacion, identificacion, nombreCompleto, correo, telefono, direccion, cuenta);
    }

    /** La primera tarjeta queda predeterminada; no se admite un número repetido entre las tarjetas del pagador. */
    public void agregarTarjeta(TarjetaCredito tarjeta) {
        if (tarjetas.stream().anyMatch(t -> t.tieneMismoNumeroQue(tarjeta))) {
            throw new IllegalArgumentException("La tarjeta ya está registrada para este pagador.");
        }
        if (tarjetas.isEmpty()) {
            tarjeta.marcarPredeterminada();
        }
        tarjetas.add(tarjeta);
    }

    /**
     * Reconstituye una tarjeta ya guardada (Repository): conserva su marca de predeterminada y no reaplica las reglas
     * de alta, que se cumplieron cuando se registró.
     */
    public void restaurarTarjeta(TarjetaCredito tarjeta) {
        tarjetas.add(tarjeta);
    }

    /** Vista de solo lectura de las tarjetas (la composición la controla el Pagador). */
    public List<TarjetaCredito> tarjetas() {
        return List.copyOf(tarjetas);
    }

    public boolean tieneTarjetas() {
        return !tarjetas.isEmpty();
    }

    public Optional<TarjetaCredito> obtenerTarjetaPredeterminada() {
        return tarjetas.stream().filter(TarjetaCredito::esPredeterminada).findFirst();
    }
}
