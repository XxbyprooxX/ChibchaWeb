"""DS-ACC-004 Crear Perfil, DS-ACC-005 Validar Datos y DS-ACC-006 Realizar Autenticacion en Dos Pasos, tomados
literalmente del código.

Fuentes: CrearPerfilPanel (alMostrar, confirmar), FormularioPerfil (limpiar, obtenerDatos), CrearPerfilControlador,
ValidacionMapper, ValidarRegistroCliente, RegistroEnCurso, ValidarDatos, EnsambladorPersona, Persona/Cliente
(verificarEstructura, método plantilla), VerificarTarjeta, CrearPerfilCliente, VerificacionCorreoDialog,
VerificacionCorreoControlador, VerificacionEnCurso, EnviarCodigoVerificacion, VerificarCodigo, Usuario,
TokenSeguridad y BandejaCorreoSimulada.

Mismas reglas que DS-ACC-001 y DS-ACC-002. Los objetos de App.componerServicios y los widgets de CrearPerfilPanel
vienen de DS-ACC-001. ACC-005 y ACC-006 son CU incluidos: DS-ACC-004 los llama con ``ref`` y gates.
"""
from __future__ import annotations

from ds_acc_002 import leer_entero

NOTA_REPOSITORIO = ("Lo devuelve {repo}; no tiene «create» en este diagrama porque lo ejemplifica el Repository.")
CAMPOS_TEXTO = ("identificacion", "nombre", "telefono", "correo", "direccion", "ciudad", "departamento",
                "codigoPostal", "usuario", "codigoEmpleado", "codigoDistribuidor", "numeroTarjeta", "titular")


def construir(gen, paquetes, Secuencia) -> dict:
    """Un diagrama por CU (UML 2.x): el detalle de cada método se dibuja en el mismo diagrama, en el punto del código
    en que ocurre. DS-ACC-004 llama a DS-ACC-005 y DS-ACC-006 con ref y gates."""
    L = dict(gen.lifelines_acc_002)
    acc_005 = Secuencia(gen, paquetes["ACC-005 Validar Datos"], "ACC-005 Validar Datos",
                        "DS-ACC-005: ValidarDatos.ejecutar(solicitud). Lo incluyen ACC-004 (ValidarRegistroCliente y "
                        "CrearPerfilCliente) y los CU de empleados y distribuidores. Fuente: ValidarDatos.java, "
                        "EnsambladorPersona.java, VerificarTarjeta.java.")
    acc_006 = Secuencia(gen, paquetes["ACC-006 Realizar Autenticacion en Dos Pasos"],
                        "ACC-006 Realizar Autenticacion en Dos Pasos",
                        "DS-ACC-006: VerificacionCorreoDialog.verificar(…), incluido por ACC-004. Fuente: "
                        "VerificacionCorreoDialog.java, VerificacionCorreoControlador.java, EnviarCodigoVerificacion.java, "
                        "VerificarCodigo.java.")
    acc_004 = Secuencia(gen, paquetes["ACC-004 Crear Perfil"], "ACC-004 Crear Perfil",
                        "DS-ACC-004: del clic en «Crear perfil de cliente» hasta el perfil guardado. Fuente: "
                        "CrearPerfilPanel.java, FormularioPerfil.java, CrearPerfilControlador.java, ValidacionMapper.java, "
                        "CrearPerfilCliente.java.")
    diagrama_acc_005(acc_005, L)
    diagrama_acc_006(acc_006, L)
    diagrama_acc_004(acc_004, L, acc_005, acc_006)
    return {s.nombre: s for s in (acc_004, acc_005, acc_006)}


# ================================================================================================ ACC-005
def diagrama_ensamblar(s, L, ensamblador, solicitud, datos):
    """EnsambladorPersona.ensamblar(solicitud), dibujado donde lo llama ValidarDatos o CrearPerfilCliente."""
    personas = s.existente(L["personas"])
    catalogos = s.existente(L["catalogos"])
    repo_tipos = s.existente(L["repo_tiposIdentificacion"])
    cuenta = s.nueva("cuenta", "dominio:Usuario", "Cuenta candidata: new Usuario(null, nombreUsuario).")
    direccion = s.nueva("direccion", "dominio:Direccion", "Value Object Direccion de la persona candidata.")
    cliente = s.nueva("cliente", "dominio:Cliente", "Persona candidata (rama CLIENTE).")
    repo_planes = s.existente(L["repo_planes"])
    repo_periodos = s.existente(L["repo_periodos"])
    sitio = s.nueva("", "dominio:SitioWeb", "new SitioWeb(null, \"\", plan.get(), periodo.get(), true).")
    repo_franquicias = s.existente(L["repo_franquicias"])
    tarjeta = s.nueva("nueva", "dominio:TarjetaCredito", "Tarjeta nueva (tarjetaNueva(d)).")
    candidata = s.nueva("candidata", "Candidata", "Record EnsambladorPersona.Candidata; cada «create» está en una rama "
                                                  "excluyente.")
    L.update(ens_solicitud=solicitud, ens_datos=datos, ens_cuenta=cuenta, ens_direccion=direccion, ens_cliente=cliente,
             ens_tarjeta=tarjeta, ens_candidata=candidata)
    s.nota("Los objetos TipoIdentificacion, PlanHosting, PeriodoPago y FranquiciaTarjeta los devuelven los Repository de "
           "catálogos (lambdas de RepositoriosCatalogoJpa) dentro de Optional; pasan como argumentos y no reciben "
           "mensajes aquí. buscar(codigo, repositorio) es un método estático privado: si el código está vacío "
           "devuelve Optional.empty() sin consultar.")
    s.m(ensamblador, solicitud, "datos", "", "DatosPerfil")
    s.r(solicitud, ensamblador, "d: DatosPerfil")
    s.m(ensamblador, solicitud, "idExistente", "", "Optional<Long>")
    with s.frag("opt", "[solicitud.idExistente() presente]", "Solo al modificar un perfil (no en ACC-004)."):
        s.m(ensamblador, personas, "buscarPorId", "id", "Optional<Persona>")
        s.r(personas, ensamblador, "existente: Persona")
    s.m(ensamblador, ensamblador, "buscar", "d.codigoTipoIdentificacion, catalogos.tiposIdentificacion()::buscarPorCodigo",
        "Optional<TipoIdentificacion>")
    s.m(ensamblador, catalogos, "tiposIdentificacion", "", "IRepositorioTiposIdentificacion")
    with s.frag("opt", "[codigo != null && !codigo.isBlank()]"):
        s.m(ensamblador, repo_tipos, "buscarPorCodigo", "codigo", "Optional<TipoIdentificacion>")
        s.r(repo_tipos, ensamblador, "tipo: Optional<TipoIdentificacion>")
    s.c(ensamblador, cuenta, "Usuario", 'null, Objects.requireNonNullElse(d.nombreUsuario, "")')
    s.c(ensamblador, direccion, "Direccion", "d.direccionLinea, d.direccionCiudad, d.direccionDepartamento, "
                                             "d.direccionPais, d.direccionCodigoPostal")
    s.m(ensamblador, solicitud, "tipo", "", "TipoPerfil")
    with s.frag("alt", "[solicitud.tipo() == CLIENTE]"):
        s.m(ensamblador, ensamblador, "cliente", "d, id, tipo, direccion, cuenta, existente, errores", "Candidata")
        with s.frag("alt", "[!errores.isEmpty()]", "Sin tipo de identificación: errores = [MENSAJE_TIPO_IDENTIFICACION]."):
            s.c(ensamblador, candidata, "Candidata", "null, existente, null, errores")
            s.operando("[else]")
            s.c(ensamblador, cliente, "Cliente", "id, tipo.get(), d.identificacion, d.nombreCompleto, d.correo, "
                                                 "d.telefono, direccion, cuenta")
            s.m(ensamblador, ensamblador, "buscar", "d.codigoPlan, catalogos.planes()::buscarPorCodigo",
                "Optional<PlanHosting>")
            s.m(ensamblador, catalogos, "planes", "", "IRepositorioPlanesHosting")
            with s.frag("opt", "[codigo != null && !codigo.isBlank()]"):
                s.m(ensamblador, repo_planes, "buscarPorCodigo", "codigo", "Optional<PlanHosting>")
                s.r(repo_planes, ensamblador, "plan: Optional<PlanHosting>")
            s.m(ensamblador, ensamblador, "buscar", "d.codigoPeriodoPago, catalogos.periodos()::buscarPorCodigo",
                "Optional<PeriodoPago>")
            s.m(ensamblador, catalogos, "periodos", "", "IRepositorioPeriodosPago")
            with s.frag("opt", "[codigo != null && !codigo.isBlank()]"):
                s.m(ensamblador, repo_periodos, "buscarPorCodigo", "codigo", "Optional<PeriodoPago>")
                s.r(repo_periodos, ensamblador, "periodo: Optional<PeriodoPago>")
            with s.frag("opt", "[plan.isPresent() && periodo.isPresent()]"):
                s.c(ensamblador, sitio, "SitioWeb", 'null, "", plan.get(), periodo.get(), true')
                s.m(ensamblador, cliente, "agregarSitio", "new SitioWeb(…)")
            s.m(ensamblador, ensamblador, "tarjetaNueva", "d", "Optional<TarjetaCredito>")
            with s.frag("opt", "[d.incluyeTarjeta]"):
                s.m(ensamblador, ensamblador, "buscar", "d.codigoFranquicia, catalogos.franquicias()::buscarPorCodigo",
                    "Optional<FranquiciaTarjeta>")
                s.m(ensamblador, catalogos, "franquicias", "", "IRepositorioFranquicias")
                with s.frag("opt", "[codigo != null && !codigo.isBlank()]"):
                    s.m(ensamblador, repo_franquicias, "buscarPorCodigo", "codigo", "Optional<FranquiciaTarjeta>")
                    s.r(repo_franquicias, ensamblador, "franquicia: Optional<FranquiciaTarjeta>")
                with s.frag("opt", "[franquicia presente]"):
                    s.c(ensamblador, tarjeta, "TarjetaCredito", "null, d.numeroTarjeta, d.nombreTitular, "
                                                                "d.mesVencimiento, d.anioVencimiento, f")
            s.m(ensamblador, ensamblador, "conservarTarjetas", "existente, cliente, nueva")
            with s.frag("opt", "[nueva != null]"):
                s.m(ensamblador, cliente, "agregarTarjeta", "nueva")
            s.c(ensamblador, candidata, "Candidata", "cliente, existente, nueva, errores", otra_rama=True)
        s.operando("[solicitud.tipo() == EMPLEADO]")
        s.m(ensamblador, ensamblador, "empleado", "d, id, tipo, direccion, cuenta, existente, errores", "Candidata")
        s.operando("[solicitud.tipo() == DISTRIBUIDOR]")
        s.m(ensamblador, ensamblador, "distribuidor", "d, id, tipo, direccion, cuenta, existente, errores", "Candidata")
    s.nota("Las ramas EMPLEADO y DISTRIBUIDOR (empleado(...) y distribuidor(...)) no se detallan: las usan EMP-002, "
           "EMP-003, DIST-002 y DIST-003, que no tienen DS.")


def diagrama_verificar_tarjeta(s, L):
    verificar = s.existente(L["verificarTarjeta"])
    tarjeta = s.existente(L["ens_tarjeta"])
    franquicia = s.nueva("", "dominio:FranquiciaTarjeta", NOTA_REPOSITORIO.format(
        repo="el Repository de franquicias (tarjeta.franquicia())"))
    reloj = s.existente(L["reloj"])
    pasarela = s.existente(L["franquicia"])
    r = s.existente(L["tarjeta_r"])
    s.m(verificar, tarjeta, "franquicia", "", "FranquiciaTarjeta")
    s.m(verificar, franquicia, "nombre", "", "String")
    checks = [("numeroSoloDigitos", "", '"El número de tarjeta solo debe contener dígitos."'),
              ("verificarNumeroDigitos", "", '"La longitud del número no corresponde a " + nombre + "."'),
              ("verificarFranquicia", "", '"El número no corresponde a una tarjeta " + nombre + "."'),
              ("verificarDigitoControl", "", '"El número de tarjeta no supera la verificación de dígito de control."'),
              ("tieneTitular", "", '"Ingrese el nombre del titular de la tarjeta."'),
              ("tieneMesVencimientoValido", "", '"Mes de vencimiento inválido."')]
    for metodo, args, mensaje in checks:
        s.m(verificar, tarjeta, metodo, args, "boolean")
        with s.frag("break", f"[!tarjeta.{metodo}()]  FE-3"):
            s.m(verificar, verificar, "rechazo", mensaje, "ResultadoValidacion")
            s.c(verificar, r, "ResultadoValidacion", "CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje",
                otra_rama=True)
    s.m(verificar, reloj, "hoy", "", "LocalDate")
    s.m(verificar, tarjeta, "verificarVigencia", "reloj.hoy()", "boolean")
    with s.frag("break", "[!tarjeta.verificarVigencia(reloj.hoy())]  FE-3"):
        s.m(verificar, verificar, "rechazo", '"La tarjeta está vencida."', "ResultadoValidacion")
        s.c(verificar, r, "ResultadoValidacion", "CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje", otra_rama=True)
    with s.frag("opt", "[codigoSeguridad != null]"):
        s.m(verificar, tarjeta, "verificarCodigoSeguridad", "codigoSeguridad", "boolean")
        with s.frag("break", "[!tarjeta.verificarCodigoSeguridad(codigoSeguridad)]  FE-3"):
            s.m(verificar, franquicia, "longitudCodigoSeguridad", "", "int")
            s.m(verificar, verificar, "rechazo", '"El código de seguridad debe tener " + … + " dígitos."',
                "ResultadoValidacion")
            s.c(verificar, r, "ResultadoValidacion", "CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje",
                otra_rama=True)
    s.m(verificar, pasarela, "validarTarjeta", "tarjeta", "boolean")
    s.r(pasarela, verificar, "boolean")
    with s.frag("break", "[!pasarela.validarTarjeta(tarjeta)]  FE-3", "La pasarela es la franquicia simulada (Adapter)."):
        s.m(verificar, verificar, "rechazo", "MENSAJE_RECHAZO", "ResultadoValidacion")
        s.c(verificar, r, "ResultadoValidacion", "CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje", otra_rama=True)
    s.c(verificar, r, "ResultadoValidacion.datosValidos", otra_rama=True)


def diagrama_acc_005(s, L):
    # Lo llaman DS-ACC-004 (dos veces) y DS-CLI-002 (dos veces) con un ref: la llamada entra por el Gate «ejecutar»
    # del borde del diagrama y el resultado sale por el Gate «r: ResultadoValidacion».
    s.nombres_frontera = ("ejecutar", "r: ResultadoValidacion")
    entrada = s.frontera("ejecutar")
    validar = s.existente(L["validarRegistro"])
    ensamblador = s.existente(L["ensamblador"])
    solicitud = s.nueva("solicitud", "SolicitudValidacion", "Parámetro de ejecutar(solicitud): record que arma "
                                                            "ValidacionMapper.aSolicitud en DS-ACC-004.")
    datos = s.nueva("d", "DatosPerfil", "DatosPerfil de la Capa de Servicios (solicitud.datos()).")
    r = s.nueva("r", "ResultadoValidacion", "ResultadoValidacion de la Capa de Servicios; cada «create» está en una "
                                            "rama excluyente.")
    L["tarjeta_r"] = r
    informe = s.nueva("informe", "InformeEstructura", "Value Object que junta los errores de estructura.")
    tipo = s.nueva("tipoIdentificacion", "dominio:TipoIdentificacion", NOTA_REPOSITORIO.format(
        repo="el Repository de tipos de identificación (EnsambladorPersona.ensamblar)"))
    usuario_clase = s.nueva("", "dominio:Usuario", "Clase Usuario del dominio: métodos estáticos esNombreUsuarioValido "
                                                   "y esCredencialSegura.")
    personas = s.existente(L["personas"])
    usuarios = s.existente(L["usuarios"])
    verificar_tarjeta = s.existente(L["verificarTarjeta"])
    e = s.nueva("e", "CatalogoIncompleto", "ErrorAccesoDatos o CatalogoIncompleto que atrapa ValidarDatos.ejecutar.")
    L.update(acc005_r=r)
    s.nota("También llama a ValidarDatos.ejecutar CrearPerfilCliente.guardar (DS-ACC-004) con el mismo objeto "
           "validarRegistro. Persona.verificarEstructura(informe) es el método plantilla (Template Method) y "
           "Cliente.verificarEstructuraEspecifica su paso variable.")
    s.m(entrada, validar, "ejecutar", "solicitud", "ResultadoValidacion")
    with s.frag("try", "[try]", "ValidarDatos.ejecutar(): try / catch (ErrorAccesoDatos | CatalogoIncompleto e)."):
        s.m(validar, validar, "validar", "solicitud", "ResultadoValidacion")
        s.m(validar, ensamblador, "ensamblar", "solicitud", "Candidata")
        diagrama_ensamblar(s, L, ensamblador, solicitud, datos)
        candidata = s.existente(L["ens_candidata"])
        cliente = s.existente(L["ens_cliente"])
        direccion = s.existente(L["ens_direccion"])
        s.r(ensamblador, validar, "candidata: Candidata")
        s.m(validar, solicitud, "datos", "", "DatosPerfil")
        s.m(validar, validar, "verificarEstructura", "candidata, solicitud.datos()", "List<String>")
        s.m(validar, candidata, "construida", "", "boolean")
        with s.frag("alt", "[!candidata.construida()]"):
            s.m(validar, candidata, "errores", "", "List<String>")
            s.operando("[else]")
            s.c(validar, informe, "InformeEstructura")
            s.m(validar, candidata, "persona", "", "Persona")
            s.r(candidata, validar, "cliente: Persona")
            s.m(validar, cliente, "verificarEstructura", "informe", "boolean")
            s.m(cliente, cliente, "tieneCamposObligatorios", "", "boolean")
            s.m(cliente, cliente, "validarIdentificacion", "", "boolean")
            s.m(cliente, tipo, "describirFormato", "", "String")
            s.m(cliente, informe, "exigir", 'validarIdentificacion(), "La identificación no cumple el formato de " + …',
                "boolean")
            s.m(cliente, cliente, "validarNombreCompleto", "", "boolean")
            s.m(cliente, informe, "exigir", "validarNombreCompleto(), MENSAJE_NOMBRE", "boolean")
            s.m(cliente, cliente, "validarFormatoCorreo", "", "boolean")
            s.m(cliente, informe, "exigir", "validarFormatoCorreo(), MENSAJE_CORREO", "boolean")
            s.m(cliente, cliente, "validarFormatoTelefono", "", "boolean")
            s.m(cliente, informe, "exigir", "validarFormatoTelefono(), MENSAJE_TELEFONO", "boolean")
            s.m(cliente, cliente, "verificarEstructuraEspecifica", "informe", "boolean")
            s.m(cliente, direccion, "estaCompleta", "", "boolean")
            s.m(cliente, direccion, "validarCodigoPostal", "", "boolean")
            s.m(cliente, informe, "exigir", "direccionValida, MENSAJE_DIRECCION", "boolean")
            s.m(cliente, informe, "exigir", "!sitiosWeb.isEmpty(), MENSAJE_SITIO", "boolean")
            s.m(cliente, cliente, "tieneTarjetas", "", "boolean")
            s.m(cliente, informe, "exigir", "tieneTarjetas(), MENSAJE_TARJETA", "boolean")
            s.r(cliente, validar, "boolean")
            s.m(validar, usuario_clase, "esNombreUsuarioValido", "d.nombreUsuario", "boolean")
            s.m(validar, informe, "exigir", "Usuario.esNombreUsuarioValido(d.nombreUsuario), Usuario.MENSAJE_USUARIO",
                "boolean")
            with s.frag("opt", "[d.incluyeCredencial]"):
                s.m(validar, usuario_clase, "esCredencialSegura", "d.credencial", "boolean")
                s.m(validar, informe, "exigir", "Usuario.esCredencialSegura(d.credencial), Usuario.MENSAJE_CLAVE",
                    "boolean")
                with s.frag("opt", "[informe.exigir(…) == true]"):
                    s.m(validar, informe, "exigir", "d.credencial.equals(d.confirmacionCredencial), "
                                                    "Usuario.MENSAJE_CONFIRMACION", "boolean")
            s.m(validar, informe, "errores", "", "List<String>")
        with s.frag("break", "[!erroresEstructura.isEmpty()]  FE-1", "DA-ACC-005: ¿Estructura de datos válida? = No."):
            s.c(validar, r, "ResultadoValidacion", 'CodigoResultadoValidacion.ESTRUCTURA_NO_VALIDA, '
                                                   'String.join("\\n", erroresEstructura)', otra_rama=True)
        s.m(validar, candidata, "personaExistente", "", "Optional<Persona>")
        s.m(validar, validar, "verificarNoRegistrado", "solicitud, candidata.personaExistente().orElse(null)",
            "List<String>")
        s.m(validar, solicitud, "datos", "", "DatosPerfil")
        s.m(validar, validar, "cambiaIdentificacion", "existente, d", "boolean")
        with s.frag("opt", "[cambiaIdentificacion(existente, d)]", "existente == null en ACC-004: siempre cambia."):
            s.m(validar, personas, "existeIdentificacion", "d.codigoTipoIdentificacion, d.identificacion.trim()",
                "boolean")
        s.m(validar, validar, "cambiaCorreo", "existente, d", "boolean")
        with s.frag("opt", "[cambiaCorreo(existente, d)]"):
            s.m(validar, personas, "existeCorreo", "d.correo.trim()", "boolean")
        s.m(validar, validar, "cambiaUsuario", "existente, d", "boolean")
        with s.frag("opt", "[cambiaUsuario(existente, d)]"):
            s.m(validar, usuarios, "existeNombreUsuario", "d.nombreUsuario.trim()", "boolean")
        s.m(validar, solicitud, "tipo", "", "TipoPerfil")
        with s.frag("opt", "[solicitud.tipo() == TipoPerfil.EMPLEADO && cambiaCodigoEmpleado(existente, d)]"):
            s.m(validar, personas, "existeCodigoEmpleado", "d.codigoEmpleado.trim()", "boolean")
        with s.frag("opt", "[solicitud.tipo() == TipoPerfil.DISTRIBUIDOR && cambiaCodigoDistribuidor(existente, d)]"):
            s.m(validar, personas, "existeCodigoDistribuidor", "d.codigoDistribuidor.trim()", "boolean")
        with s.frag("break", "[!registrados.isEmpty()]  FE-2", "DA-ACC-005: ¿Datos ya están registrados? = Sí."):
            s.c(validar, r, "ResultadoValidacion", 'CodigoResultadoValidacion.DATOS_YA_REGISTRADOS, "Ya existe un '
                                                   'perfil registrado con: " + …', otra_rama=True)
        s.m(validar, validar, "esCliente", "solicitud", "boolean")
        s.m(validar, solicitud, "tipo", "", "TipoPerfil")
        with s.frag("alt", "[esCliente(solicitud) && solicitud.datos().incluyeTarjeta]  FP",
                    "DA-ACC-005: ¿Es Cliente? = Sí → ¿Tarjeta válida?"):
            s.m(validar, validar, "verificarTarjetaNueva", "candidata, solicitud.datos()", "ResultadoValidacion")
            s.m(validar, candidata, "tarjetaNueva", "", "TarjetaCredito")
            with s.frag("alt", "[candidata.tarjetaNueva() == null]  FE-3"):
                s.c(validar, r, "ResultadoValidacion", "CodigoResultadoValidacion.TARJETA_NO_VALIDA, MENSAJE_FRANQUICIA",
                    otra_rama=True)
                s.operando("[else]")
                s.m(validar, verificar_tarjeta, "ejecutar", "candidata.tarjetaNueva(), d.codigoSeguridad",
                    "ResultadoValidacion")
                diagrama_verificar_tarjeta(s, L)
                s.r(verificar_tarjeta, validar, "tarjeta: ResultadoValidacion")
            s.m(validar, r, "valido", "", "boolean")
            with s.frag("break", "[!tarjeta.valido()]  FE-3"):
                s.r(validar, validar, "tarjeta")
            s.operando("[else]  FA-1")
        s.c(validar, r, "ResultadoValidacion.datosValidos", otra_rama=True)
        s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-4")
        s.m(validar, e, "getMessage", "", "String")
        s.c(validar, r, "ResultadoValidacion", "CodigoResultadoValidacion.ERROR_CONEXION_BD, e.getMessage()",
            otra_rama=True)
    s.r(validar, s.frontera("r: ResultadoValidacion"), "r: ResultadoValidacion")


# ================================================================================================ ACC-006
def diagrama_dialogo(s, L, clase):
    """VerificacionCorreoDialog.verificar ejemplifica el diálogo: «create» y cuerpo del constructor privado."""
    d = s.nueva("d", "VerificacionCorreoDialog", "Diálogo modal; lo ejemplifica VerificacionCorreoDialog.verificar.")
    codigo = s.nueva("codigo", "CampoTexto", "Campo codigo del diálogo.")
    raiz = s.nueva("raiz", "JPanel", "Variable local del constructor.")
    centro = s.nueva("centro", "JPanel", "Variable local del constructor.")
    verificar = s.nueva("verificar", "Boton", "Botón «Verificar» (variable local).")
    reenviar = s.nueva("reenviar", "Boton", "Botón «Reenviar código» (variable local).")
    cancelar = s.nueva("cancelar", "Boton", "Botón «Cancelar» (variable local).")
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    fila = s.nueva("p", "JPanel", "Fila de botones de Componentes.filaBotones (cancelar, reenviar, verificar).")
    L.update(dialogo=d, dialogo_codigo=codigo, dialogo_verificar=verificar, dialogo_reenviar=reenviar,
             dialogo_cancelar=cancelar)
    s.nota("Se omiten la cabecera (JLabel y Componentes.parrafo), el PanelTarjeta simulado (solo el JLabel buzon), el "
           "JLabel estado y las llamadas cosméticas (setFont, setBorder, setResizable, setLocationRelativeTo).")
    s.c(clase, d, "VerificacionCorreoDialog", "w, correo, servicio")
    s.m(d, d, "super", 'padre, "Verificación de correo electrónico", ModalityType.APPLICATION_MODAL')
    s.c(d, codigo, "CampoTexto", '"000000", 8')
    s.c(d, raiz, "JPanel", "new BorderLayout(0, 16)")
    s.c(d, centro, "JPanel", "new BorderLayout(0, 12)")
    s.m(d, centro, "add", "codigo, BorderLayout.CENTER")
    s.m(d, raiz, "add", "centro, BorderLayout.CENTER")
    s.c(d, verificar, "Boton", '"Verificar", Boton.Variante.PRIMARIO, e -> verificar()')
    s.c(d, reenviar, "Boton", '"Reenviar código", Boton.Variante.SECUNDARIO, e -> enviar()')
    s.c(d, cancelar, "Boton", '"Cancelar", Boton.Variante.SECUNDARIO, e -> dispose()')
    s.m(d, componentes, "filaBotones", "FlowLayout.RIGHT, cancelar, reenviar, verificar", "JPanel")
    s.c(componentes, fila, "JPanel", "new FlowLayout(alineacion, 10, 0)")
    with s.frag("loop", "[b : botones]"):
        s.m(componentes, fila, "add", "cancelar")
        s.m(componentes, fila, "add", "reenviar")
        s.m(componentes, fila, "add", "verificar")
    s.r(componentes, d, "p: JPanel")
    s.m(d, raiz, "add", "Componentes.filaBotones(…), BorderLayout.SOUTH")
    s.m(d, d, "getRootPane().setDefaultButton", "verificar")
    s.m(d, d, "setContentPane", "raiz")
    s.m(d, d, "pack")


def diagrama_enviar(s, L, llamador):
    """VerificacionCorreoDialog.enviar(): se dibuja cada vez que se ejecuta (primer envío y «Reenviar código»)."""
    d = s.existente(L["dialogo"])
    vctrl = s.nueva("servicio", "VerificacionCorreoControlador", "Campo servicio (PuertoVerificacionCorreo) del "
                                                                 "diálogo; lo ejemplificó servicios.verificacionCorreo "
                                                                 "(DS-ACC-004).", reutilizar=True)
    L["vctrl"] = vctrl
    enviar = s.existente(L["enviarCodigo"])
    verificacion = s.nueva("verificacion", "VerificacionEnCurso", "Campo verificacion de VerificacionCorreoControlador "
                                                                  "(VerificacionEnCurso.para(correo), DS-ACC-004).",
                           reutilizar=True)
    cuenta = s.nueva("cuenta", "dominio:Usuario", "Cuenta provisional de la verificación: new Usuario(null, \"\") en "
                                                  "VerificacionEnCurso.para (DS-ACC-004).", reutilizar=True)
    L.update(verificacion=verificacion, verificacion_cuenta=cuenta)
    reloj = s.existente(L["reloj"])
    lector = s.existente(L["lector"])
    parametros = s.existente(L["parametros"])
    parametro = s.nueva("", "ParametroSistema", NOTA_REPOSITORIO.format(repo="parametros.buscarPorCodigo"))
    e = s.nueva("e", "CatalogoIncompleto", "Cada «create» está en una rama excluyente.")
    token = s.nueva("token", "TokenSeguridad", "Token de verificación de la cuenta: lo ejemplifica cuenta.emitirToken, "
                                               "o es el vigente que devuelve buscarTokenVigente.")
    token_clase = s.nueva("", "TokenSeguridad", "Clase TokenSeguridad: método estático hashDe.")
    generador = s.existente(L["generadorCodigo"])
    correo = s.existente(L["correo"])
    error_red = s.nueva("", "ErrorRed", "Excepción de la Capa de Servicios (puerto INotificador).")
    simulado = s.nueva("", "CorreoSimulado", "Correo que guarda la bandeja simulada.")
    r = s.nueva("r", "ResultadoVerificacionCorreo", "Record; cada «create» está en una rama excluyente.")
    ex_neg = s.nueva("ex", "ExcepcionNegocio", "La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex.")
    ex_red = s.nueva("ex", "ExcepcionRed", "La lanza VerificacionCorreoControlador; el diálogo la atrapa como ex.")
    bandeja = s.existente(L["bandeja"])
    enviado = s.nueva("", "CorreoEnviado", "NotificadorCorreo.CorreoEnviado que arma la lambda bandeja.")
    codigo = s.existente(L["dialogo_codigo"])
    mensajes = s.existente(L["mensajes"])
    L.update(token=token, parametro_006=parametro, e_006=e, r_006=r, ex_neg_006=ex_neg)
    with s.frag("try", "[try]", "VerificacionCorreoDialog.enviar(): try { c = servicio.enviarCodigo(); … return true; } catch (ExcepcionNegocio ex) { … } catch (ExcepcionRed ex) { … }"):
        s.m(d, vctrl, "enviarCodigo", "", "CorreoEnviado")
        s.m(vctrl, enviar, "ejecutar", "verificacion", "ResultadoVerificacionCorreo")
        with s.frag("try", "[try]", "EnviarCodigoVerificacion.ejecutar(): try / catch (ErrorRed) / catch (ErrorAccesoDatos | "
                                    "CatalogoIncompleto)."):
            s.m(enviar, verificacion, "cuenta", "", "Usuario")
            s.m(enviar, verificacion, "correo", "", "String")
            s.m(enviar, enviar, "enviar", "verificacion.cuenta(), verificacion.correo()", "ResultadoVerificacionCorreo")
            s.m(enviar, reloj, "ahora", "", "LocalDateTime")
            primero = True
            for codigo_param in ("MAX_ENVIOS_CODIGO", "VIGENCIA_TOKEN_MINUTOS", "MAX_INTENTOS_CODIGO"):
                leer_entero(s, enviar, lector, parametros, parametro, e, f"ParametroSistema.{codigo_param}", not primero)
                primero = False
            s.m(enviar, cuenta, "buscarTokenVigente", "TipoToken.VERIFICACION_CORREO, ahora", "Optional<TokenSeguridad>")
            with s.frag("opt", "[hay token vigente]"):
                s.m(enviar, token, "superaMaximoEnvios", "maximoEnvios", "boolean")
            with s.frag("break", "[llegoAlLimite]  FE-2", "DA-ACC-006: ¿Envíos realizados < 5? = No."):
                s.c(enviar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.LIMITE_ENVIOS, "
                                                              "MENSAJE_LIMITE.formatted(maximoEnvios), maximoEnvios, 0")
            s.m(enviar, generador, "generar", "", "String")
            s.r(generador, enviar, "codigo: String")
            s.m(enviar, token_clase, "hashDe", "codigo", "String")
            s.m(enviar, cuenta, "emitirToken", "TipoToken.VERIFICACION_CORREO, TokenSeguridad.hashDe(codigo), ahora, "
                                               "vigenciaMinutos", "TokenSeguridad")
            s.m(cuenta, cuenta, "removerTokensVencidos", "emision")
            s.m(cuenta, cuenta, "buscarTokenVigente", "tipo, emision", "Optional<TokenSeguridad>")
            with s.frag("alt", "[vigente.isPresent()]", "Reenvío: el token vigente recibe el código nuevo y conserva "
                                                         "envíos e intentos."):
                s.m(cuenta, token, "renovarCodigo", "codigoHash, emision, vigenciaMinutos")
                s.operando("[else]")
                s.c(cuenta, token, "TokenSeguridad", "null, tipo, codigoHash, emision, vigenciaMinutos")
            s.r(cuenta, enviar, "token: TokenSeguridad")
            s.m(enviar, token, "registrarEnvio")
            s.m(enviar, correo, "enviarCodigoVerificacion", "correo, codigo")
            with s.frag("break", '[Boolean.getBoolean("chibchaweb.simularErrorRed")]', "Error de red simulado."):
                s.c(correo, error_red, "ErrorRed", "MENSAJE_SIN_RED")
                s.throw(correo, enviar, "ErrorRed")
            s.c(correo, simulado, "CorreoSimulado", 'correo, ASUNTO_CODIGO, "Su código de verificación es " + codigo + "."')
            s.m(enviar, token, "enviosRealizados", "", "int")
            s.m(enviar, token, "intentosRestantes", "maximoIntentos", "int")
            s.c(enviar, r, "ResultadoVerificacionCorreo", 'CodigoVerificacionCorreo.CODIGO_ENVIADO, "", '
                                                          "token.enviosRealizados(), token.intentosRestantes(maximoIntentos)",
                otra_rama=True)
            s.operando("[catch (ErrorRed e)]  FE-4")
            s.c(enviar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.ERROR_RED, e.getMessage(), 0, 0",
                otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]")
            s.c(enviar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.ERROR_DATOS, e.getMessage(), 0, 0",
                otra_rama=True)
        s.r(enviar, vctrl, "r: ResultadoVerificacionCorreo")
        s.m(vctrl, r, "codigo", "", "CodigoVerificacionCorreo")
        with s.frag("alt", "[r.codigo() == CodigoVerificacionCorreo.LIMITE_ENVIOS]"):
            s.m(vctrl, r, "mensaje", "", "String")
            s.c(vctrl, ex_neg, "ExcepcionNegocio", "r.mensaje()")
            s.throw(vctrl, d, "ExcepcionNegocio")
            s.operando("[!r.exitoso()]")
            s.m(vctrl, r, "exitoso", "", "boolean")
            s.m(vctrl, r, "mensaje", "", "String")
            s.c(vctrl, ex_red, "ExcepcionRed", "r.mensaje()")
            s.throw(vctrl, d, "ExcepcionRed")
            s.operando("[else]")
            s.m(vctrl, vctrl, "recordar", "r")
            s.m(vctrl, r, "enviosRealizados", "", "int")
            s.m(vctrl, r, "intentosRestantes", "", "int")
            s.m(vctrl, verificacion, "correo", "", "String")
            s.m(vctrl, bandeja, "ultimoPara", "verificacion.correo()", "CorreoEnviado")
            s.m(bandeja, correo, "ultimoPara", "destinatario", "Optional<CorreoSimulado>")
            s.r(correo, bandeja, "Optional<CorreoSimulado>")
            with s.frag("alt", "[correo presente]"):
                s.m(bandeja, simulado, "destinatario", "", "String")
                s.m(bandeja, simulado, "asunto", "", "String")
                s.m(bandeja, simulado, "cuerpo", "", "String")
                s.c(bandeja, enviado, "CorreoEnviado", "c.destinatario(), c.asunto(), c.cuerpo()")
                s.operando("[else]")
                s.throw(bandeja, vctrl, "IllegalStateException")
            s.r(bandeja, vctrl, "c: CorreoEnviado")
            s.r(vctrl, d, "c: CorreoEnviado")
        s.m(d, d, "buzon.setText", '"<html><b>Bandeja simulada · " + c.destinatario + "</b><br>" + c.cuerpo + "</html>"')
        s.m(d, codigo, "setText", '""')
        s.m(d, d, "actualizarEstado")
        s.m(d, vctrl, "getIntentosRestantes", "", "int")
        s.m(d, vctrl, "getEnviosRealizados", "", "int")
        s.m(d, d, "estado.setText", '"Intentos restantes: " + … + " de " + ServicioVerificacionCorreo.MAX_ENVIOS')
        s.r(d, llamador, "true")
        s.operando("[catch (ExcepcionNegocio ex)]  FE-2")
        s.m(d, ex_neg, "getMessage", "", "String")
        s.m(d, mensajes, "advertencia", 'this, "Límite de envíos alcanzado", ex.getMessage()')
        s.m(d, d, "dispose")
        s.r(d, llamador, "false")
        s.operando("[catch (ExcepcionRed ex)]  FE-4")
        s.m(d, ex_red, "getMessage", "", "String")
        s.m(d, mensajes, "errorRed", "this, ex.getMessage()")
        s.m(d, d, "dispose")
        s.r(d, llamador, "false")


def diagrama_acc_006(s, L):
    # Lo llama DS-ACC-004 con un ref: la llamada entra por el Gate «verificar» del borde del diagrama y el valor sale
    # por el Gate «d.verificado: boolean».
    s.nombres_frontera = ("verificar", "d.verificado: boolean")
    entrada = s.frontera("verificar")
    usuario = s.existente(L["actor"])
    registro = s.existente(L["registro"])
    clase = s.nueva("", "VerificacionCorreoDialog", "Clase VerificacionCorreoDialog: método estático verificar.")
    componentes = s.nueva("", "Componentes", "Clase con métodos estáticos.")
    s.nota("Lo llama CrearPerfilPanel.confirmar (DS-ACC-004): VerificacionCorreoDialog.verificar(this, datos.correo, "
           "acceso.servicios().verificacionCorreo(datos.correo)). El controlador servicio (VerificacionCorreoControlador), "
           "su verificación y la cuenta provisional los ejemplifica DS-ACC-004 antes de llamar a este diagrama.")
    s.m(entrada, clase, "verificar",
        "this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)", "boolean")
    s.m(clase, componentes, "ventanaDe", "padre", "Window")
    s.r(componentes, clase, "w: Window")
    diagrama_dialogo(s, L, clase)
    d = s.existente(L["dialogo"])
    codigo = s.existente(L["dialogo_codigo"])
    b_verificar = s.existente(L["dialogo_verificar"])
    b_reenviar = s.existente(L["dialogo_reenviar"])
    b_cancelar = s.existente(L["dialogo_cancelar"])
    s.m(clase, d, "enviar", "", "boolean")
    diagrama_enviar(s, L, clase)
    vctrl = s.existente(L["vctrl"])
    verificacion = s.existente(L["verificacion"])
    cuenta = s.existente(L["verificacion_cuenta"])
    token = s.existente(L["token"])
    with s.frag("break", "[!d.enviar()]", "No se pudo enviar el código: el correo queda sin verificar."):
        s.r(clase, registro, "false")
    s.m(clase, d, "pack")
    s.m(clase, d, "setVisible", "true")
    s.nota("setVisible(true) bloquea hasta que el diálogo se cierra (modal). Mientras tanto el usuario usa los botones.")
    verificar = s.existente(L["verificarCodigo"])
    reloj = s.existente(L["reloj"])
    lector = s.existente(L["lector"])
    parametros = s.existente(L["parametros"])
    parametro = s.nueva("", "ParametroSistema", NOTA_REPOSITORIO.format(repo="parametros.buscarPorCodigo"))
    e = s.nueva("e", "CatalogoIncompleto", "La ejemplifica LectorParametros dentro de VerificarCodigo.ejecutar.")
    r = s.nueva("r", "ResultadoVerificacionCorreo", "Record que devuelve VerificarCodigo.ejecutar; cada «create» está "
                                                    "en una rama excluyente.")
    ex_neg = s.nueva("ex", "ExcepcionNegocio", "La lanza VerificacionCorreoControlador.validar; el diálogo la atrapa "
                                               "como ex.")
    mensajes = s.existente(L["mensajes"])
    with s.frag("loop", "[mientras el diálogo esté abierto]"):
        with s.frag("alt", "[el usuario pulsa «Verificar» (o Enter)]"):
            s.m(usuario, codigo, "escribe el código recibido")
            s.m(usuario, b_verificar, "clic en «Verificar»")
            s.m(b_verificar, d, "verificar")
            with s.frag("try", "[try]", "VerificacionCorreoDialog.verificar(): try { if (servicio.validar(codigo.valor())) { … } … } catch (ExcepcionNegocio ex) { … }"):
                s.m(d, codigo, "valor", "", "String")
                s.m(d, vctrl, "validar", "codigo.valor()", "boolean")
                s.m(vctrl, verificar, "ejecutar", "verificacion, codigo", "ResultadoVerificacionCorreo")
                with s.frag("try", "[try]", "VerificarCodigo.ejecutar(): try / catch (ErrorAccesoDatos | "
                                            "CatalogoIncompleto e)."):
                    s.m(verificar, verificacion, "cuenta", "", "Usuario")
                    s.m(verificar, verificar, "verificar", "verificacion.cuenta(), codigo", "ResultadoVerificacionCorreo")
                    s.m(verificar, reloj, "ahora", "", "LocalDateTime")
                    leer_entero(s, verificar, lector, parametros, parametro, e, "ParametroSistema.MAX_INTENTOS_CODIGO", True)
                    s.m(verificar, cuenta, "buscarTokenVigente", "TipoToken.VERIFICACION_CORREO, ahora",
                        "Optional<TokenSeguridad>")
                    s.r(cuenta, verificar, "vigente: Optional<TokenSeguridad>")
                    with s.frag("break", "[vigente.isEmpty()]  FE-1", "Sin código vigente (vencido o nunca enviado)."):
                        s.m(verificar, verificar, "invalido", "0, maximoIntentos", "ResultadoVerificacionCorreo")
                        s.c(verificar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.CODIGO_INVALIDO, "
                                                                         "MENSAJE_INVALIDO, envios, restantes", otra_rama=True)
                    s.m(verificar, token, "superaMaximoIntentos", "maximoIntentos", "boolean")
                    with s.frag("break", "[token.superaMaximoIntentos(maximoIntentos)]  FE-5"):
                        s.m(verificar, token, "enviosRealizados", "", "int")
                        s.c(verificar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.INTENTOS_AGOTADOS, "
                                                                         "MENSAJE_AGOTADOS, token.enviosRealizados(), 0",
                            otra_rama=True)
                    s.m(verificar, token, "coincide", "codigo", "boolean")
                    with s.frag("alt", "[token.coincide(codigo)]  FP", "DA-ACC-006: «Registrar correo como verificado»."):
                        s.m(verificar, token, "marcarUsado")
                        s.m(verificar, cuenta, "activar")
                        s.m(verificar, token, "enviosRealizados", "", "int")
                        s.m(verificar, token, "intentosRestantes", "maximoIntentos", "int")
                        s.c(verificar, r, "ResultadoVerificacionCorreo", 'CodigoVerificacionCorreo.CORREO_VERIFICADO, "", '
                                                                         "token.enviosRealizados(), "
                                                                         "token.intentosRestantes(maximoIntentos)",
                            otra_rama=True)
                        s.operando("[else]  FE-1")
                        s.m(verificar, token, "registrarIntentoFallido")
                        s.m(verificar, token, "enviosRealizados", "", "int")
                        s.m(verificar, token, "intentosRestantes", "maximoIntentos", "int")
                        s.m(verificar, verificar, "invalido", "token.enviosRealizados(), "
                                                              "token.intentosRestantes(maximoIntentos)",
                            "ResultadoVerificacionCorreo")
                        s.c(verificar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.CODIGO_INVALIDO, "
                                                                         "MENSAJE_INVALIDO, envios, restantes", otra_rama=True)
                    s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]")
                    s.c(verificar, r, "ResultadoVerificacionCorreo", "CodigoVerificacionCorreo.ERROR_DATOS, "
                                                                     "e.getMessage(), 0, 0", otra_rama=True)
                s.r(verificar, vctrl, "r: ResultadoVerificacionCorreo")
                s.m(vctrl, r, "codigo", "", "CodigoVerificacionCorreo")
                with s.frag("break", "[INTENTOS_AGOTADOS || ERROR_DATOS]"):
                    s.m(vctrl, r, "mensaje", "", "String")
                    s.c(vctrl, ex_neg, "ExcepcionNegocio", "r.mensaje()", otra_rama=True)
                    s.throw(vctrl, d, "ExcepcionNegocio")
                s.m(vctrl, vctrl, "recordar", "r")
                s.m(vctrl, r, "enviosRealizados", "", "int")
                s.m(vctrl, r, "intentosRestantes", "", "int")
                s.m(vctrl, r, "exitoso", "", "boolean")
                s.r(vctrl, d, "boolean")
                with s.frag("alt", "[servicio.validar(codigo.valor())]  FP"):
                    s.m(d, d, "dispose")
                    s.operando("[else]  FE-1")
                    s.m(d, codigo, "marcarError", "true")
                    s.m(d, d, "actualizarEstado")
                    s.m(d, vctrl, "getIntentosRestantes", "", "int")
                    s.m(d, vctrl, "getEnviosRealizados", "", "int")
                    s.m(d, vctrl, "getIntentosRestantes", "", "int")
                    with s.frag("alt", "[servicio.getIntentosRestantes() <= 0]"):
                        s.m(d, mensajes, "error", 'this, "Código inválido", "Se agotaron los intentos. El correo no fue '
                                                  'verificado."')
                        s.m(d, d, "dispose")
                        s.operando("[else]")
                        s.m(d, mensajes, "error", 'this, "Código inválido", "El código ingresado no es correcto."')
                s.operando("[catch (ExcepcionNegocio ex)]  FE-5")
                s.m(d, ex_neg, "getMessage", "", "String")
                s.m(d, mensajes, "error", 'this, "Código inválido", ex.getMessage()')
                s.m(d, d, "dispose")
            s.operando("[el usuario pulsa «Reenviar código»]  FA")
            s.m(usuario, b_reenviar, "clic en «Reenviar código»")
            s.m(b_reenviar, d, "enviar", "", "boolean")
            diagrama_enviar(s, L, b_reenviar)
            s.operando("[el usuario pulsa «Cancelar»]")
            s.m(usuario, b_cancelar, "clic en «Cancelar»")
            s.m(b_cancelar, d, "dispose")
    s.r(clase, s.frontera("d.verificado: boolean"), "d.verificado: boolean")


# ================================================================================================ ACC-004
def dibujar_limpiar(s, formulario, W, habilitar=None):
    """FormularioPerfil.limpiar(). ``habilitar``: los campos de la tarjeta, si el modo es EDICION_CLIENTE."""
    with s.frag("loop", "[c : identificacion, nombre, telefono, correo, direccion, ciudad, departamento, codigoPostal, "
                        "usuario, codigoEmpleado, codigoDistribuidor, numeroTarjeta, titular]"):
        for campo in CAMPOS_TEXTO:
            s.m(formulario, W[campo], "setText", '""')
    s.m(formulario, W["pais"], "setText", '"Colombia"')
    for campo in ("clave", "confirmacion", "cvv"):
        s.m(formulario, W[campo], "setText", '""')
    s.m(formulario, W["actualizarTarjeta"], "setSelected", "false")
    with s.frag("opt", "[modo == Modo.EDICION_CLIENTE]"):
        s.m(formulario, formulario, "habilitarTarjeta", "false")
        if habilitar:
            with s.frag("loop", "[c : new JComponent[]{franquicia, numeroTarjeta, titular, mes, anio, cvv}]"):
                for nombre in ("franquicia", "numeroTarjeta", "titular", "mes", "anio", "cvv"):
                    s.m(formulario, habilitar[nombre], "setEnabled", "activo")


def diagrama_obtener_datos(s, L, prefijo="registro", edicion=False):
    formulario = s.existente(L[f"{prefijo}_formulario"])
    d = s.nueva("d", "gui:DatosPerfil", "DatosPerfil de la GUI (controlador.simulado.modelo), variable local.")
    direccion = s.nueva("", "gui:Direccion", "new Direccion(…) de la GUI, asignada a d.direccion.")
    W = {k: s.existente(L[f"{prefijo}_{k}"]) for k in (
        "tipoId", "identificacion", "nombre", "correo", "telefono", "direccion", "ciudad", "departamento", "pais",
        "codigoPostal", "usuario", "clave", "confirmacion", "codigoEmpleado", "area", "nivel", "codigoDistribuidor",
        "plan", "periodo", "actualizarTarjeta", "franquicia", "numeroTarjeta", "titular", "mes", "anio", "cvv")
          if k != "actualizarTarjeta" or edicion}
    if edicion:
        s.nota("Modo EDICION_CLIENTE: d.incluyeCredencial = modo.esCreacion() || !d.credencial.isEmpty() (solo si "
               "escribió una contraseña nueva) y d.incluyeTarjeta = … || (modo == Modo.EDICION_CLIENTE && "
               "actualizarTarjeta.isSelected()).")
    else:
        s.nota("Modo REGISTRO_CLIENTE: d.incluyeCredencial = modo.esCreacion() || …  y  d.incluyeTarjeta = modo == "
               "Modo.REGISTRO_CLIENTE || …: las partes de la derecha no se evalúan.")
    s.c(formulario, d, "DatosPerfil")

    def valor(campo):
        s.m(formulario, W[campo], "valor", "", "String")

    def seleccion(campo, tipo):
        s.m(formulario, W[campo], "getSelectedItem", "", "Object")
        s.r(W[campo], formulario, f"({tipo})")

    seleccion("tipoId", "TipoIdentificacion")
    for campo in ("identificacion", "nombre", "correo", "telefono"):
        valor(campo)
    for campo in ("direccion", "ciudad", "departamento", "pais", "codigoPostal"):
        valor(campo)
    s.c(formulario, direccion, "Direccion", "direccion.valor(), ciudad.valor(), departamento.valor(), pais.valor(), "
                                            "codigoPostal.valor()")
    for campo in ("usuario", "clave", "confirmacion", "codigoEmpleado"):
        valor(campo)
    seleccion("area", "AreaEmpleado")
    s.m(formulario, W["nivel"], "isEnabled", "", "boolean")
    with s.frag("opt", "[nivel.isEnabled()]"):
        seleccion("nivel", "NivelSoporte")
    valor("codigoDistribuidor")
    seleccion("plan", "PlanHosting")
    seleccion("periodo", "PeriodoPago")
    if edicion:
        s.m(formulario, W["actualizarTarjeta"], "isSelected", "", "boolean")
        s.r(W["actualizarTarjeta"], formulario, "boolean")
    seleccion("franquicia", "FranquiciaTarjeta")
    valor("numeroTarjeta")
    valor("titular")
    for campo in ("mes", "anio"):
        s.m(formulario, W[campo], "getSelectedItem", "", "Object")
        with s.frag("opt", f"[{campo}.getSelectedItem() != null]"):
            seleccion(campo, "Integer")
    valor("cvv")
    L.update(gui_datos=d, gui_direccion=direccion)


def diagrama_mapper(s, L, nota_alt="En ACC-004 siempre existente == null (TipoPerfil.CLIENTE)."):
    """ValidacionMapper.aSolicitud(f, rol, existente): aDatos(f) y luego alCrear o alModificar."""
    mapper = s.nueva("", "ValidacionMapper", "Clase con métodos estáticos (controlador.mappers).")
    mapear_a_datos(s, L, mapper, mapper)
    solicitud = s.nueva("solicitud", "SolicitudValidacion", "Record que arma ValidacionMapper.aSolicitud; cada «create» "
                                                            "está en una rama excluyente.")
    L.update(map_solicitud=solicitud)
    d = L["map_datos"]
    with s.frag("alt", "[existente == null]", nota_alt):
        s.c(mapper, solicitud, "SolicitudValidacion.alCrear", "tipo, d")
        s.operando("[else]")
        s.c(mapper, solicitud, "SolicitudValidacion.alModificar", "tipo, d, existente.getId()", otra_rama=True)


def mapear_a_datos(s, L, mapper, llamador):
    """ValidacionMapper.aDatos(f): DatosPerfil de la Capa de Servicios con los códigos de los ítems de la GUI."""
    f = s.existente(L["gui_datos"])
    tipo = s.nueva("", "gui:TipoIdentificacion", "f.tipoIdentificacion (ítem del combo tipoId).")
    direccion = s.existente(L["gui_direccion"])
    area = s.nueva("", "gui:AreaEmpleado", "f.area (ítem del combo area).")
    nivel = s.nueva("", "gui:NivelSoporte", "f.nivelSoporte (ítem del combo nivel).")
    plan = s.nueva("", "gui:PlanHosting", "f.plan (ítem del combo plan).")
    periodo = s.nueva("", "gui:PeriodoPago", "f.periodoPago (ítem del combo periodo).")
    franquicia = s.nueva("", "gui:FranquiciaTarjeta", "f.franquicia (ítem del combo franquicia).")
    d = s.nueva("d", "DatosPerfil", "DatosPerfil de la Capa de Servicios que arma ValidacionMapper.aDatos.")
    L.update(map_datos=d)
    s.m(llamador, mapper, "aDatos", "f", "DatosPerfil")
    s.c(mapper, d, "DatosPerfil")
    for obj, cond, metodo, tipo_ret in ((tipo, "f.tipoIdentificacion != null", "getCodigo", "String"),
                                        (None, None, None, None),
                                        (area, "f.area != null", "getCodigo", "String"),
                                        (nivel, "f.nivelSoporte != null", "getNumero", "int"),
                                        (plan, "f.plan != null", "getCodigo", "String"),
                                        (periodo, "f.periodoPago != null", "getCodigo", "String"),
                                        (franquicia, "f.franquicia != null", "getCodigo", "String")):
        if obj is None:
            with s.frag("opt", "[f.direccion != null]"):
                for m in ("getLinea", "getCiudad", "getDepartamento", "getPais", "getCodigoPostal"):
                    s.m(mapper, direccion, m, "", "String")
            continue
        with s.frag("opt", f"[{cond}]"):
            s.m(mapper, obj, metodo, "", tipo_ret)
    s.r(mapper, llamador, "d: DatosPerfil")


def diagrama_acc_004(s, L, acc_005, acc_006):
    usuario = s.existente(L["actor"])
    b_crear = s.existente(L["inicio_crear"])
    panel_acceso = s.existente(L["panelAcceso"])
    registro = s.existente(L["registro"])
    ctrl = s.existente(L["registro_servicio"])
    en_curso = s.nueva("registro", "RegistroEnCurso", "Campo registro de CrearPerfilControlador (RegistroEnCurso.nuevo()).")
    formulario = s.existente(L["registro_formulario"])
    W = {k: s.existente(L[f"registro_{k}"]) for k in CAMPOS_TEXTO + ("pais", "clave", "confirmacion", "cvv",
                                                                     "actualizarTarjeta")}
    b_confirmar = s.existente(L["registro_confirmar"])
    mapper = s.nueva("", "ValidacionMapper", "Clase con métodos estáticos (controlador.mappers).")
    validar_cliente = s.existente(L["validarRegistroCliente"])
    validar = s.existente(L["validarRegistro"])
    r = s.existente(L["acc005_r"])
    rv = s.nueva("r", "gui:ResultadoValidacion", "ResultadoValidacion de la GUI que devuelve ValidacionMapper.aPantalla; "
                                                 "cada «create» está en una rama excluyente.")
    mensajes = s.existente(L["mensajes"])
    ventana = s.existente(L["ventana"])
    servicios = s.existente(L["servicios"])
    vctrl = s.existente(L["vctrl"])
    verificacion = s.existente(L["verificacion"])
    cuenta_v = s.existente(L["verificacion_cuenta"])
    verificaciones = s.existente(L["verificaciones"])
    dialogo = s.nueva("", "VerificacionCorreoDialog", "Clase VerificacionCorreoDialog: método estático verificar.")
    crear = s.existente(L["crearPerfil"])
    ensamblador = s.existente(L["ensambladorCrear"])
    lector = s.existente(L["lector"])
    parametros = s.existente(L["parametros"])
    parametro = s.nueva("", "ParametroSistema", NOTA_REPOSITORIO.format(repo="parametros.buscarPorCodigo"))
    roles = s.existente(L["rolesCliente"])
    e = s.nueva("e", "CatalogoIncompleto", "Cada «create» está en una rama excluyente; CrearPerfilCliente.ejecutar la "
                                           "atrapa como e.")
    rol = s.nueva("rolCliente", "dominio:Rol", NOTA_REPOSITORIO.format(repo="roles.buscarPorCodigo(rolCliente)"))
    sal = s.existente(L["generadorSal"])
    personas = s.existente(L["personas"])
    resultado = s.nueva("r", "ResultadoCrearPerfil", "Record; cada «create» está en una rama excluyente.")
    ex_bd = s.nueva("ex", "ExcepcionBaseDatos", "La lanza CrearPerfilControlador; CrearPerfilPanel la atrapa como ex.")
    ex_neg = s.nueva("ex", "ExcepcionNegocio", "La lanza CrearPerfilControlador; CrearPerfilPanel la atrapa como ex.")
    almacen = s.nueva("almacen", "AlmacenDatos", "Almacén en memoria de la GUI (AlmacenDatos.get() en "
                                                 "App.componerServicios); lo usa la lambda clientePorUsuario.")
    u_gui = s.nueva("", "gui:Usuario", "Cuenta de la GUI que devuelve almacen.buscarUsuario(nombre).")

    s.nota("Se omiten desplazamiento.getVerticalScrollBar().setValue(0) (cosmético) y los setFont/setBorder. "
           "ValidacionMapper.aSolicitud se ejecuta dos veces (validar y crearCliente) y EnsambladorPersona.ensamblar "
           "una vez aquí (CrearPerfilCliente.guardar): cada ejecución ejemplifica sus propios objetos.")
    # alMostrar
    s.m(usuario, b_crear, "clic en «Crear perfil de cliente»")
    s.m(b_crear, panel_acceso, "mostrar", "PanelAcceso.REGISTRO")
    s.m(panel_acceso, registro, "alMostrar")
    s.m(registro, ctrl, "nuevoRegistro")
    s.c(ctrl, en_curso, "RegistroEnCurso.nuevo")
    s.m(registro, formulario, "limpiar")
    dibujar_limpiar(s, formulario, W)
    s.m(panel_acceso, panel_acceso, "tarjetas.show", "contenido, tarjeta")
    # confirmar
    s.m(usuario, formulario, "diligencia datos personales, credenciales, paquete y tarjeta")
    s.m(usuario, b_confirmar, "clic en «Confirmar»")
    s.m(b_confirmar, registro, "confirmar")
    s.m(registro, formulario, "obtenerDatos", "", "DatosPerfil")
    diagrama_obtener_datos(s, L)
    s.r(formulario, registro, "datos: DatosPerfil")
    s.m(registro, ctrl, "validar", "datos, Rol.CLIENTE, null", "ResultadoValidacion")
    s.m(ctrl, mapper, "aSolicitud", "datos, rol, excluir", "SolicitudValidacion")
    diagrama_mapper(s, L)
    s.r(mapper, ctrl, "solicitud: SolicitudValidacion")
    s.m(ctrl, validar_cliente, "ejecutar", "registro, ValidacionMapper.aSolicitud(datos, rol, excluir)",
        "ResultadoValidacion")
    s.ref(acc_005, [validar, r], validar_cliente, "ejecutar", "solicitud", "ResultadoValidacion",
          "resultado: ResultadoValidacion", "«include» ACC-005 Validar Datos: validarRegistro.ejecutar(solicitud).")
    s.m(validar_cliente, r, "valido", "", "boolean")
    s.m(validar_cliente, r, "codigo", "", "CodigoResultadoValidacion")
    with s.frag("opt", "[!resultado.valido() && resultado.codigo() != ERROR_CONEXION_BD]",
                "DA-ACC-004: «¿Resultado?» = No → mensaje de error → «¿Intentos fallidos < 3?»."):
        s.m(validar_cliente, en_curso, "registrarRechazo")
    s.r(validar_cliente, ctrl, "resultado: ResultadoValidacion")
    s.m(ctrl, mapper, "aPantalla", "r", "ResultadoValidacion")
    s.m(mapper, r, "valido", "", "boolean")
    with s.frag("alt", "[r.valido()]"):
        s.c(mapper, rv, "ResultadoValidacion.valido")
        s.operando("[else]")
        s.m(mapper, r, "codigo", "", "CodigoResultadoValidacion")
        s.m(mapper, r, "mensaje", "", "String")
        s.c(mapper, rv, "ResultadoValidacion", "CodigoResultadoValidacion.valueOf(r.codigo().name()), r.mensaje()",
            otra_rama=True)
    s.r(mapper, ctrl, "ResultadoValidacion")
    s.r(ctrl, registro, "r: ResultadoValidacion")
    s.m(registro, rv, "getCodigo", "", "CodigoResultadoValidacion")
    with s.frag("break", "[r.getCodigo() == CodigoResultadoValidacion.ERROR_CONEXION_BD]  FE-4"):
        s.m(registro, rv, "getMensaje", "", "String")
        s.m(registro, mensajes, "errorBaseDatos", "this, r.getMensaje()")
    s.m(registro, rv, "isValido", "", "boolean")
    with s.frag("break", "[!r.isValido()]  FE-1 / FE-2", "DA-ACC-004: ¿Intentos fallidos < 3?"):
        s.m(registro, rv, "getCodigo", "", "CodigoResultadoValidacion")
        s.m(registro, rv, "getMensaje", "", "String")
        s.m(registro, mensajes, "error", 'this, "Error en los datos · " + r.getCodigo().getEtiqueta(), r.getMensaje()')
        s.m(registro, ctrl, "registroCerrado", "", "boolean")
        s.m(ctrl, en_curso, "cerrado", "", "boolean")
        s.r(ctrl, registro, "boolean")
        with s.frag("opt", "[servicio.registroCerrado()]  FE-2", "Tres rechazos: se cierra el registro."):
            s.m(registro, panel_acceso, "mostrar", "PanelAcceso.INICIO")
    # ACC-006
    s.m(registro, panel_acceso, "servicios", "", "ServiciosPresentacion")
    s.m(panel_acceso, ventana, "servicios", "", "ServiciosPresentacion")
    s.r(ventana, panel_acceso, "servicios: ServiciosPresentacion")
    s.r(panel_acceso, registro, "servicios: ServiciosPresentacion")
    s.m(registro, servicios, "verificacionCorreo", "datos.correo", "PuertoVerificacionCorreo")
    s.c(servicios, vctrl, "VerificacionCorreoControlador", "enviarCodigo, verificarCodigo, bandeja, destino")
    s.c(vctrl, verificacion, "VerificacionEnCurso.para", "correo")
    s.c(verificacion, cuenta_v, "Usuario", 'null, ""')
    s.m(servicios, vctrl, "verificacion", "", "VerificacionEnCurso")
    s.m(servicios, verificaciones, "registrar", "controlador.verificacion()")
    s.m(verificaciones, verificacion, "correo", "", "String")
    s.r(servicios, registro, "PuertoVerificacionCorreo")
    s.nota("servicios.verificacionCorreo(correo) ejecuta la lambda destino -> { … } de App.componerServicios: "
           "ejemplifica el controlador y registra su verificación en verificaciones.")
    s.ref(acc_006, [dialogo, vctrl], registro, "verificar",
          "this, datos.correo, acceso.servicios().verificacionCorreo(datos.correo)", "boolean", "verificado: boolean",
          "«include» ACC-006 Realizar Autenticacion en Dos Pasos: VerificacionCorreoDialog.verificar(…).")
    with s.frag("break", "[!VerificacionCorreoDialog.verificar(…)]  FE-3", "DA-ACC-004: «¿Correo verificado?» = No."):
        s.m(registro, mensajes, "advertencia", 'this, "Correo no verificado", "No se creó el perfil porque el correo '
                                               'electrónico no fue verificado."')
        s.m(registro, panel_acceso, "mostrar", "PanelAcceso.INICIO")
    # crearCliente
    with s.frag("try", "[try]", "CrearPerfilPanel.confirmar(): try { servicio.crearCliente(datos); … } catch "
                                "(ExcepcionBaseDatos ex) { … } catch (ExcepcionNegocio ex) { … }"):
        s.m(registro, ctrl, "crearCliente", "datos", "Cliente")
        s.m(ctrl, mapper, "aSolicitud", "datos, Rol.CLIENTE, null", "SolicitudValidacion")
        diagrama_mapper(s, L)
        s.r(mapper, ctrl, "solicitud: SolicitudValidacion")
        solicitud = s.existente(L["map_solicitud"])
        d_servicio = s.existente(L["map_datos"])
        s.m(ctrl, verificaciones, "ultimaPara", "datos.correo", "Optional<VerificacionEnCurso>")
        s.r(verificaciones, ctrl, "Optional<VerificacionEnCurso>")
        s.m(ctrl, crear, "ejecutar", "solicitud, verificaciones.ultimaPara(datos.correo).orElse(null)",
            "ResultadoCrearPerfil")
        s.m(crear, solicitud, "tipo", "", "TipoPerfil")
        with s.frag("break", "[solicitud.tipo() != TipoPerfil.CLIENTE]"):
            s.throw(crear, ctrl, "IllegalArgumentException")
        s.m(crear, crear, "correoVerificado", "solicitud, verificacion", "boolean")
        with s.frag("opt", "[verificacion != null]"):
            s.m(crear, verificacion, "correoVerificado", "", "boolean")
            s.m(verificacion, cuenta_v, "estadoCuenta", "", "EstadoCuenta")
            s.m(crear, verificacion, "correo", "", "String")
            s.m(crear, solicitud, "datos", "", "DatosPerfil")
        with s.frag("break", "[!correoVerificado(solicitud, verificacion)]  FE-3"):
            s.c(crear, resultado, "ResultadoCrearPerfil", "CodigoCrearPerfil.CORREO_NO_VERIFICADO, MENSAJE_NO_VERIFICADO")
        with s.frag("try", "[try]", "CrearPerfilCliente.ejecutar(): try { return guardar(solicitud); } catch "
                                    "(ErrorAccesoDatos | CatalogoIncompleto e) { … }"):
            s.m(crear, crear, "guardar", "solicitud", "ResultadoCrearPerfil")
            s.ref(acc_005, [validar, r], crear, "ejecutar", "solicitud", "ResultadoValidacion",
                  "validacion: ResultadoValidacion", "«include» ACC-005 Validar Datos (otra vez, antes de guardar).")
            s.m(crear, r, "codigo", "", "CodigoResultadoValidacion")
            with s.frag("break", "[validacion.codigo() == ERROR_CONEXION_BD]  FE-4"):
                s.m(crear, r, "mensaje", "", "String")
                s.c(crear, resultado, "ResultadoCrearPerfil", "CodigoCrearPerfil.ERROR_CONEXION_BD, validacion.mensaje()",
                    otra_rama=True)
            s.m(crear, r, "valido", "", "boolean")
            with s.frag("break", "[!validacion.valido()]  FE-1"):
                s.m(crear, r, "mensaje", "", "String")
                s.c(crear, resultado, "ResultadoCrearPerfil", "CodigoCrearPerfil.DATOS_NO_VALIDOS, validacion.mensaje()",
                    otra_rama=True)
            s.m(crear, ensamblador, "ensamblar", "solicitud", "Candidata")
            diagrama_ensamblar(s, L, ensamblador, solicitud, d_servicio)
            candidata = s.existente(L["ens_candidata"])
            cliente = s.existente(L["ens_cliente"])
            cuenta = s.existente(L["ens_cuenta"])
            s.r(ensamblador, crear, "candidata: Candidata")
            s.m(crear, candidata, "persona", "", "Persona")
            s.r(candidata, crear, "cliente: Persona")
            s.m(crear, lector, "texto", "parametros, ParametroSistema.ROL_CLIENTE", "String")
            s.m(lector, parametros, "buscarPorCodigo", "codigo", "Optional<ParametroSistema>")
            s.r(parametros, lector, "Optional<ParametroSistema>")
            with s.frag("alt", "[Optional vacío]"):
                s.c(lector, e, "CatalogoIncompleto", '"Falta el parámetro " + codigo + "."')
                s.throw(lector, crear, "CatalogoIncompleto")
                s.operando("[else]")
                s.m(lector, parametro, "valor", "", "String")
                s.r(parametro, lector, "String")
            s.r(lector, crear, "rolCliente: String")
            s.m(crear, roles, "buscarPorCodigo", "LectorParametros.texto(parametros, ParametroSistema.ROL_CLIENTE)",
                "Optional<Rol>")
            s.r(roles, crear, "Optional<Rol>")
            with s.frag("break", "[rol vacío: orElseThrow]"):
                s.c(crear, e, "CatalogoIncompleto", '"No existe el rol de cliente."', otra_rama=True)
                s.throw(crear, crear, "CatalogoIncompleto")
            s.m(crear, cliente, "cuenta", "", "Usuario")
            s.r(cliente, crear, "cuenta: Usuario")
            s.m(crear, solicitud, "datos", "", "DatosPerfil")
            s.m(crear, sal, "generar", "", "String")
            s.r(sal, crear, "sal: String")
            s.m(crear, cuenta, "cambiarCredencial", "solicitud.datos().credencial, generadorSal.generar()")
            s.m(crear, cuenta, "asignarRol", "rolCliente")
            s.m(crear, cuenta, "activar")
            s.m(crear, personas, "guardar", "cliente")
            s.nota("personas.guardar(cliente) escribe primero en PostgreSQL y después copia la persona en la memoria de "
                   "la GUI (PersonasConEspejoGui).")
            s.m(crear, cuenta, "nombreUsuario", "", "String")
            s.c(crear, resultado, "ResultadoCrearPerfil", "CodigoCrearPerfil.PERFIL_CREADO, "
                                                          "MENSAJE_CREADO.formatted(cuenta.nombreUsuario())",
                otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-4")
            s.m(crear, e, "getMessage", "", "String")
            s.c(crear, resultado, "ResultadoCrearPerfil", "CodigoCrearPerfil.ERROR_CONEXION_BD, e.getMessage()",
                otra_rama=True)
        s.r(crear, ctrl, "r: ResultadoCrearPerfil")
        s.m(ctrl, resultado, "codigo", "", "CodigoCrearPerfil")
        with s.frag("alt", "[r.codigo() == CodigoCrearPerfil.ERROR_CONEXION_BD]"):
            s.m(ctrl, resultado, "mensaje", "", "String")
            s.c(ctrl, ex_bd, "ExcepcionBaseDatos", "r.mensaje()")
            s.throw(ctrl, registro, "ExcepcionBaseDatos")
            s.operando("[!r.exitoso()]")
            s.m(ctrl, resultado, "exitoso", "", "boolean")
            s.m(ctrl, resultado, "mensaje", "", "String")
            s.c(ctrl, ex_neg, "ExcepcionNegocio", "r.mensaje()")
            s.throw(ctrl, registro, "ExcepcionNegocio")
            s.operando("[else]  FP")
            s.m(ctrl, almacen, "buscarUsuario", "nombre", "Optional<Usuario>")
            s.r(almacen, ctrl, "Optional<Usuario>")
            s.m(ctrl, u_gui, "getPersona", "", "Persona")
            s.r(ctrl, registro, "Cliente")
        s.m(registro, mensajes, "exito", 'this, "Registro exitoso", "Su perfil fue creado. Ya puede iniciar sesión con '
                                         'el usuario \\"" + datos.nombreUsuario + "\\"."')
        s.m(registro, panel_acceso, "mostrar", "PanelAcceso.INICIO")
        s.operando("[catch (ExcepcionBaseDatos ex)]  FE-4")
        s.m(registro, ex_bd, "getMessage", "", "String")
        s.m(registro, mensajes, "errorBaseDatos", "this, ex.getMessage()")
        s.operando("[catch (ExcepcionNegocio ex)]")
        s.m(registro, ex_neg, "getMessage", "", "String")
        s.m(registro, mensajes, "error", 'this, "No se creó el perfil", ex.getMessage()')
