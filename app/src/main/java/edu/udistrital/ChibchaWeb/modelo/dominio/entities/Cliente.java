package edu.udistrital.ChibchaWeb.modelo.dominio.entities;

import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.Direccion;
import edu.udistrital.ChibchaWeb.modelo.dominio.valueobjects.InformeEstructura;

import java.util.ArrayList;
import java.util.List;

/**
 * Cliente directo de ChibchaWeb. Template Method: <b>ConcreteClass</b>.
 *
 * @trace dominio:Cliente CU-ACC-005
 */
public class Cliente extends Pagador {
    public static final String MENSAJE_DIRECCION = "La dirección y la ciudad son obligatorias para clientes.";
    public static final String MENSAJE_SITIO = "Seleccione el paquete de hosting y el plan de pago.";
    public static final String MENSAJE_TARJETA = "Ingrese los datos de la tarjeta de crédito.";

    private final List<SitioWeb> sitiosWeb = new ArrayList<>();
    private final List<Dominio> dominios = new ArrayList<>();

    public Cliente(Long id, TipoIdentificacion tipoIdentificacion, String identificacion, String nombreCompleto,
                   String correo, String telefono, Direccion direccion, Usuario cuenta) {
        super(id, tipoIdentificacion, identificacion, nombreCompleto, correo, telefono, direccion, cuenta);
    }

    /** Paso variable: dirección completa (RF-04), al menos un sitio con plan y periodo, y al menos una tarjeta (RF-01). */
    @Override
    protected boolean verificarEstructuraEspecifica(InformeEstructura informe) {
        boolean direccionValida = direccion().map(d -> d.estaCompleta() && d.validarCodigoPostal()).orElse(false);
        boolean valida = informe.exigir(direccionValida, MENSAJE_DIRECCION);
        valida &= informe.exigir(!sitiosWeb.isEmpty(), MENSAJE_SITIO);
        valida &= informe.exigir(tieneTarjetas(), MENSAJE_TARJETA);
        return valida;
    }

    /** El sitio debe tener plan de hosting y periodo de pago (lo garantiza el constructor de SitioWeb). */
    public void agregarSitio(SitioWeb sitio) {
        sitiosWeb.add(sitio);
    }

    public boolean tieneSitiosActivos() {
        return sitiosWeb.stream().anyMatch(SitioWeb::estaActivo);
    }

    // ---------------------------------------------------------------- lectura para el Repository (ACC-004)
    /** DOM-002: el dominio que el registrador asignó pasa a ser parte del cliente (composición). */
    public void agregarDominio(Dominio dominio) {
        dominios.add(java.util.Objects.requireNonNull(dominio, "dominio"));
    }

    public List<Dominio> dominios() {
        return List.copyOf(dominios);
    }

    public List<SitioWeb> sitiosWeb() {
        return List.copyOf(sitiosWeb);
    }
}
