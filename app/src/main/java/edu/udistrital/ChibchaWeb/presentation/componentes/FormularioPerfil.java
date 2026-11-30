package edu.udistrital.ChibchaWeb.presentation.componentes;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.AlmacenDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Formatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.Seguridad;
import edu.udistrital.ChibchaWeb.presentation.tema.Tema;

import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Year;

/**
 * Formulario de perfil reutilizado por ACC-004, CLI-002, EMP-002/003 y DIST-002/003.
 * Los campos que se muestran dependen del {@link Modo}, según las notas de los diagramas de actividades.
 */
public class FormularioPerfil extends JPanel {
    public enum Modo {
        REGISTRO_CLIENTE, EDICION_CLIENTE, CREAR_EMPLEADO, EDITAR_EMPLEADO, CREAR_DISTRIBUIDOR, EDITAR_DISTRIBUIDOR;

        boolean esCliente() { return this == REGISTRO_CLIENTE || this == EDICION_CLIENTE; }
        boolean esEmpleado() { return this == CREAR_EMPLEADO || this == EDITAR_EMPLEADO; }
        boolean esDistribuidor() { return this == CREAR_DISTRIBUIDOR || this == EDITAR_DISTRIBUIDOR; }
        boolean esCreacion() { return this == REGISTRO_CLIENTE || this == CREAR_EMPLEADO || this == CREAR_DISTRIBUIDOR; }
    }

    private final Modo modo;
    private final PuertoCatalogos almacen;

    private final JComboBox<TipoIdentificacion> tipoId;
    private final CampoTexto identificacion = new CampoTexto("Ej. 1020304050");
    private final CampoTexto nombre = new CampoTexto("Nombres y apellidos / razón social");
    private final CampoTexto telefono = new CampoTexto("Ej. 3104567890");
    private final CampoTexto correo = new CampoTexto("nombre@dominio.com");
    private final CampoTexto direccion = new CampoTexto("Calle / Carrera, número");
    private final CampoTexto ciudad = new CampoTexto("Ciudad");
    private final CampoTexto departamento = new CampoTexto("Departamento");
    private final CampoTexto pais = new CampoTexto("País");
    private final CampoTexto codigoPostal = new CampoTexto("Código postal");
    private final CampoTexto usuario = new CampoTexto("Usuario o nickname");
    private final CampoClave clave;
    private final CampoClave confirmacion;
    private final CampoTexto codigoEmpleado = new CampoTexto("EMP-000");
    private final JComboBox<AreaEmpleado> area;
    private final JComboBox<NivelSoporte> nivel;
    private final CampoTexto codigoDistribuidor = new CampoTexto("DIS-000");
    private final JComboBox<PlanHosting> plan;
    private final JComboBox<PeriodoPago> periodo;
    private final JLabel resumenCosto = new JLabel(" ");
    private final JCheckBox actualizarTarjeta = new JCheckBox("Registrar una nueva tarjeta de crédito como modo de pago");
    private final JComboBox<FranquiciaTarjeta> franquicia;
    private final CampoTexto numeroTarjeta = new CampoTexto("Número de la tarjeta");
    private final CampoTexto titular = new CampoTexto("Como aparece en la tarjeta");
    private final JComboBox<Integer> mes;
    private final JComboBox<Integer> anio;
    private final CampoClave cvv = new CampoClave("CVV");

    public FormularioPerfil(Modo modo, PuertoCatalogos catalogos) {
        super(new BorderLayout());
        this.almacen = catalogos;
        this.modo = modo;
        setOpaque(false);
        tipoId = Componentes.combo(almacen.tiposIdentificacion().toArray(new TipoIdentificacion[0]));
        area = Componentes.combo(almacen.areas().toArray(new AreaEmpleado[0]));
        nivel = Componentes.combo(almacen.niveles().toArray(new NivelSoporte[0]));
        plan = Componentes.combo(almacen.planes().toArray(new PlanHosting[0]));
        periodo = Componentes.combo(almacen.periodos().toArray(new PeriodoPago[0]));
        franquicia = Componentes.combo(almacen.franquicias().toArray(new FranquiciaTarjeta[0]));
        Integer[] meses = new Integer[12];
        for (int i = 0; i < 12; i++) meses[i] = i + 1;
        Integer[] anios = new Integer[10];
        for (int i = 0; i < 10; i++) anios[i] = Year.now().getValue() + i;
        mes = Componentes.combo(meses);
        anio = Componentes.combo(anios);
        boolean claveOpcional = !modo.esCreacion();
        boolean temporal = modo == Modo.CREAR_EMPLEADO || modo == Modo.CREAR_DISTRIBUIDOR;
        clave = new CampoClave(claveOpcional ? "Dejar vacío para conservar" : temporal ? "Contraseña temporal" : "Mínimo 8 caracteres");
        confirmacion = new CampoClave("Repita la contraseña");
        if (modo.esDistribuidor()) {
            tipoId.setSelectedItem(almacen.tiposIdentificacion().get(1));
        }
        construir(claveOpcional, temporal);
    }

    private void construir(boolean claveOpcional, boolean temporal) {
        FormularioBuilder f = new FormularioBuilder(2);
        f.seccion("Datos personales", modo.esDistribuidor() ? "Información de la empresa distribuidora" : null);
        f.obligatorio("Tipo de identificación", tipoId);
        f.obligatorio(modo.esDistribuidor() || modo.esCliente() ? "Cédula / NIT" : "Cédula", identificacion);
        f.campoAncho("Nombre completo", nombre, true);
        if (modo.esEmpleado()) {
            f.obligatorio("ID empleado", codigoEmpleado);
            f.obligatorio("Rol dentro de la empresa", area);
            f.campo("Nivel de soporte (solo área de soporte)", nivel);
            f.espacioVacio();
            area.addActionListener(e -> actualizarNivel());
            actualizarNivel();
        }
        if (modo.esDistribuidor()) {
            f.obligatorio("ID distribuidor", codigoDistribuidor);
            f.espacioVacio();
        }
        f.obligatorio("Correo electrónico", correo);
        f.obligatorio("Número de teléfono", telefono);

        if (modo.esCliente()) {
            f.seccion("Ubicación", "Dirección de facturación del cliente");
            f.campoAncho("Dirección", direccion, true);
            f.obligatorio("Ciudad", ciudad);
            f.campo("Departamento", departamento);
            f.campo("País", pais);
            f.campo("Código postal", codigoPostal);
            pais.setText("Colombia");
        }

        f.seccion("Credenciales de acceso", temporal
                ? "La contraseña es temporal: el usuario deberá cambiarla con la opción Recuperar Contraseña."
                : claveOpcional ? "Complete la contraseña solo si desea cambiarla." : null);
        f.obligatorio("Usuario / Nickname", usuario);
        if (temporal) {
            JPanel fila = new JPanel(new BorderLayout(8, 0));
            fila.setOpaque(false);
            fila.add(clave, BorderLayout.CENTER);
            fila.add(new Boton("Generar", Boton.Variante.SECUNDARIO, e -> {
                String c = "Tmp" + Seguridad.codigoAlfanumerico(5).toLowerCase() + "#" + Seguridad.codigoNumerico(2);
                clave.setText(c);
                confirmacion.setText(c);
                clave.mostrar(true);
            }), BorderLayout.EAST);
            f.campo("Contraseña temporal", fila, 1, true);
        } else {
            f.campo(claveOpcional ? "Nueva contraseña" : "Contraseña", clave, 1, !claveOpcional);
        }
        f.campo("Confirmar contraseña", confirmacion, 1, !claveOpcional);

        if (modo.esCliente()) {
            f.seccion("Servicio de hosting", "Tipo de paquete a comprar y plan de pago");
            f.obligatorio("Tipo de paquete", plan);
            f.obligatorio("Plan de pago", periodo);
            resumenCosto.setFont(Tema.negrita());
            resumenCosto.setForeground(Tema.PRIMARIO);
            f.componente(resumenCosto);
            plan.addActionListener(e -> actualizarCosto());
            periodo.addActionListener(e -> actualizarCosto());
            actualizarCosto();

            f.seccion("Modo de pago", "Tarjeta de crédito VISA, MASTERCARD o DINERS");
            if (modo == Modo.EDICION_CLIENTE) {
                actualizarTarjeta.setOpaque(false);
                actualizarTarjeta.setFont(Tema.normal());
                actualizarTarjeta.addActionListener(e -> habilitarTarjeta(actualizarTarjeta.isSelected()));
                f.componente(actualizarTarjeta);
            }
            f.obligatorio("Franquicia", franquicia);
            f.obligatorio("Número de tarjeta", numeroTarjeta);
            f.campoAncho("Nombre del titular", titular, true);
            JPanel venc = new JPanel(new java.awt.GridLayout(1, 2, 8, 0));
            venc.setOpaque(false);
            venc.add(mes);
            venc.add(anio);
            f.campo("Vencimiento (mes / año)", venc, 1, true);
            f.campo("Código de seguridad", cvv, 1, true);
            habilitarTarjeta(modo == Modo.REGISTRO_CLIENTE);
        }
        add(f.construir(), BorderLayout.CENTER);
    }

    private void actualizarNivel() {
        AreaEmpleado a = (AreaEmpleado) area.getSelectedItem();
        nivel.setEnabled(a != null && a.getRolAsociado() == Rol.SOPORTE);
    }

    private void habilitarTarjeta(boolean activo) {
        for (JComponent c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}) {
            c.setEnabled(activo);
        }
    }

    private void actualizarCosto() {
        PlanHosting p = (PlanHosting) plan.getSelectedItem();
        PeriodoPago pp = (PeriodoPago) periodo.getSelectedItem();
        if (p == null || pp == null) {
            resumenCosto.setText(" ");
            return;
        }
        BigDecimal bruto = p.getPrecioMensual().multiply(BigDecimal.valueOf(pp.getNumeroMeses()));
        BigDecimal total = bruto.subtract(bruto.multiply(pp.getPorcentajeDescuento())
                .divide(BigDecimal.valueOf(100), 0, RoundingMode.HALF_UP));
        resumenCosto.setText("<html>" + p.getNombre() + ": " + p.getDescripcion() + "<br>Total del periodo: "
                + Formatos.moneda(total) + (pp.getPorcentajeDescuento().signum() > 0
                ? "  (descuento " + Formatos.porcentaje(pp.getPorcentajeDescuento()) + ")" : "") + "</html>");
    }

    public Modo getModo() {
        return modo;
    }

    public DatosPerfil obtenerDatos() {
        DatosPerfil d = new DatosPerfil();
        d.tipoIdentificacion = (TipoIdentificacion) tipoId.getSelectedItem();
        d.identificacion = identificacion.valor();
        d.nombreCompleto = nombre.valor();
        d.correo = correo.valor();
        d.telefono = telefono.valor();
        d.direccion = new Direccion(direccion.valor(), ciudad.valor(), departamento.valor(), pais.valor(),
                codigoPostal.valor());
        d.nombreUsuario = usuario.valor();
        d.credencial = clave.valor();
        d.confirmacionCredencial = confirmacion.valor();
        d.incluyeCredencial = modo.esCreacion() || !d.credencial.isEmpty();
        d.codigoEmpleado = codigoEmpleado.valor();
        d.area = (AreaEmpleado) area.getSelectedItem();
        // Un campo deshabilitado no envía valor: el nivel solo se diligencia para el área de soporte (ADR-005).
        d.nivelSoporte = nivel.isEnabled() ? (NivelSoporte) nivel.getSelectedItem() : null;
        d.codigoDistribuidor = codigoDistribuidor.valor();
        d.plan = (PlanHosting) plan.getSelectedItem();
        d.periodoPago = (PeriodoPago) periodo.getSelectedItem();
        d.incluyeTarjeta = modo == Modo.REGISTRO_CLIENTE || (modo == Modo.EDICION_CLIENTE && actualizarTarjeta.isSelected());
        d.franquicia = (FranquiciaTarjeta) franquicia.getSelectedItem();
        d.numeroTarjeta = numeroTarjeta.valor();
        d.nombreTitular = titular.valor();
        d.mesVencimiento = mes.getSelectedItem() == null ? 0 : (Integer) mes.getSelectedItem();
        d.anioVencimiento = anio.getSelectedItem() == null ? 0 : (Integer) anio.getSelectedItem();
        d.codigoSeguridad = cvv.valor();
        return d;
    }

    public void cargar(Persona p) {
        limpiar();
        tipoId.setSelectedItem(p.getTipoIdentificacion());
        identificacion.setText(p.getIdentificacion());
        nombre.setText(p.getNombreCompleto());
        correo.setText(p.getCorreo());
        telefono.setText(p.getTelefono());
        usuario.setText(p.getNombreUsuario());
        Direccion dir = p.getDireccion();
        direccion.setText(dir.getLinea());
        ciudad.setText(dir.getCiudad());
        departamento.setText(dir.getDepartamento());
        pais.setText(dir.getPais());
        codigoPostal.setText(dir.getCodigoPostal());
        if (p instanceof Empleado e) {
            codigoEmpleado.setText(e.getCodigoEmpleado());
            area.setSelectedItem(e.getArea());
            if (e.getNivelSoporte() != null) nivel.setSelectedItem(e.getNivelSoporte());
            actualizarNivel();
        }
        if (p instanceof Distribuidor d) {
            codigoDistribuidor.setText(d.getCodigoDistribuidor());
        }
        if (p instanceof Cliente c) {
            plan.setSelectedItem(c.getPlan());
            periodo.setSelectedItem(c.getPeriodoPago());
            TarjetaCredito t = c.getTarjetaPredeterminada();
            if (t != null) {
                franquicia.setSelectedItem(t.getFranquicia());
                numeroTarjeta.setGuia("Actual: " + t.getNumeroEnmascarado());
                titular.setText(t.getNombreTitular());
                mes.setSelectedItem(t.getMesVencimiento());
                anio.setSelectedItem(t.getAnioVencimiento());
            }
            actualizarCosto();
        }
    }

    public void limpiar() {
        for (CampoTexto c : new CampoTexto[]{identificacion, nombre, telefono, correo, direccion, ciudad, departamento,
                codigoPostal, usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular}) {
            c.setText("");
        }
        pais.setText("Colombia");
        clave.setText("");
        confirmacion.setText("");
        cvv.setText("");
        actualizarTarjeta.setSelected(false);
        if (modo == Modo.EDICION_CLIENTE) {
            habilitarTarjeta(false);
        }
    }

    public void enfocarPrimero() {
        identificacion.requestFocusInWindow();
    }
}
