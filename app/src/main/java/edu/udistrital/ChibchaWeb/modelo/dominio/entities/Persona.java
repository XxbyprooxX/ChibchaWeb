package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.InformeEstructura;

import java.util.Objects;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Datos personales comunes a clientes, empleados y distribuidores. Conjunto de generalización {complete, disjoint}.
 * <p>Patrón Template Method (Gamma et al. 1994; estructura de Kuchana 2004, cap. "Template Method"):
 * <b>AbstractClass</b>. {@link #verificarEstructura(InformeEstructura)} es el método plantilla (final) de ACC-005
 * "Verificar estructura de los datos según el rol"; {@link #verificarEstructuraEspecifica(InformeEstructura)} es el
 * paso variable que implementa cada ConcreteClass (Cliente, Empleado, Distribuidor).
 *
 * @trace dominio:Persona CU-ACC-005 DA-ACC-005
 */
public abstract class Persona extends EntidadBase {
    public static final String MENSAJE_NOMBRE = "El nombre completo debe tener entre 3 y 80 letras.";
    public static final String MENSAJE_CORREO = "El correo electrónico no tiene un formato válido.";
    public static final String MENSAJE_TELEFONO = "El teléfono debe contener entre 7 y 13 dígitos.";

    private static final Pattern NOMBRE = Pattern.compile("^[\\p{L} .&'-]{3,80}$");
    private static final Pattern CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");
    private static final Pattern TELEFONO = Pattern.compile("^\\+?\\d{7,13}$");

    private TipoIdentificacion tipoIdentificacion;
    private String identificacion;
    private String nombreCompleto;
    private String correo;
    private String telefono;
    private Direccion direccion;
    private final Usuario cuenta;

    protected Persona(Long id, TipoIdentificacion tipoIdentificacion, String identificacion, String nombreCompleto,
                      String correo, String telefono, Direccion direccion, Usuario cuenta) {
        super(id);
        this.tipoIdentificacion = Objects.requireNonNull(tipoIdentificacion, "tipoIdentificacion");
        this.identificacion = texto(identificacion);
        this.nombreCompleto = texto(nombreCompleto);
        this.correo = texto(correo);
        this.telefono = texto(telefono);
        this.direccion = direccion;
        this.cuenta = cuenta;
    }

    /**
     * CLI-002 «Editar Datos Personales» ({@code Persona.setCorreo/setTelefono/setDireccion} de la orquestación de
     * {@code modificarPerfil} en el modelo v15; por la decisión U1 = a también nombre e identificación, como la GUI).
     * La Capa de Servicios valida los datos (ACC-005) antes de aplicarlos.
     */
    public void actualizarDatosPersonales(TipoIdentificacion nuevoTipo, String nuevaIdentificacion, String nuevoNombre,
                                          String nuevoCorreo, String nuevoTelefono, Direccion nuevaDireccion) {
        this.tipoIdentificacion = Objects.requireNonNull(nuevoTipo, "tipoIdentificacion");
        this.identificacion = texto(nuevaIdentificacion);
        this.nombreCompleto = texto(nuevoNombre);
        this.correo = texto(nuevoCorreo);
        this.telefono = texto(nuevoTelefono);
        this.direccion = nuevaDireccion;
    }

    /** Método plantilla sin informe, con la firma del modelo v15. */
    public final boolean verificarEstructura() {
        return verificarEstructura(new InformeEstructura());
    }

    /**
     * Método plantilla {leaf}: campos obligatorios → identificación → nombre → correo → teléfono → paso específico.
     * Todos los pasos se evalúan para informar todos los errores a la vez, como la GUI.
     */
    public final boolean verificarEstructura(InformeEstructura informe) {
        boolean valida = tieneCamposObligatorios();
        valida &= informe.exigir(validarIdentificacion(),
                "La identificación no cumple el formato de " + tipoIdentificacion.describirFormato() + ".");
        valida &= informe.exigir(validarNombreCompleto(), MENSAJE_NOMBRE);
        valida &= informe.exigir(validarFormatoCorreo(), MENSAJE_CORREO);
        valida &= informe.exigir(validarFormatoTelefono(), MENSAJE_TELEFONO);
        valida &= verificarEstructuraEspecifica(informe);
        return valida;
    }

    /** Paso variable del método plantilla: cada tipo de perfil verifica sus campos propios. */
    protected abstract boolean verificarEstructuraEspecifica(InformeEstructura informe);

    public boolean tieneCamposObligatorios() {
        return !identificacion.isEmpty() && !nombreCompleto.isEmpty() && !correo.isEmpty() && !telefono.isEmpty();
    }

    public boolean validarIdentificacion() {
        return tipoIdentificacion.validarFormato(identificacion);
    }

    public boolean validarNombreCompleto() {
        return NOMBRE.matcher(nombreCompleto).matches();
    }

    public boolean validarFormatoCorreo() {
        return CORREO.matcher(correo).matches();
    }

    public boolean validarFormatoTelefono() {
        return TELEFONO.matcher(telefono).matches();
    }

    public boolean tieneIdentificacion(String codigoTipo, String otraIdentificacion) {
        return tipoIdentificacion.tieneCodigo(codigoTipo) && identificacion.equalsIgnoreCase(texto(otraIdentificacion));
    }

    public boolean tieneCorreo(String otroCorreo) {
        return correo.equalsIgnoreCase(texto(otroCorreo));
    }

    public boolean tieneNombreUsuario(String nombreUsuario) {
        return cuenta != null && cuenta.tieneNombreUsuario(nombreUsuario);
    }

    /** ¿Esta persona es la dueña de la cuenta? (la navegación va de Persona a Usuario) */
    public boolean esDuenaDe(Usuario usuario) {
        return cuenta != null && usuario != null && cuenta.tieneNombreUsuario(usuario.nombreUsuario());
    }

    public String nombreCompleto() {
        return nombreCompleto;
    }

    public Optional<Direccion> direccion() {
        return Optional.ofNullable(direccion);
    }

    protected static String texto(String valor) {
        return valor == null ? "" : valor.trim();
    }

    // ---------------------------------------------------------------- lectura para el Repository (ACC-004)
    public TipoIdentificacion tipoIdentificacion() {
        return tipoIdentificacion;
    }

    public String identificacion() {
        return identificacion;
    }

    public String correo() {
        return correo;
    }

    public String telefono() {
        return telefono;
    }

    /** Cuenta de acceso de la persona [1] (Persona.cuenta del modelo). */
    public Usuario cuenta() {
        return cuenta;
    }
}
