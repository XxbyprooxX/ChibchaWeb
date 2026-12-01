package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.InformeEstructura;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Distribuidor autorizado (es un Pagador, RF-17). Template Method: <b>ConcreteClass</b>.
 * Las ventas y el Iterator llegan con DIST-006/007 (fuera del contrato).
 *
 * @trace dominio:Distribuidor CU-ACC-005 CU-DIST-002 CU-DIST-003
 */
public class Distribuidor extends Pagador {
    public static final String MENSAJE_CODIGO = "El ID de distribuidor debe tener el formato DIS-000.";

    private static final Pattern CODIGO = Pattern.compile("^DIS-\\d{3}$");

    private String codigoDistribuidor;
    private final CategoriaDistribuidor categoria;

    public Distribuidor(Long id, TipoIdentificacion tipoIdentificacion, String identificacion, String nombreCompleto,
                        String correo, String telefono, Direccion direccion, Usuario cuenta,
                        String codigoDistribuidor, CategoriaDistribuidor categoria) {
        super(id, tipoIdentificacion, identificacion, nombreCompleto, correo, telefono, direccion, cuenta);
        this.codigoDistribuidor = texto(codigoDistribuidor);
        this.categoria = Objects.requireNonNull(categoria, "categoria");
    }

    /** Paso variable: estructura del código de distribuidor. */
    @Override
    protected boolean verificarEstructuraEspecifica(InformeEstructura informe) {
        return informe.exigir(validarCodigoDistribuidor(), MENSAJE_CODIGO);
    }

    /** DIST-003 (T1 = a): el código del distribuidor se puede corregir; la categoría la decide DIST-007. */
    public void cambiarCodigoDistribuidor(String nuevoCodigo) {
        this.codigoDistribuidor = texto(nuevoCodigo);
    }

    public boolean validarCodigoDistribuidor() {
        return CODIGO.matcher(codigoDistribuidor).matches();
    }

    public boolean tieneCodigoDistribuidor(String codigo) {
        return codigoDistribuidor.equalsIgnoreCase(texto(codigo));
    }

    public CategoriaDistribuidor categoria() {
        return categoria;
    }

    // ---------------------------------------------------------------- lectura para el Repository (ACC-004)
    public String codigoDistribuidor() {
        return codigoDistribuidor;
    }
}
