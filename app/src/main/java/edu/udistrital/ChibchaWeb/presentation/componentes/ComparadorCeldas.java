package edu.udistrital.ChibchaWeb.presentation.componentes;

import java.math.BigDecimal;
import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Comparador para el ordenamiento de las tablas. Reconoce los formatos que muestra la interfaz:
 * fechas dd/MM/yyyy [HH:mm], montos en pesos ($ 1.234.567), números, insignias de estado y códigos
 * con parte numérica (TCK-00012, SOL-416), que se ordenan de forma natural. El resto usa Collator (es-CO).
 */
public class ComparadorCeldas implements Comparator<Object> {
    private static final Pattern FECHA = Pattern.compile("^(\\d{2})/(\\d{2})/(\\d{4})(?: (\\d{2}):(\\d{2}))?$");
    private static final Pattern MONEDA = Pattern.compile("^-?\\s*\\$\\s*[\\d.]+(,\\d+)?$");
    private static final Pattern TROZOS = Pattern.compile("\\d+|\\D+");
    private final Collator collator = Collator.getInstance(Locale.forLanguageTag("es-CO"));

    @Override
    public int compare(Object a, Object b) {
        if (a == null || b == null) {
            return a == null ? (b == null ? 0 : -1) : 1;
        }
        if (a instanceof Number na && b instanceof Number nb) {
            return new BigDecimal(na.toString()).compareTo(new BigDecimal(nb.toString()));
        }
        String sa = texto(a);
        String sb = texto(b);
        String fa = claveFecha(sa);
        String fb = claveFecha(sb);
        if (fa != null && fb != null) {
            return fa.compareTo(fb);
        }
        BigDecimal ma = monto(sa);
        BigDecimal mb = monto(sb);
        if (ma != null && mb != null) {
            return ma.compareTo(mb);
        }
        return natural(sa, sb);
    }

    private static String texto(Object o) {
        if (o instanceof javax.swing.JLabel l) {
            return l.getText() == null ? "" : l.getText();
        }
        return o.toString();
    }

    private static String claveFecha(String s) {
        Matcher m = FECHA.matcher(s.trim());
        if (!m.matches()) {
            return null;
        }
        String hora = m.group(4) == null ? "0000" : m.group(4) + m.group(5);
        return m.group(3) + m.group(2) + m.group(1) + hora;
    }

    private static BigDecimal monto(String s) {
        String limpio = s.replace(' ', ' ').trim();
        if (!MONEDA.matcher(limpio).matches()) {
            return null;
        }
        String digitos = limpio.replaceAll("[\\s$]", "").replace(".", "").replace(',', '.');
        return new BigDecimal(digitos);
    }

    private int natural(String a, String b) {
        Matcher ma = TROZOS.matcher(a);
        Matcher mb = TROZOS.matcher(b);
        while (ma.find() && mb.find()) {
            String ta = ma.group();
            String tb = mb.group();
            int r;
            if (Character.isDigit(ta.charAt(0)) && Character.isDigit(tb.charAt(0))) {
                r = new BigDecimal(ta).compareTo(new BigDecimal(tb));
            } else {
                r = collator.compare(ta, tb);
            }
            if (r != 0) {
                return r;
            }
        }
        return Integer.compare(a.length(), b.length());
    }
}
