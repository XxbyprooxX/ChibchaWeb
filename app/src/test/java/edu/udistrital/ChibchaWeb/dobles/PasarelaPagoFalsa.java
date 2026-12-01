package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.servicios.ports.IPasarelaPago;
import edu.udistrital.ChibchaWeb.modelo.servicios.ports.ResultadoTransaccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.TarjetaCredito;

import java.math.BigDecimal;

/** Pasarela de prueba: aprueba salvo que se le pida rechazar, y recuerda si la consultaron. */
public final class PasarelaPagoFalsa implements IPasarelaPago {
    public static final String CODIGO = "AUT-000123";
    private boolean aprueba = true;
    private boolean apruebaCargos = true;
    private boolean consultada;
    private int cargosEnviados;

    public void rechazar() {
        aprueba = false;
    }

    /** La tarjeta es válida, pero la franquicia rechaza el cargo (PAG-002 «¿Pago aprobado?» = No). */
    public void rechazarCargos() {
        apruebaCargos = false;
    }

    public boolean consultada() {
        return consultada;
    }

    public int cargosEnviados() {
        return cargosEnviados;
    }

    @Override
    public boolean validarTarjeta(TarjetaCredito tarjeta) {
        consultada = true;
        return aprueba;
    }

    @Override
    public ResultadoTransaccion autorizarCargo(TarjetaCredito tarjeta, BigDecimal monto, String referencia) {
        cargosEnviados++;
        return apruebaCargos ? ResultadoTransaccion.aprobado(CODIGO) : ResultadoTransaccion.rechazado();
    }
}
