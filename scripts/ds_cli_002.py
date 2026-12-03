"""DS-CLI-002 Modificar Perfil Cliente, tomado literalmente del código (un solo diagrama UML 2.x).

Fuentes: GestionClientePanel y MenuOpciones (tarjeta «Modificar Perfil»), Navegador.ir, ModificarPerfilClientePanel
(constructor, alMostrar, guardar), Vista, FormularioPerfil (cargar, limpiar, obtenerDatos), ModificarPerfilClienteControlador
(validar, actualizarCliente, reflejarEnLaGui), ValidarDatosControlador, ValidacionMapper, ModificarPerfilCliente
(ejecutar, modificar, aplicarModoDePago, buscar), AplicadorDatosPerfil, Cliente, Usuario, SitioWeb y TarjetaCredito del
dominio y ServicioPerfiles (espejo en la GUI).

CLI-002 «include» ACC-005 Validar Datos: el código valida dos veces (la pantalla sobre la copia de la GUI y la Capa de
Servicios sobre PostgreSQL, diferencia N2 de docs/trazabilidad/CU-CLI-002.md); cada validación es un ``ref`` a DS-ACC-005
con su mensaje de entrada y su retorno por las compuertas (Gates) del marco.

Las pantallas GestionClientePanel y ModificarPerfilClientePanel se ejemplifican en DS-ACC-002 (registrarVistas, rol
CLIENTE): este módulo también dibuja sus constructores, que DS-ACC-002 llama en ese punto.
"""
from __future__ import annotations

from ds_acc_001 import declarar_formulario, construir_formulario, fila_botones
from ds_acc_004 import dibujar_limpiar, diagrama_obtener_datos, diagrama_mapper, mapear_a_datos

NOTA_REPOSITORIO = "Lo devuelve {repo}; no tiene «create» en este diagrama porque lo ejemplifica el Repository."


# ================================================================================================ constructores (DS-ACC-002)
def constructor_vista(s, panel, args):
    """Constructor de Vista (superclase): encabezado con «Volver» y el panel contenido."""
    contenido = s.nueva("contenido", "JPanel", "Campo contenido de Vista (new JPanel(new BorderLayout())).")
    encabezado = s.nueva("encabezado", "EncabezadoVista", "Campo encabezado de Vista.")
    textos = s.nueva("textos", "JPanel", "Variable local del constructor de EncabezadoVista.")
    volver = s.nueva("volver", "Boton", "Botón «←  Volver» de EncabezadoVista (variable local).")
    s.m(panel, panel, "Vista", args)
    s.c(panel, contenido, "JPanel", "new BorderLayout()")
    s.c(panel, encabezado, "EncabezadoVista", "titulo, descripcion, rutaPadre == null ? null : e -> volver()")
    s.c(encabezado, textos, "JPanel")
    with s.frag("opt", "[alVolver != null]"):
        s.c(encabezado, volver, "Boton", '"←  Volver", Boton.Variante.FANTASMA, alVolver')
        s.m(encabezado, textos, "add", "volver")
    s.m(encabezado, encabezado, "add", "textos, BorderLayout.CENTER")
    s.m(panel, panel, "add", "encabezado, BorderLayout.NORTH")
    s.m(panel, panel, "add", "contenido, BorderLayout.CENTER")
    return contenido


def desplazable(s, panel, componentes, contenido_desplazado, nombre_var):
    """Componentes.desplazable(contenido): PanelDesplazable dentro de un JScrollPane."""
    envoltura = s.nueva("", "PanelDesplazable", "new PanelDesplazable(contenido) en Componentes.desplazable.")
    scroll = s.nueva(nombre_var, "JScrollPane", f"JScrollPane de Componentes.desplazable (variable s); {nombre_var}.")
    s.m(panel, componentes, "desplazable", contenido_desplazado, "JScrollPane")
    s.c(componentes, envoltura, "PanelDesplazable", "contenido")
    s.m(envoltura, envoltura, "add", "contenido, BorderLayout.NORTH")
    s.c(componentes, scroll, "JScrollPane", "new PanelDesplazable(contenido)")
    s.r(componentes, panel, f"{nombre_var}: JScrollPane")
    return scroll


def constructor_gestion_cliente(s, L, gestion):
    """new GestionClientePanel(nav): menú de CLI-001 con la tarjeta «Modificar Perfil» (rol CLIENTE)."""
    sesion = s.existente(L["sesion"])
    cuerpo = s.nueva("cuerpo", "JPanel", "Variable local del constructor de GestionClientePanel.")
    menu = s.nueva("menu", "MenuOpciones", "Variable local del constructor de GestionClientePanel.")
    tiles = {sigla: s.nueva("", "Tile", f"Tarjeta «{titulo}» de MenuOpciones.agregar (new Tile(…), sin variable).")
             for sigla, titulo in (("MP", "Modificar Perfil"), ("OE", "Ordenar Eliminación de Perfil"),
                                   ("SE", "Solicitudes de Eliminación"))}
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    s.nota("GestionClientePanel: se omiten resumen (PanelDetalle) y tarjetaResumen (PanelTarjeta), que solo tienen "
           "JLabel e Insignia (como la decisión D6), y el interior de Tile (Avatar, JLabel y el MouseAdapter raton, "
           "cuyo mouseClicked ejecuta accion.run()).")
    contenido = constructor_vista(s, gestion, 'nav, "Gestión del Cliente", "CLI-001 · Seleccione la operación que '
                                              'desea realizar sobre el perfil.", Rutas.INICIO')
    s.c(gestion, cuerpo, "JPanel", "new BorderLayout(0, 20)")
    s.c(gestion, menu, "MenuOpciones", "3")
    s.m(menu, menu, "JPanel", "new GridLayout(0, columnas, 16, 16)")

    def agregar(sigla, titulo, codigo, ruta):
        s.m(gestion, menu, "agregar", f'"{sigla}", "{titulo}", "…", "{codigo}", () -> nav.ir(Rutas.{ruta})',
            "MenuOpciones")
        s.c(menu, tiles[sigla], "Tile", "sigla, titulo, descripcion, codigoCasoUso, color, accion")
        s.m(menu, menu, "add", "new Tile(…)")

    s.m(gestion, sesion, "rol", "", "Rol")
    s.r(sesion, gestion, "Rol")
    with s.frag("opt", "[Sesion.rol() == Rol.CLIENTE]"):
        agregar("MP", "Modificar Perfil", "CLI-002", "CLI_MODIFICAR")
        agregar("OE", "Ordenar Eliminación de Perfil", "CLI-004", "CLI_ORDENAR_ELIMINACION")
    s.m(gestion, sesion, "rol", "", "Rol")
    s.r(sesion, gestion, "Rol")
    with s.frag("opt", "[Sesion.rol() == Rol.ADMINISTRADOR]"):
        agregar("SE", "Solicitudes de Eliminación", "CLI-003", "CLI_SOLICITUDES")
    s.m(gestion, cuerpo, "add", "menu, BorderLayout.CENTER")
    desplazable(s, gestion, componentes, "cuerpo", "desplazamientoMenu")
    s.m(gestion, gestion, "getContenido", "", "JPanel")
    s.m(gestion, contenido, "add", "Componentes.desplazable(cuerpo), BorderLayout.CENTER")
    L.update(gestionCliente=gestion, tile_modificar=tiles["MP"])


def constructor_modificar_cliente(s, L, panel):
    """new ModificarPerfilClientePanel(nav): servicio, FormularioPerfil en modo EDICION_CLIENTE y botones."""
    nav = s.existente(L["nav"])
    servicios = s.existente(L["servicios"])
    simulados = s.existente(L["simulados"])
    catalogos = s.nueva("catalogos", "AlmacenSimulado", "PuertoCatalogos que recibe FormularioPerfil "
                                                        "(ServiciosSimulados.catalogos() devuelve new AlmacenSimulado()).")
    formulario = s.nueva("formulario", "FormularioPerfil", "Campo formulario de ModificarPerfilClientePanel.")
    W, componentes, f, panel_f, venc = declarar_formulario(s)
    tarjeta = s.nueva("tarjeta", "PanelTarjeta", "Variable local del constructor de ModificarPerfilClientePanel.")
    cancelar = s.nueva("", "Boton", 'new Boton("Cancelar", …) del constructor (sin variable).')
    guardar = s.nueva("", "Boton", 'new Boton("Guardar", …) del constructor (sin variable).')
    fila = s.nueva("p", "JPanel", "Fila de botones de Componentes.barraAcciones (filaBotones).")
    s.nota("FormularioPerfil se ejemplifica en modo EDICION_CLIENTE: claveOpcional = true, temporal = false; se "
           "ejecutan los fragmentos [modo.esCliente()] y [modo == Modo.EDICION_CLIENTE]. Se omiten JLabel, "
           "setFont/setOpaque/setBorder, conRelleno y estilizarCombo.")
    contenido = constructor_vista(s, panel, 'nav, "Modificar Perfil", "CLI-002 · Edite sus datos personales y su '
                                            'modo de pago.", Rutas.CLIENTES')
    s.m(panel, nav, "servicios", "", "ServiciosPresentacion")
    s.r(nav, panel, "servicios: ServiciosPresentacion")
    s.m(panel, servicios, "modificarPerfilCliente", "", "PuertoModificarPerfilCliente")
    s.r(servicios, panel, "servicio: PuertoModificarPerfilCliente")
    s.m(panel, nav, "servicios", "", "ServiciosPresentacion")
    s.r(nav, panel, "servicios: ServiciosPresentacion")
    s.m(panel, servicios, "catalogos", "", "PuertoCatalogos")
    s.m(servicios, simulados, "catalogos", "", "PuertoCatalogos")
    s.c(simulados, catalogos, "AlmacenSimulado")
    s.r(simulados, servicios, "PuertoCatalogos")
    s.r(servicios, panel, "catalogos: PuertoCatalogos")
    s.c(panel, formulario, "FormularioPerfil", "FormularioPerfil.Modo.EDICION_CLIENTE, nav.servicios().catalogos()")
    construir_formulario(s, formulario, catalogos, W, componentes, f, panel_f, venc)
    s.c(panel, tarjeta, "PanelTarjeta", "new BorderLayout()")
    s.m(panel, tarjeta, "add", "formulario, BorderLayout.CENTER")
    desplazamiento = desplazable(s, panel, componentes, "tarjeta", "desplazamiento")
    s.m(panel, panel, "getContenido", "", "JPanel")
    s.m(panel, contenido, "add", "desplazamiento, BorderLayout.CENTER")
    s.c(panel, cancelar, "Boton", '"Cancelar", Boton.Variante.SECUNDARIO, e -> volver()')
    s.c(panel, guardar, "Boton", '"Guardar", Boton.Variante.PRIMARIO, e -> guardar()')
    s.m(panel, componentes, "barraAcciones", 'new Boton("Cancelar", …), new Boton("Guardar", …)', "JPanel")
    fila_botones(s, componentes, componentes, fila, [cancelar, guardar], "FlowLayout.RIGHT, botones")
    s.r(componentes, panel, "JPanel")
    s.m(panel, panel, "getContenido", "", "JPanel")
    s.m(panel, contenido, "add", "Componentes.barraAcciones(…), BorderLayout.SOUTH")
    L.update({f"modificar_{k}": v for k, v in W.items()})
    L.update(modificar_panel=panel, modificar_formulario=formulario, modificar_guardar=guardar,
             modificar_cancelar=cancelar, modificar_desplazamiento=desplazamiento,
             modificar_servicio=L["modificarPerfilControlador"])


# ================================================================================================ DS-CLI-002
def construir(gen, paquete, Secuencia, principal, acc_005) -> dict:
    L = dict(gen.lifelines_acc_002)
    diagrama_principal(principal, L, acc_005)
    return {principal.nombre: principal}


def ir(s, L, nav, vista, alMostrar):
    """Navegador.ir(ruta): v.alMostrar(), tarjetas.show y los oyentes (BarraLateral.marcar y las migas)."""
    barra = s.existente(L["barraLateral"])
    superior = s.existente(L["barraSuperior"])
    elemento = s.existente(L["elementoMenu"])
    s.m(nav, vista, "alMostrar")
    alMostrar()
    s.m(nav, nav, "tarjetas.show", "contenedor, ruta")
    with s.frag("loop", "[o : oyentes]", "Oyentes registrados con nav.alCambiar: el de BarraLateral y el de "
                                         "BarraSuperior."):
        s.m(nav, barra, "marcar", "Rutas.moduloDe(v.getRuta())")
        with s.frag("loop", "[(m, e) : elementos]"):
            s.m(barra, elemento, "setActivo", "m == activo")
        s.m(nav, superior, "migas.setText", "…")


def cargar(s, L, formulario, W, c, sesion):
    """FormularioPerfil.cargar(Sesion.persona()) con la persona de la sesión (un Cliente de la GUI)."""
    direccion = s.nueva("dir", "gui:Direccion", "p.getDireccion(): Direccion de la GUI.")
    tarjeta = s.nueva("t", "gui:TarjetaCredito", "c.getTarjetaPredeterminada(): tarjeta de la GUI.")
    s.m(formulario, formulario, "limpiar")
    dibujar_limpiar(s, formulario, W, habilitar=W)
    for metodo, campo, tipo in (("getTipoIdentificacion", "tipoId", "TipoIdentificacion"),
                                ("getIdentificacion", "identificacion", "String"),
                                ("getNombreCompleto", "nombre", "String"), ("getCorreo", "correo", "String"),
                                ("getTelefono", "telefono", "String"), ("getNombreUsuario", "usuario", "String")):
        s.m(formulario, c, metodo, "", tipo)
        s.r(c, formulario, tipo)
        s.m(formulario, W[campo], "setSelectedItem" if campo == "tipoId" else "setText", f"p.{metodo}()")
    s.m(formulario, c, "getDireccion", "", "Direccion")
    s.r(c, formulario, "dir: Direccion")
    for metodo, campo in (("getLinea", "direccion"), ("getCiudad", "ciudad"), ("getDepartamento", "departamento"),
                          ("getPais", "pais"), ("getCodigoPostal", "codigoPostal")):
        s.m(formulario, direccion, metodo, "", "String")
        s.r(direccion, formulario, "String")
        s.m(formulario, W[campo], "setText", f"dir.{metodo}()")
    s.nota("cargar(p): los if (p instanceof Empleado e) y (p instanceof Distribuidor d) no se cumplen con la persona de "
           "la sesión de CLI-002 (un Cliente): solo se dibuja la rama del Cliente.")
    with s.frag("opt", "[p instanceof Cliente c]"):
        s.m(formulario, c, "getPlan", "", "PlanHosting")
        s.r(c, formulario, "PlanHosting")
        s.m(formulario, W["plan"], "setSelectedItem", "c.getPlan()")
        s.m(formulario, c, "getPeriodoPago", "", "PeriodoPago")
        s.r(c, formulario, "PeriodoPago")
        s.m(formulario, W["periodo"], "setSelectedItem", "c.getPeriodoPago()")
        s.m(formulario, c, "getTarjetaPredeterminada", "", "TarjetaCredito")
        s.r(c, formulario, "t: TarjetaCredito")
        with s.frag("opt", "[t != null]"):
            s.m(formulario, tarjeta, "getFranquicia", "", "FranquiciaTarjeta")
            s.m(formulario, W["franquicia"], "setSelectedItem", "t.getFranquicia()")
            s.m(formulario, tarjeta, "getNumeroEnmascarado", "", "String")
            s.m(formulario, W["numeroTarjeta"], "setGuia", '"Actual: " + t.getNumeroEnmascarado()')
            s.m(formulario, tarjeta, "getNombreTitular", "", "String")
            s.m(formulario, W["titular"], "setText", "t.getNombreTitular()")
            s.m(formulario, tarjeta, "getMesVencimiento", "", "int")
            s.m(formulario, W["mes"], "setSelectedItem", "t.getMesVencimiento()")
            s.m(formulario, tarjeta, "getAnioVencimiento", "", "int")
            s.m(formulario, W["anio"], "setSelectedItem", "t.getAnioVencimiento()")
        s.m(formulario, formulario, "actualizarCosto")
        s.m(formulario, W["plan"], "getSelectedItem", "", "Object")
        s.m(formulario, W["periodo"], "getSelectedItem", "", "Object")


def diagrama_principal(s, L, acc_005):
    usuario = s.existente(L["actor"])
    tile = s.existente(L["tile_modificar"])
    nav = s.existente(L["nav"])
    panel = s.existente(L["modificar_panel"])
    formulario = s.existente(L["modificar_formulario"])
    W = {k: s.existente(L[f"modificar_{k}"]) for k in (
        "tipoId", "identificacion", "nombre", "correo", "telefono", "direccion", "ciudad", "departamento", "pais",
        "codigoPostal", "usuario", "clave", "confirmacion", "codigoEmpleado", "area", "nivel", "codigoDistribuidor",
        "plan", "periodo", "actualizarTarjeta", "franquicia", "numeroTarjeta", "titular", "mes", "anio", "cvv")}
    sesion = s.existente(L["sesion"])
    c = s.nueva("c", "gui:Cliente", "Sesion.persona(): el Cliente de la GUI de la sesión (p en cargar, cliente en "
                                    "guardar).")
    b_guardar = s.existente(L["modificar_guardar"])
    ctrl = s.existente(L["modificar_servicio"])
    vdc = s.existente(L["validarDatosControlador"])
    mapper = s.nueva("", "ValidacionMapper", "Clase con métodos estáticos (controlador.mappers).")
    validar_gui = s.existente(L["validarEnLaGui"])
    r_gui = s.nueva("resultado", "ResultadoValidacion", "Record de la Capa de Servicios que devuelve "
                                                        "validarEnLaGui.ejecutar (DS-ACC-005).")
    rv = s.nueva("r", "gui:ResultadoValidacion", "ResultadoValidacion de la GUI que arma ValidacionMapper.aPantalla; "
                                                 "cada «create» está en una rama excluyente.")
    mensajes = s.existente(L["mensajes"])
    modificar = s.existente(L["modificarPerfil"])
    usuarios = s.existente(L["usuariosJpa"])
    personas = s.existente(L["personasJpa"])
    cliente = s.nueva("cliente", "dominio:Cliente", NOTA_REPOSITORIO.format(
        repo="personas.buscarPorCuenta(cuenta) (Optional<Persona> filtrado a Cliente; cliente = encontrado.get())"))
    cuenta = s.nueva("cuenta", "dominio:Usuario", NOTA_REPOSITORIO.format(
        repo="usuarios.buscarPorNombreUsuario(nombreUsuario); es también cliente.cuenta()"))
    solicitud = s.nueva("solicitud", "SolicitudValidacion", "SolicitudValidacion.alModificar(TipoPerfil.CLIENTE, datos, "
                                                            "cliente.id().orElse(null)).")
    validar = s.existente(L["validarRegistro"])
    validacion = s.nueva("validacion", "ResultadoValidacion", "Record que devuelve validarDatos.ejecutar (DS-ACC-005).")
    aplicador = s.nueva("", "AplicadorDatosPerfil", "Clase con métodos estáticos (paquete de los casos de uso).")
    catalogos = s.existente(L["catalogos"])
    repo_tipos = s.existente(L["repo_tiposIdentificacion"])
    e = s.nueva("e", "CatalogoIncompleto", "Se lanza en una sola de sus ramas (cada «create» está en una rama "
                                           "excluyente); ModificarPerfilCliente.ejecutar la atrapa como e.")
    direccion = s.nueva("", "dominio:Direccion", "new Direccion(d.direccionLinea, …) de AplicadorDatosPerfil.")
    generador_sal = s.existente(L["generadorSalModificar"])
    repo_planes = s.existente(L["repo_planes"])
    repo_periodos = s.existente(L["repo_periodos"])
    sitio = s.nueva("s", "dominio:SitioWeb", "Sitio del cliente (cliente.sitiosWeb()); lo ejemplifica el Repository.")
    repo_franquicias = s.existente(L["repo_franquicias"])
    tarjeta = s.nueva("", "dominio:TarjetaCredito", "new TarjetaCredito(null, d.numeroTarjeta, …) de "
                                                    "aplicarModoDePago.")
    t_existente = s.nueva("t", "dominio:TarjetaCredito", "Tarjeta ya registrada del cliente (Pagador.tarjetas); la "
                                                         "ejemplifica el Repository.")
    r = s.nueva("r", "ResultadoModificacionPerfil", "Record que devuelve ModificarPerfilCliente.ejecutar(); cada "
                                                    "«create» está en una rama excluyente.")
    espejo = s.existente(L["espejoGui"])
    ex_bd = s.nueva("ex", "ExcepcionBaseDatos", "La lanza ModificarPerfilClienteControlador; guardar() la atrapa como ex.")
    ex_neg = s.nueva("ex", "ExcepcionNegocio", "La lanza ModificarPerfilClienteControlador; guardar() la atrapa como ex.")
    gestion = s.existente(L["gestionCliente"])

    s.nota("CLI-002 extiende CLI-001: el actor (Cliente con sesión, DS-ACC-002) está en «Gestión del Cliente» "
           "(GestionClientePanel). Clic en la tarjeta: el MouseAdapter de Tile ejecuta accion.run(), la lambda "
           "() -> nav.ir(Rutas.CLI_MODIFICAR) de GestionClientePanel. Se omite "
           "desplazamiento.getVerticalScrollBar().setValue(0) (cosmético).")
    # ---------------------------------------------------------------- 2-3 Seleccionar «Modificar Perfil» / formulario
    s.m(usuario, tile, "clic en «Modificar Perfil»")
    s.m(tile, nav, "ir", "Rutas.CLI_MODIFICAR")

    def al_mostrar():
        s.m(panel, sesion, "persona", "", "Persona")
        s.r(sesion, panel, "p: Persona")
        s.m(panel, formulario, "cargar", "Sesion.persona()")
        cargar(s, L, formulario, W, c, sesion)

    ir(s, L, nav, panel, al_mostrar)

    # ---------------------------------------------------------------- 5-7 Editar, «Guardar», capturar datos
    s.m(usuario, formulario, "edita datos personales y modo de pago")
    s.m(usuario, b_guardar, "clic en «Guardar»")
    s.m(b_guardar, panel, "guardar")
    s.m(panel, sesion, "persona", "", "Persona")
    s.r(sesion, panel, "cliente: Cliente")
    s.m(panel, formulario, "obtenerDatos", "", "DatosPerfil")
    diagrama_obtener_datos(s, L, prefijo="modificar", edicion=True)
    s.r(formulario, panel, "datos: DatosPerfil")
    # ---------------------------------------------------------------- 8 ACC-005 sobre la copia de la GUI (pantalla)
    s.m(panel, ctrl, "validar", "datos, Rol.CLIENTE, cliente", "ResultadoValidacion")
    s.m(ctrl, vdc, "validar", "datos, rol, excluir", "ResultadoValidacion")
    s.m(vdc, mapper, "aSolicitud", "datos, rol, excluir", "SolicitudValidacion")
    diagrama_mapper(s, L, "En CLI-002 existente = el cliente de la sesión: rama alModificar.")
    s.r(mapper, vdc, "solicitud: SolicitudValidacion")
    s.ref(acc_005, [validar_gui, r_gui], vdc, "ejecutar", "ValidacionMapper.aSolicitud(datos, rol, excluir)",
          "ResultadoValidacion", "resultado: ResultadoValidacion",
          "«include» ACC-005 Validar Datos sobre la copia de la GUI: validarEnLaGui.ejecutar(solicitud).")
    s.m(vdc, mapper, "aPantalla", "resultado", "ResultadoValidacion")
    s.m(mapper, r_gui, "valido", "", "boolean")
    with s.frag("alt", "[r.valido()]"):
        s.c(mapper, rv, "ResultadoValidacion.valido")
        s.operando("[else]")
        s.m(mapper, r_gui, "codigo", "", "CodigoResultadoValidacion")
        s.m(mapper, r_gui, "mensaje", "", "String")
        s.c(mapper, rv, "ResultadoValidacion", "CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje()",
            otra_rama=True)
    s.r(mapper, vdc, "ResultadoValidacion")
    s.r(vdc, ctrl, "ResultadoValidacion")
    s.r(ctrl, panel, "r: ResultadoValidacion")
    s.m(panel, rv, "getCodigo", "", "CodigoResultadoValidacion")
    with s.frag("break", "[r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD]  FE-2"):
        s.m(panel, rv, "getMensaje", "", "String")
        s.m(panel, mensajes, "errorBaseDatos", "this, r.getMensaje()")
    s.m(panel, rv, "isValido", "", "boolean")
    with s.frag("break", "[!r.isValido()]  FE-1", "DA-CLI-002: ¿Datos Válidos? = No → mensaje de error en los datos."):
        s.m(panel, rv, "getCodigo", "", "CodigoResultadoValidacion")
        s.m(panel, rv, "getMensaje", "", "String")
        s.m(panel, mensajes, "error", 'this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje()')

    # ---------------------------------------------------------------- 9 Guardar datos del cliente
    with s.frag("try", "[try]", "ModificarPerfilClientePanel.guardar(): try { servicio.actualizarCliente(cliente, datos); "
                                "Mensajes.exito(…); volver(); } catch (ExcepcionBaseDatos ex) { … } catch "
                                "(ExcepcionNegocio ex) { … }"):
        s.m(panel, ctrl, "actualizarCliente", "cliente, datos")
        s.m(ctrl, c, "getNombreUsuario", "", "String")
        s.r(c, ctrl, "String")
        mapear_a_datos(s, L, mapper, ctrl)
        s.m(ctrl, modificar, "ejecutar", "c.getNombreUsuario(), ValidacionMapper.aDatos(d)", "ResultadoModificacionPerfil")
        with s.frag("try", "[try]", "ModificarPerfilCliente.ejecutar(): try { return modificar(…); } catch "
                                    "(ErrorAccesoDatos | CatalogoIncompleto e) { … }. ErrorAccesoDatos la puede lanzar "
                                    "cualquier Repository cuando falla la base de datos."):
            s.m(modificar, modificar, "modificar", 'Objects.requireNonNullElse(nombreUsuario, ""), '
                                                   'Objects.requireNonNull(datos, "datos")', "ResultadoModificacionPerfil")
            s.m(modificar, usuarios, "buscarPorNombreUsuario", "nombreUsuario", "Optional<Usuario>")
            s.r(usuarios, modificar, "Optional<Usuario>")
            with s.frag("opt", "[cuenta presente]", ".flatMap(personas::buscarPorCuenta).filter(Cliente.class::isInstance)"):
                s.m(modificar, personas, "buscarPorCuenta", "cuenta", "Optional<Persona>")
                s.r(personas, modificar, "encontrado: Optional<Cliente>")
            with s.frag("break", "[encontrado.isEmpty()]  FE-3", "La sesión no es de un cliente."):
                s.c(modificar, r, "ResultadoModificacionPerfil", "Codigo.PERFIL_NO_ENCONTRADO, MENSAJE_SIN_CLIENTE")
            # 8 ACC-005 sobre PostgreSQL (Capa de Servicios)
            s.m(modificar, cliente, "id", "", "Optional<Long>")
            s.r(cliente, modificar, "Optional<Long>")
            s.c(modificar, solicitud, "SolicitudValidacion.alModificar", "TipoPerfil.CLIENTE, datos, "
                                                                         "cliente.id().orElse(null)")
            s.ref(acc_005, [validar, validacion], modificar, "ejecutar", "SolicitudValidacion.alModificar(…)",
                  "ResultadoValidacion", "validacion: ResultadoValidacion",
                  "«include» ACC-005 Validar Datos sobre PostgreSQL: validarDatos.ejecutar(solicitud).")
            s.m(modificar, validacion, "codigo", "", "CodigoResultadoValidacion")
            with s.frag("break", "[validacion.codigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD]  FE-2"):
                s.m(modificar, validacion, "mensaje", "", "String")
                s.c(modificar, r, "ResultadoModificacionPerfil", "Codigo.ERROR_CONEXION_BD, validacion.mensaje()",
                    otra_rama=True)
            s.m(modificar, validacion, "valido", "", "boolean")
            with s.frag("break", "[!validacion.valido()]  FE-1", "DA-CLI-002: ¿Datos Válidos? = No."):
                s.m(modificar, validacion, "mensaje", "", "String")
                s.c(modificar, r, "ResultadoModificacionPerfil", "Codigo.DATOS_NO_VALIDOS, validacion.mensaje()",
                    otra_rama=True)
            # datos personales
            s.m(modificar, aplicador, "aplicarDatosPersonales", "cliente, datos, catalogos")
            s.m(aplicador, catalogos, "tiposIdentificacion", "", "IRepositorioTiposIdentificacion")
            s.r(catalogos, aplicador, "IRepositorioTiposIdentificacion")
            s.m(aplicador, repo_tipos, "buscarPorCodigo", "d.codigoTipoIdentificacion", "Optional<TipoIdentificacion>")
            s.r(repo_tipos, aplicador, "Optional<TipoIdentificacion>")
            with s.frag("break", "[Optional vacío: orElseThrow]"):
                s.c(aplicador, e, "CatalogoIncompleto", '"Falta el tipo de identificación " + '
                                                        'd.codigoTipoIdentificacion + "."')
                s.throw(aplicador, modificar, "CatalogoIncompleto")
            s.c(aplicador, direccion, "Direccion", "d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, "
                                                   "d.direccionPais, d.direccionCodigoPostal")
            s.m(aplicador, cliente, "actualizarDatosPersonales", "tipo, d.identificacion, d.nombreCompleto, d.correo, "
                                                                 "d.telefono, new Direccion(…)")
            # FA-1 cuenta
            s.m(modificar, cliente, "cuenta", "", "Usuario")
            s.r(cliente, modificar, "cuenta: Usuario")
            s.m(modificar, aplicador, "aplicarCuenta", "cliente.cuenta(), datos, generadorSal", "boolean")
            s.m(aplicador, cuenta, "nombreUsuario", "", "String")
            s.r(cuenta, aplicador, "String")
            with s.frag("opt", "[d.nombreUsuario no vacío && distinto de cuenta.nombreUsuario()]  FA-1"):
                s.m(aplicador, cuenta, "cambiarNombreUsuario", "d.nombreUsuario")
            with s.frag("alt", "[d.incluyeCredencial && credencial no vacía]  FA-1",
                        "Contraseña nueva con sal nueva (RNF-07)."):
                s.m(aplicador, generador_sal, "generar", "", "String")
                s.r(generador_sal, aplicador, "sal: String")
                s.m(aplicador, cuenta, "cambiarCredencial", "d.credencial, generadorSal.generar()")
                s.r(aplicador, modificar, "true")
                s.operando("[else]")
                s.r(aplicador, modificar, "false")
            # modo de pago
            s.m(modificar, modificar, "aplicarModoDePago", "cliente, datos")
            for codigo, metodo, repo, tipo in (("d.codigoPlan", "planes", repo_planes, "PlanHosting"),
                                               ("d.codigoPeriodoPago", "periodos", repo_periodos, "PeriodoPago")):
                s.m(modificar, catalogos, metodo, "", f"IRepositorio{'PlanesHosting' if metodo == 'planes' else 'PeriodosPago'}")
                s.m(modificar, modificar, "buscar", f"{codigo}, catalogos.{metodo}()::buscarPorCodigo", f"Optional<{tipo}>")
                with s.frag("opt", "[codigo != null && !codigo.isBlank()]"):
                    s.m(modificar, repo, "buscarPorCodigo", "codigo", f"Optional<{tipo}>")
                    s.r(repo, modificar, f"Optional<{tipo}>")
            with s.frag("opt", "[plan.isPresent() && periodo.isPresent()]"):
                s.m(modificar, cliente, "sitiosWeb", "", "List<SitioWeb>")
                s.r(cliente, modificar, "List<SitioWeb>")
                with s.frag("loop", "[s : cliente.sitiosWeb()]"):
                    s.m(modificar, sitio, "cambiarPlan", "plan.get(), periodo.get()")
            with s.frag("opt", "[d.incluyeTarjeta]  FA-2", "Tarjeta nueva, ya verificada por ACC-005."):
                s.m(modificar, catalogos, "franquicias", "", "IRepositorioFranquicias")
                s.m(modificar, modificar, "buscar", "d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo",
                    "Optional<FranquiciaTarjeta>")
                with s.frag("opt", "[codigo != null && !codigo.isBlank()]"):
                    s.m(modificar, repo_franquicias, "buscarPorCodigo", "codigo", "Optional<FranquiciaTarjeta>")
                    s.r(repo_franquicias, modificar, "Optional<FranquiciaTarjeta>")
                with s.frag("break", "[Optional vacío: orElseThrow]"):
                    s.c(modificar, e, "CatalogoIncompleto", '"Falta la franquicia " + d.codigoFranquicia + "."',
                        otra_rama=True)
                    s.throw(modificar, modificar, "CatalogoIncompleto")
                s.c(modificar, tarjeta, "TarjetaCredito", "null, d.numeroTarjeta, d.nombreTitular, d.mesVencimiento, "
                                                          "d.anioVencimiento, franquicia")
                s.m(modificar, cliente, "establecerTarjetaPredeterminada", "new TarjetaCredito(…)")
                with s.frag("loop", "[t : tarjetas]", "tarjetas.removeIf(t -> t.tieneMismoNumeroQue(nueva)) y "
                                                       "tarjetas.forEach(TarjetaCredito::desmarcarPredeterminada)."):
                    s.m(cliente, t_existente, "tieneMismoNumeroQue", "nueva", "boolean")
                    s.m(cliente, t_existente, "desmarcarPredeterminada")
                s.m(cliente, tarjeta, "marcarPredeterminada")
            s.m(modificar, personas, "guardar", "cliente")
            s.c(modificar, r, "ResultadoModificacionPerfil", 'Codigo.CAMBIOS_GUARDADOS, ""', otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-2")
            s.c(modificar, r, "ResultadoModificacionPerfil", "Codigo.ERROR_CONEXION_BD, e.getMessage()", otra_rama=True)
        s.r(modificar, ctrl, "r: ResultadoModificacionPerfil")
        s.m(ctrl, r, "codigo", "", "Codigo")
        s.r(r, ctrl, "Codigo")
        with s.frag("alt", "[r.codigo() == CAMBIOS_GUARDADOS]", "switch (r.codigo())."):
            s.m(ctrl, ctrl, "reflejarEnLaGui", "c, d")
            with s.frag("try", "[try]", "reflejarEnLaGui: try { … espejoGui.actualizarCliente(c, d); } catch "
                                        "(ExcepcionBaseDatos | RuntimeException e) { LOG.warning(…); } finally { "
                                        "d.incluyeCredencial = incluyeCredencial; }. Ya guardado en PostgreSQL: un "
                                        "fallo aquí no se informa como «no se guardó»."):
                with s.frag("opt", "[d.incluyeTarjeta]"):
                    s.m(ctrl, c, "getTarjetas", "", "List<TarjetaCredito>")
                    s.r(c, ctrl, "List<TarjetaCredito>")
                s.m(ctrl, espejo, "actualizarCliente", "c, d")
                s.operando("[catch (ExcepcionBaseDatos | RuntimeException e)]")
                s.m(ctrl, ctrl, "LOG.warning", '"CLI-002 guardó en PostgreSQL pero no se pudo reflejar en la GUI: " + '
                                               "e.getMessage()")
            s.r(ctrl, panel, "void")
            s.operando("[r.codigo() == ERROR_CONEXION_BD]  FE-2")
            s.m(ctrl, r, "mensaje", "", "String")
            s.c(ctrl, ex_bd, "ExcepcionBaseDatos", "r.mensaje()")
            s.throw(ctrl, panel, "ExcepcionBaseDatos")
            s.operando("[else]  FE-1 / FE-3")
            s.m(ctrl, r, "mensaje", "", "String")
            s.c(ctrl, ex_neg, "ExcepcionNegocio", "r.mensaje()")
            s.throw(ctrl, panel, "ExcepcionNegocio")
        # 11 Mensaje de cambios guardados y 15 menú de gestión del cliente
        s.m(panel, mensajes, "exito", 'this, "Cambios guardados", "Los datos de su perfil fueron actualizados '
                                      'correctamente."')
        s.m(panel, panel, "volver")
        with s.frag("opt", "[rutaPadre != null]"):
            s.m(panel, nav, "ir", "rutaPadre")

            def al_mostrar_gestion():
                s.m(gestion, sesion, "persona", "", "Persona")
                s.r(sesion, gestion, "Persona")
                s.nota("GestionClientePanel.alMostrar(): con Sesion.persona() instanceof Cliente llena resumen "
                       "(PanelDetalle con JLabel e Insignia); no se dibuja (como la decisión D6).")

            ir(s, L, nav, gestion, al_mostrar_gestion)
        s.operando("[catch (ExcepcionBaseDatos ex)]  FE-2")
        s.m(panel, ex_bd, "getMessage", "", "String")
        s.m(panel, mensajes, "errorBaseDatos", "this, ex.getMessage()")
        s.operando("[catch (ExcepcionNegocio ex)]  FE-1 / FE-3")
        s.m(panel, ex_neg, "getMessage", "", "String")
        s.m(panel, mensajes, "error", 'this, "Error en los datos", ex.getMessage()')
