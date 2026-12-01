package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Objects;

/**
 * Tarjeta de crédito de un Pagador. Expone las validaciones ATÓMICAS que la Capa de Servicios orquesta en
 * {@code VerificarTarjeta} (ejemplo del profesor). El CVV no se guarda: llega como parámetro.
 *
 * @trace dominio:TarjetaCredito CU-ACC-005
 */
public class TarjetaCredito extends EntidadBase {
    private static final int MES_MINIMO = 1;
    private static final int MES_MAXIMO = 12;
    private static final int DIGITOS_VISIBLES = 4;

    private final String numero;
    private final String nombreTitular;
    private final int mesVencimiento;
    private final int anioVencimiento;
    private final FranquiciaTarjeta franquicia;
    private boolean esPredeterminada;

    public TarjetaCredito(Long id, String numero, String nombreTitular, int mesVencimiento, int anioVencimiento,
                          FranquiciaTarjeta franquicia) {
        this(id, numero, nombreTitular, mesVencimiento, anioVencimiento, franquicia, false);
    }

    /** Reconstitución desde la base de datos, con la marca de predeterminada guardada. */
    public TarjetaCredito(Long id, String numero, String nombreTitular, int mesVencimiento, int anioVencimiento,
                          FranquiciaTarjeta franquicia, boolean esPredeterminada) {
        super(id);
        this.esPredeterminada = esPredeterminada;
        this.numero = numero == null ? "" : numero.replaceAll("[\\s-]", "");
        this.nombreTitular = nombreTitular == null ? "" : nombreTitular.trim();
        this.mesVencimiento = mesVencimiento;
        this.anioVencimiento = anioVencimiento;
        this.franquicia = Objects.requireNonNull(franquicia, "franquicia");
    }

    public boolean numeroSoloDigitos() {
        return !numero.isEmpty() && numero.chars().allMatch(Character::isDigit);
    }

    public boolean verificarNumeroDigitos() {
        return franquicia.admiteLongitud(numero.length());
    }

    public boolean verificarFranquicia() {
        return franquicia.admitePrefijo(numero);
    }

    /** Algoritmo Mod 10 (Luhn). */
    public boolean verificarDigitoControl() {
        if (!numeroSoloDigitos()) {
            return false;
        }
        int suma = 0;
        boolean doble = false;
        for (int i = numero.length() - 1; i >= 0; i--) {
            int d = numero.charAt(i) - '0';
            if (doble) {
                d *= 2;
                if (d > 9) {
                    d -= 9;
                }
            }
            suma += d;
            doble = !doble;
        }
        return suma % 10 == 0;
    }

    public boolean tieneTitular() {
        return !nombreTitular.isEmpty();
    }

    public boolean tieneMesVencimientoValido() {
        return mesVencimiento >= MES_MINIMO && mesVencimiento <= MES_MAXIMO;
    }

    /** No vencida a la fecha: vale hasta el último día de su mes de vencimiento. */
    public boolean verificarVigencia(LocalDate fecha) {
        return tieneMesVencimientoValido() && !YearMonth.of(anioVencimiento, mesVencimiento).isBefore(YearMonth.from(fecha));
    }

    public boolean verificarCodigoSeguridad(String codigo) {
        return codigo != null && codigo.chars().allMatch(Character::isDigit) && franquicia.admiteLongitudCodigo(codigo.length());
    }

    public String obtenerNumeroEnmascarado() {
        int visibles = Math.min(DIGITOS_VISIBLES, numero.length());
        return "*".repeat(numero.length() - visibles) + numero.substring(numero.length() - visibles);
    }

    /** Copia independiente (misma identidad y datos) para armar otra versión del perfil sin compartir objetos. */
    public TarjetaCredito copia() {
        return new TarjetaCredito(id().orElse(null), numero, nombreTitular, mesVencimiento, anioVencimiento, franquicia,
                esPredeterminada);
    }

    boolean tieneMismoNumeroQue(TarjetaCredito otra) {
        return numero.equals(otra.numero);
    }

    void desmarcarPredeterminada() {
        esPredeterminada = false;
    }

    void marcarPredeterminada() {
        esPredeterminada = true;
    }

    public boolean esPredeterminada() {
        return esPredeterminada;
    }

    public FranquiciaTarjeta franquicia() {
        return franquicia;
    }

    // ---------------------------------------------------------------- lectura para el Repository (ACC-004)
    public String numero() {
        return numero;
    }

    public String nombreTitular() {
        return nombreTitular;
    }

    public int mesVencimiento() {
        return mesVencimiento;
    }

    public int anioVencimiento() {
        return anioVencimiento;
    }
}
