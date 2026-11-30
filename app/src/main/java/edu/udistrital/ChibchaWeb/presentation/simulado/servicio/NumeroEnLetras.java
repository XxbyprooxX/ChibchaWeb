package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

/** Convierte valores enteros a su representación en letras (español) para los cheques de comisión. */
public final class NumeroEnLetras {
    private static final String[] UNIDADES = {"", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho",
            "nueve", "diez", "once", "doce", "trece", "catorce", "quince", "dieciséis", "diecisiete", "dieciocho",
            "diecinueve", "veinte", "veintiuno", "veintidós", "veintitrés", "veinticuatro", "veinticinco",
            "veintiséis", "veintisiete", "veintiocho", "veintinueve"};
    private static final String[] DECENAS = {"", "", "", "treinta", "cuarenta", "cincuenta", "sesenta", "setenta",
            "ochenta", "noventa"};
    private static final String[] CENTENAS = {"", "ciento", "doscientos", "trescientos", "cuatrocientos",
            "quinientos", "seiscientos", "setecientos", "ochocientos", "novecientos"};

    private NumeroEnLetras() {
    }

    public static String convertir(long numero) {
        if (numero == 0) return "cero";
        if (numero < 0) return "menos " + convertir(-numero);
        StringBuilder sb = new StringBuilder();
        long milesMillones = numero / 1_000_000_000L;
        long millones = (numero / 1_000_000L) % 1000;
        long miles = (numero / 1000) % 1000;
        long resto = numero % 1000;
        if (milesMillones > 0) {
            sb.append(milesMillones == 1 ? "mil" : tresCifras(milesMillones) + " mil");
            if (millones == 0) sb.append(" millones");
            sb.append(' ');
        }
        if (millones > 0) {
            sb.append(millones == 1 && milesMillones == 0 ? "un millón" : apocopar(tresCifras(millones)) + " millones").append(' ');
        }
        if (miles > 0) {
            sb.append(miles == 1 ? "mil" : apocopar(tresCifras(miles)) + " mil").append(' ');
        }
        if (resto > 0) {
            sb.append(tresCifras(resto));
        }
        return sb.toString().trim().replaceAll("\\s+", " ");
    }

    private static String apocopar(String texto) {
        if (texto.endsWith("veintiuno")) return texto.substring(0, texto.length() - 9) + "veintiún";
        if (texto.endsWith("uno")) return texto.substring(0, texto.length() - 1);
        return texto;
    }

    private static String tresCifras(long n) {
        if (n == 100) return "cien";
        int c = (int) (n / 100);
        int r = (int) (n % 100);
        StringBuilder sb = new StringBuilder(CENTENAS[c]);
        if (r > 0) {
            if (sb.length() > 0) sb.append(' ');
            if (r < 30) {
                sb.append(UNIDADES[r]);
            } else {
                sb.append(DECENAS[r / 10]);
                if (r % 10 > 0) sb.append(" y ").append(UNIDADES[r % 10]);
            }
        }
        return sb.toString();
    }
}
