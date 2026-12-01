package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.InformeEstructura;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Empleado de ChibchaWeb. El personal de soporte es un Empleado del área de Soporte Técnico con nivel asignado.
 * Template Method: <b>ConcreteClass</b>.
 *
 * @trace dominio:Empleado CU-ACC-005
 */
public class Empleado extends Persona {
    public static final String MENSAJE_CODIGO = "El ID de empleado debe tener el formato EMP-000.";
    public static final String MENSAJE_NIVEL = "Solo el personal de Soporte Técnico tiene nivel de soporte.";

    private static final Pattern CODIGO = Pattern.compile("^EMP-\\d{3}$");

    private String codigoEmpleado;
    private AreaEmpleado area;
    private NivelSoporte nivelSoporte;

    public Empleado(Long id, TipoIdentificacion tipoIdentificacion, String identificacion, String nombreCompleto,
                    String correo, String telefono, Direccion direccion, Usuario cuenta,
                    String codigoEmpleado, AreaEmpleado area, NivelSoporte nivelSoporte) {
        super(id, tipoIdentificacion, identificacion, nombreCompleto, correo, telefono, direccion, cuenta);
        this.codigoEmpleado = texto(codigoEmpleado);
        this.area = Objects.requireNonNull(area, "area");
        this.nivelSoporte = nivelSoporte;
    }

    /** Paso variable: código de empleado y nivel de soporte solo si el área es Soporte Técnico. */
    @Override
    protected boolean verificarEstructuraEspecifica(InformeEstructura informe) {
        boolean valida = informe.exigir(validarCodigoEmpleado(), MENSAJE_CODIGO);
        valida &= informe.exigir(nivelSoporte == null || area.esSoporteTecnico(), MENSAJE_NIVEL);
        return valida;
    }

    /**
     * EMP-003 (decisión V1 = a): código, área y nivel de soporte nuevos; el modelo v15 solo cambia el nivel. El nivel
     * es solo para el área de Soporte Técnico (lo comprueba ACC-005 antes de aplicarlo).
     */
    public void cambiarDatosLaborales(String nuevoCodigo, AreaEmpleado nuevaArea, NivelSoporte nuevoNivel) {
        Objects.requireNonNull(nuevaArea, "area");
        if (nuevoNivel != null && !nuevaArea.esSoporteTecnico()) {
            throw new IllegalArgumentException(MENSAJE_NIVEL);
        }
        this.codigoEmpleado = texto(nuevoCodigo);
        this.area = Objects.requireNonNull(nuevaArea, "area");
        this.nivelSoporte = nuevoNivel;
    }

    public boolean validarCodigoEmpleado() {
        return CODIGO.matcher(codigoEmpleado).matches();
    }

    public boolean perteneceAArea(String codigoArea) {
        return area.tieneCodigo(codigoArea);
    }

    /**
     * Indica si el empleado atiende el nivel recibido: falso si no es de Soporte Técnico o aún no tiene nivel
     * (operación del modelo; la usa el State del Ticket al tomarlo, TCK-005 K2).
     */
    public boolean atiendeNivel(NivelSoporte nivel) {
        return nivel != null && area.esSoporteTecnico()
                && nivelSoporte().map(n -> n.numero() == nivel.numero()).orElse(false);
    }

    public boolean tieneCodigoEmpleado(String codigo) {
        return codigoEmpleado.equalsIgnoreCase(texto(codigo));
    }

    // ---------------------------------------------------------------- lectura para el Repository (ACC-004)
    public String codigoEmpleado() {
        return codigoEmpleado;
    }

    public AreaEmpleado area() {
        return area;
    }

    public java.util.Optional<NivelSoporte> nivelSoporte() {
        return java.util.Optional.ofNullable(nivelSoporte);
    }
}
