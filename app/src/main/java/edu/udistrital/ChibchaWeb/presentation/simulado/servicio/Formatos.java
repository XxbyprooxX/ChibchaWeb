package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import java.math.BigDecimal;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public final class Formatos {
    private static final Locale CO = Locale.forLanguageTag("es-CO");
    private static final DateTimeFormatter FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Formatos() {
    }

    public static String moneda(BigDecimal valor) {
        NumberFormat nf = NumberFormat.getCurrencyInstance(CO);
        nf.setMaximumFractionDigits(0);
        return valor == null ? "" : nf.format(valor);
    }

    public static String fecha(LocalDate f) {
        return f == null ? "—" : FECHA.format(f);
    }

    public static String fechaHora(LocalDateTime f) {
        return f == null ? "—" : FECHA_HORA.format(f);
    }

    /**
     * Interpreta un monto escrito por el usuario. Acepta "150000", "150.000", "150.000,50", "$ 150.000",
     * "150000,5" y "150000.50" (punto decimal solo si no hay separador de miles).
     *
     * @throws NumberFormatException si el texto no representa un monto válido
     */
    public static BigDecimal parsearMonto(String texto) {
        String s = texto == null ? "" : texto.replace('\u00A0', ' ').replaceAll("[\\s$]", "");
        if (s.matches("\\d{1,3}(\\.\\d{3})+(,\\d+)?")) {
            s = s.replace(".", "").replace(',', '.');
        } else if (s.matches("\\d+,\\d+")) {
            s = s.replace(',', '.');
        } else if (!s.matches("\\d+(\\.\\d+)?")) {
            throw new NumberFormatException("Monto inválido: " + texto);
        }
        return new BigDecimal(s);
    }

    public static String porcentaje(BigDecimal p) {
        return p == null ? "" : p.stripTrailingZeros().toPlainString() + " %";
    }
}
