"""DS-ACC-003 Recuperar Contraseña, tomado literalmente del código (un solo diagrama UML 2.x).

Fuentes: InicioAccesoPanel (botón «¿Olvidó su contraseña? Recuperarla»), PanelAcceso.mostrar,
RecuperarContrasenaPanel (alMostrar, enviar, el botón «Abrir enlace de recuperación», guardar, irPaso),
RecuperarContrasenaControlador (solicitarRecuperacion, correoDeToken, cambiarContrasena, lanzarSiFalla),
SolicitarRecuperacion (ejecutar, enviarEnlace, puedeRecuperar), RestablecerCredencial (ejecutar, actualizar),
LectorParametros, Usuario, Persona y TokenSeguridad del dominio, BandejaCorreoSimulada y la lambda bandeja de
App.componerServicios.

Los objetos de App.componerServicios (interactores, Repository, reloj, generadores, bandeja) y los widgets de
RecuperarContrasenaPanel se ejemplifican en DS-ACC-001 «Iniciar aplicación»: aquí son los mismos elementos de EA.
"""
from __future__ import annotations

from ds_acc_002 import leer_entero

NOTA_REPOSITORIO = ("Lo devuelve {repo}; no tiene «create» en este diagrama porque lo ejemplifica el Repository al "
                    "reconstruir la cuenta.")


def construir(gen, paquete, Secuencia, principal) -> dict:
    L = dict(gen.lifelines_acc_001)
    diagrama_principal(principal, L)
    return {principal.nombre: principal}


def lanzar_si_falla(s, ctrl, r, ex_bd, ex_red, ex_neg, panel, destino_red):
    """RecuperarContrasenaControlador.lanzarSiFalla(r): if (r.exitoso()) return; y un if por código."""
    s.m(ctrl, ctrl, "lanzarSiFalla", "r")
    s.m(ctrl, r, "exitoso", "", "boolean")
    s.r(r, ctrl, "boolean")
    with s.frag("opt", "[!r.exitoso()]", "if (r.exitoso()) { return; }"):
        s.m(ctrl, r, "codigo", "", "CodigoRecuperacion")
        s.r(r, ctrl, "CodigoRecuperacion")
        s.m(ctrl, r, "mensaje", "", "String")
        s.r(r, ctrl, "mensaje: String")
        with s.frag("alt", "[r.codigo() == CodigoRecuperacion.ERROR_CONEXION_BD]  FE-3"):
            s.c(ctrl, ex_bd, "ExcepcionBaseDatos", "r.mensaje()")
            s.throw(ctrl, panel, "ExcepcionBaseDatos")
            s.operando("[r.codigo() == CodigoRecuperacion.ERROR_RED]  FE-2")
            s.c(ctrl, ex_red, "ExcepcionRed", "r.mensaje()")
            s.throw(ctrl, destino_red, "ExcepcionRed")
            s.operando("[else]")
            s.c(ctrl, ex_neg, "ExcepcionNegocio", "r.mensaje()")
            s.throw(ctrl, panel, "ExcepcionNegocio")


def diagrama_principal(s, L):
    usuario = s.existente(L["actor"])
    b_recuperar = s.existente(L["inicio_recuperar"])
    panel_acceso = s.existente(L["panelAcceso"])
    panel = s.existente(L["recuperar"])
    contenedor = s.existente(L["recuperar_contenedor"])
    cuenta_campo = s.existente(L["recuperar_cuenta"])
    nueva_campo = s.existente(L["recuperar_nueva"])
    confirmar_campo = s.existente(L["recuperar_confirmar"])
    botones = L["recuperar_botones"]  # Cancelar, Enviar, Cancelar, Abrir enlace…, Cancelar, Guardar
    b_enviar = s.existente(botones[1])
    b_abrir = s.existente(botones[3])
    b_guardar = s.existente(botones[5])
    mensajes = s.existente(L["mensajes"])
    ctrl = s.existente(L["recuperar_servicio"])
    solicitar = s.existente(L["solicitarRecuperacion"])
    usuarios = s.existente(L["usuarios"])
    cuenta = s.nueva("cuenta", "dominio:Usuario", NOTA_REPOSITORIO.format(
        repo="usuarios.buscarPorNombreUsuario(buscado) o usuarios.buscarPorCorreo(buscado) (Optional<Usuario> "
             "encontrada; cuenta = encontrada.get())"))
    personas = s.existente(L["personas"])
    persona = s.nueva("", "dominio:Persona", "Lo devuelve personas.buscarPorCuenta(cuenta) (Optional<Persona>); lo "
                                             "ejemplifica el Repository.")
    reloj = s.existente(L["reloj"])
    lector = s.existente(L["lector"])
    parametros = s.existente(L["parametros"])
    parametro = s.nueva("", "ParametroSistema", "Lo devuelve parametros.buscarPorCodigo (Hibernate lee "
                                                "ParametroSistemaJpa y MapeadorJpa.parametro crea el objeto del dominio).")
    e = s.nueva("e", "CatalogoIncompleto", "Se lanza en una sola de sus ramas (cada «create» está en una rama "
                                           "excluyente); SolicitarRecuperacion.ejecutar la atrapa como e.")
    generador = s.existente(L["generadorEnlace"])
    token_clase = s.nueva("", "TokenSeguridad", "Clase TokenSeguridad: método estático hashDe.")
    token = s.nueva("token", "TokenSeguridad", "Enlace de recuperación de la cuenta: lo ejemplifica cuenta.emitirToken, "
                                               "o es el vigente que devuelve buscarTokenVigente (se le asigna el código "
                                               "nuevo).")
    correo = s.existente(L["correo"])
    error_red = s.nueva("", "ErrorRed", "Excepción de la Capa de Servicios (puerto INotificador); "
                                        "SolicitarRecuperacion.ejecutar la atrapa como e.")
    simulado = s.nueva("", "CorreoSimulado", "Correo que guarda la bandeja simulada.")
    r = s.nueva("r", "ResultadoRecuperacion", "Record que devuelve SolicitarRecuperacion.ejecutar(); cada «create» "
                                              "está en una rama excluyente.")
    ex_bd = s.nueva("ex", "ExcepcionBaseDatos", "La lanza RecuperarContrasenaControlador; enviar() la atrapa como ex.")
    ex_red = s.nueva("ex", "ExcepcionRed", "La lanza RecuperarContrasenaControlador; enviar() la atrapa como ex.")
    ex_neg = s.nueva("ex", "ExcepcionNegocio", "La lanza RecuperarContrasenaControlador; enviar() la atrapa como ex.")
    bandeja = s.existente(L["bandeja"])
    enviado = s.nueva("", "CorreoEnviado", "NotificadorCorreo.CorreoEnviado que arma la lambda bandeja.")
    restablecer = s.existente(L["restablecerCredencial"])
    usuario_clase = s.nueva("", "dominio:Usuario", "Clase Usuario: método estático esCredencialSegura.")
    cuenta2 = s.nueva("cuenta", "dominio:Usuario", NOTA_REPOSITORIO.format(
        repo="usuarios.buscarPorNombreUsuario(nombreUsuario) en RestablecerCredencial.actualizar (Optional<Usuario> "
             "encontrada; cuenta = encontrada.get()); es otro objeto, distinto del de SolicitarRecuperacion, con sus "
             "tokens leídos de la base"))
    t = s.nueva("t", "TokenSeguridad", "Enlace vigente de la cuenta (Optional<TokenSeguridad> enlace; lo ejemplifica "
                                       "el Repository al reconstruir la cuenta).")
    generador_sal = s.existente(L["generadorSalRestablecer"])
    r2 = s.nueva("r", "ResultadoRecuperacion", "Record que devuelve RestablecerCredencial.ejecutar(); cada «create» "
                                               "está en una rama excluyente.")
    ex_bd2 = s.nueva("ex", "ExcepcionBaseDatos", "La lanza cambiarContrasena; guardar() la atrapa como ex.")
    ex_red2 = s.nueva("e", "ExcepcionRed", "La lanza lanzarSiFalla y la atrapa el mismo cambiarContrasena como e.")
    ex_neg2 = s.nueva("ex", "ExcepcionNegocio", "La lanza cambiarContrasena (lanzarSiFalla o su catch); guardar() la "
                                                "atrapa como ex. Cada «create» está en una rama excluyente.")

    s.nota("ACC-003 extiende ACC-001: el actor parte de la pantalla de opciones de acceso (InicioAccesoPanel). El botón "
           "«¿Olvidó su contraseña?» de IniciarSesionPanel hace lo mismo (acceso.mostrar(PanelAcceso.RECUPERAR)). Los "
           "botones «Cancelar» de cada paso vuelven a PanelAcceso.INICIO y no se dibujan. Se omiten los cambios de "
           "color de los indicadores de paso en irPaso (solo JLabel).")
    # ---------------------------------------------------------------- 2-3 Seleccionar «Recuperar» / mostrar formulario
    s.m(usuario, b_recuperar, "clic en «¿Olvidó su contraseña? Recuperarla»")
    s.m(b_recuperar, panel_acceso, "mostrar", "PanelAcceso.RECUPERAR")
    s.m(panel_acceso, panel, "alMostrar")
    s.m(panel, cuenta_campo, "setText", '""')
    s.m(panel, panel, "irPaso", "PASO_SOLICITAR, 0")
    s.m(panel, panel, "pasos.show", "contenedor, paso")
    s.m(panel_acceso, panel_acceso, "tarjetas.show", "contenido, tarjeta")

    # ---------------------------------------------------------------- 4 Ingresar correo o usuario y «Enviar»
    s.nota("Enter en el campo cuenta hace lo mismo que el clic en «Enviar» (cuenta.addActionListener(e -> enviar())).")
    s.m(usuario, cuenta_campo, "escribe el correo o usuario registrado")
    s.m(usuario, b_enviar, "clic en «Enviar»")
    s.m(b_enviar, panel, "enviar")
    s.m(panel, cuenta_campo, "valor", "", "String")
    s.r(cuenta_campo, panel, "valor: String")
    with s.frag("break", "[cuenta.valor().isEmpty()]", "Falta el correo o usuario: no se llama a la Capa de Servicios."):
        s.m(panel, cuenta_campo, "marcarError", "true")
        s.m(panel, mensajes, "error", 'this, "Datos incompletos", "Ingrese el correo o usuario registrado."')
    with s.frag("try", "[try]", "RecuperarContrasenaPanel.enviar(): try { token = servicio.solicitarRecuperacion(…); "
                                "correoEnlace.setText(…); irPaso(PASO_ENLACE, 1); } catch (ExcepcionNegocio ex) { … } "
                                "catch (ExcepcionBaseDatos ex) { … } catch (ExcepcionRed ex) { … }"):
        s.m(panel, cuenta_campo, "valor", "", "String")
        s.m(panel, ctrl, "solicitarRecuperacion", "cuenta.valor()", "String")
        s.m(ctrl, solicitar, "ejecutar", "correoOUsuario", "ResultadoRecuperacion")
        with s.frag("try", "[try]", "SolicitarRecuperacion.ejecutar(): try { return enviarEnlace(buscado); } catch "
                                    "(ErrorRed e) { … } catch (ErrorAccesoDatos | CatalogoIncompleto e) { … }. "
                                    "ErrorAccesoDatos la puede lanzar cualquier Repository cuando falla la base de datos."):
            s.m(solicitar, solicitar, "enviarEnlace", 'correoOUsuario == null ? "" : correoOUsuario.trim()',
                "ResultadoRecuperacion")
            # 5 Buscar cuenta asociada
            s.m(solicitar, usuarios, "buscarPorNombreUsuario", "buscado", "Optional<Usuario>")
            s.r(usuarios, solicitar, "Optional<Usuario>")
            with s.frag("opt", "[Optional vacío]", ".or(() -> usuarios.buscarPorCorreo(buscado))"):
                s.m(solicitar, usuarios, "buscarPorCorreo", "buscado", "Optional<Usuario>")
                s.r(usuarios, solicitar, "Optional<Usuario>")
            with s.frag("opt", "[cuenta presente]", ".filter(SolicitarRecuperacion::puedeRecuperar): habilitada o "
                                                    "BLOQUEADA (R1 = a)."):
                s.m(solicitar, solicitar, "puedeRecuperar", "cuenta", "boolean")
                s.m(solicitar, cuenta, "estaHabilitado", "", "boolean")
                s.r(cuenta, solicitar, "boolean")
                with s.frag("opt", "[!cuenta.estaHabilitado()]"):
                    s.m(solicitar, cuenta, "estadoCuenta", "", "EstadoCuenta")
                    s.r(cuenta, solicitar, "EstadoCuenta")
                s.r(solicitar, solicitar, "boolean")
            with s.frag("opt", "[encontrada presente]", "encontrada.flatMap(personas::buscarPorCuenta).map(Persona::correo)"):
                s.m(solicitar, personas, "buscarPorCuenta", "cuenta", "Optional<Persona>")
                s.r(personas, solicitar, "Optional<Persona>")
                with s.frag("opt", "[persona presente]"):
                    s.m(solicitar, persona, "correo", "", "String")
                    s.r(persona, solicitar, "String")
            # 6 ¿Cuenta encontrada? [No] → 7
            with s.frag("break", "[correo.isEmpty()]  FE-1", "DA-ACC-003: ¿Cuenta encontrada? = No."):
                s.c(solicitar, r, "ResultadoRecuperacion.de", "CodigoRecuperacion.CUENTA_NO_ENCONTRADA, "
                                                              "MENSAJE_NO_ENCONTRADA.formatted(buscado)")
            # 8 Generar enlace de recuperación
            s.m(solicitar, reloj, "ahora", "", "LocalDateTime")
            s.r(reloj, solicitar, "ahora: LocalDateTime")
            leer_entero(s, solicitar, lector, parametros, parametro, e, "ParametroSistema.VIGENCIA_TOKEN_MINUTOS", False)
            s.m(solicitar, generador, "generar", "", "String")
            s.r(generador, solicitar, "codigo: String")
            s.m(solicitar, token_clase, "hashDe", "codigo", "String")
            s.r(token_clase, solicitar, "String")
            s.m(solicitar, cuenta, "emitirToken", "TipoToken.RECUPERACION_CREDENCIAL, TokenSeguridad.hashDe(codigo), "
                                                  "ahora, vigencia", "TokenSeguridad")
            s.m(cuenta, cuenta, "removerTokensVencidos", "emision")
            s.m(cuenta, cuenta, "buscarTokenVigente", "tipo, emision", "Optional<TokenSeguridad>")
            with s.frag("alt", "[vigente.isPresent()]", "Si ya había un enlace vigente, recibe el código nuevo: el "
                                                         "anterior deja de valer."):
                s.m(cuenta, token, "renovarCodigo", "codigoHash, emision, vigenciaMinutos")
                s.operando("[else]")
                s.c(cuenta, token, "TokenSeguridad", "null, tipo, codigoHash, emision, vigenciaMinutos")
            s.r(cuenta, solicitar, "TokenSeguridad")
            s.m(solicitar, usuarios, "guardar", "cuenta")
            # 10 Enviar enlace al correo registrado
            s.m(solicitar, correo, "enviarEnlaceRecuperacion", "correo.get(), ENLACE + codigo")
            with s.frag("break", '[Boolean.getBoolean("chibchaweb.simularErrorRed")]', "Error de red simulado."):
                s.c(correo, error_red, "ErrorRed", "MENSAJE_SIN_RED")
                s.throw(correo, solicitar, "ErrorRed")
            s.c(correo, simulado, "CorreoSimulado", 'correo, ASUNTO_RECUPERACION, "Abra el enlace " + enlace + " para '
                                                    'definir una nueva contraseña."')
            s.m(solicitar, cuenta, "nombreUsuario", "", "String")
            s.r(cuenta, solicitar, "String")
            s.c(solicitar, r, "ResultadoRecuperacion", 'CodigoRecuperacion.ENLACE_ENVIADO, "", cuenta.nombreUsuario(), '
                                                       "correo.get()", otra_rama=True)
            s.operando("[catch (ErrorRed e)]  FE-2")
            s.c(solicitar, r, "ResultadoRecuperacion.de", "CodigoRecuperacion.ERROR_RED, e.getMessage()", otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos | CatalogoIncompleto e)]  FE-3")
            s.c(solicitar, r, "ResultadoRecuperacion.de", "CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage()",
                otra_rama=True)
        s.r(solicitar, ctrl, "r: ResultadoRecuperacion")
        lanzar_si_falla(s, ctrl, r, ex_bd, ex_red, ex_neg, panel, panel)
        s.m(ctrl, r, "nombreUsuario", "", "String")
        s.r(r, ctrl, "nombreUsuario: String")
        s.m(ctrl, r, "correo", "", "String")
        s.r(r, ctrl, "correo: String")
        s.m(ctrl, bandeja, "ultimoPara", "correo", "CorreoEnviado")
        s.m(bandeja, correo, "ultimoPara", "destinatario", "Optional<CorreoSimulado>")
        s.r(correo, bandeja, "Optional<CorreoSimulado>")
        with s.frag("alt", "[correo presente]"):
            s.m(bandeja, simulado, "destinatario", "", "String")
            s.m(bandeja, simulado, "asunto", "", "String")
            s.m(bandeja, simulado, "cuerpo", "", "String")
            s.c(bandeja, enviado, "CorreoEnviado", "c.destinatario(), c.asunto(), c.cuerpo()")
            s.operando("[else]")
            s.throw(bandeja, ctrl, "IllegalStateException")
        s.r(bandeja, ctrl, "c: CorreoEnviado")
        with s.frag("break", "[cuerpo.indexOf(SolicitarRecuperacion.ENLACE) < 0]",
                    "El correo no trae el enlace: excepción no atrapada (RuntimeException)."):
            s.throw(ctrl, panel, "IllegalStateException")
        s.r(ctrl, panel, "token: String")
        s.m(panel, ctrl, "correoDeToken", "token", "String")
        s.r(ctrl, panel, "correo: String")
        s.m(panel, panel, "correoEnlace.setText", '"<html>…Para: " + servicio.correoDeToken(token) + … + token + '
                                                  '"</html>"')
        s.m(panel, panel, "irPaso", "PASO_ENLACE, 1")
        s.m(panel, panel, "pasos.show", "contenedor, paso")
        s.operando("[catch (ExcepcionNegocio ex)]  FE-1")
        s.m(panel, ex_neg, "getMessage", "", "String")
        s.m(panel, mensajes, "error", 'this, "Cuenta no encontrada", ex.getMessage()')
        s.operando("[catch (ExcepcionBaseDatos ex)]  FE-3")
        s.m(panel, ex_bd, "getMessage", "", "String")
        s.m(panel, mensajes, "errorBaseDatos", "this, ex.getMessage()")
        s.operando("[catch (ExcepcionRed ex)]  FE-2")
        s.m(panel, ex_red, "getMessage", "", "String")
        s.m(panel, mensajes, "errorRed", "this, ex.getMessage()")

    # ---------------------------------------------------------------- 12-14 Abrir el enlace recibido
    s.nota("DA-ACC-003 «Abrir el enlace recibido»: en la demostración el enlace se abre con el botón de la bandeja "
           "simulada. Su lambda (e -> { nueva.setText(\"\"); confirmar.setText(\"\"); irPaso(PASO_NUEVA, 2); }) se "
           "dibuja desde el botón, como las demás lambdas de los botones.")
    s.m(usuario, b_abrir, "clic en «Abrir enlace de recuperación»")
    s.m(b_abrir, nueva_campo, "setText", '""')
    s.m(b_abrir, confirmar_campo, "setText", '""')
    s.m(b_abrir, panel, "irPaso", "PASO_NUEVA, 2")
    s.m(panel, panel, "pasos.show", "contenedor, paso")

    # ---------------------------------------------------------------- 16-18 Nueva contraseña y «Guardar»
    s.m(usuario, nueva_campo, "escribe la nueva contraseña")
    s.m(usuario, confirmar_campo, "confirma la nueva contraseña")
    s.m(usuario, b_guardar, "clic en «Guardar»")
    s.m(b_guardar, panel, "guardar")
    with s.frag("try", "[try]", "RecuperarContrasenaPanel.guardar(): try { servicio.cambiarContrasena(token, "
                                "nueva.getPassword(), confirmar.getPassword()); Mensajes.exito(…); "
                                "acceso.mostrar(PanelAcceso.INICIO); } catch (ExcepcionNegocio ex) { … } catch "
                                "(ExcepcionBaseDatos ex) { … }"):
        s.m(panel, nueva_campo, "getPassword", "", "char[]")
        s.r(nueva_campo, panel, "char[]")
        s.m(panel, confirmar_campo, "getPassword", "", "char[]")
        s.r(confirmar_campo, panel, "char[]")
        s.m(panel, ctrl, "cambiarContrasena", "token, nueva.getPassword(), confirmar.getPassword()")
        s.m(ctrl, restablecer, "ejecutar", "nombreUsuario, token, new String(nueva), new String(confirmacion)",
            "ResultadoRecuperacion")
        with s.frag("break", "[!Objects.equals(nueva, confirmacion)]  FE-5", "R1 = a: la confirmación debe coincidir."):
            s.c(restablecer, r2, "ResultadoRecuperacion.de", "CodigoRecuperacion.DATOS_NO_VALIDOS, MENSAJE_CONFIRMACION")
        s.m(restablecer, usuario_clase, "esCredencialSegura", "nueva", "boolean")
        s.r(usuario_clase, restablecer, "boolean")
        with s.frag("break", "[!Usuario.esCredencialSegura(nueva)]  FE-5", "R1 = a: misma regla de clave segura que "
                                                                            "ACC-005."):
            s.c(restablecer, r2, "ResultadoRecuperacion.de", "CodigoRecuperacion.DATOS_NO_VALIDOS, Usuario.MENSAJE_CLAVE",
                otra_rama=True)
        with s.frag("try", "[try]", "RestablecerCredencial.ejecutar(): try { return actualizar(…); } catch "
                                    "(ErrorAccesoDatos e) { … }"):
            s.m(restablecer, restablecer, "actualizar", "nombreUsuario, codigo, nueva", "ResultadoRecuperacion")
            s.m(restablecer, usuarios, "buscarPorNombreUsuario", 'Objects.requireNonNullElse(nombreUsuario, "")',
                "Optional<Usuario>")
            s.r(usuarios, restablecer, "encontrada: Optional<Usuario>")
            with s.frag("opt", "[encontrada presente]", ".flatMap(c -> c.buscarTokenVigente(TipoToken."
                                                         "RECUPERACION_CREDENCIAL, reloj.ahora())).filter(t -> "
                                                         "t.coincide(codigo))"):
                s.m(restablecer, reloj, "ahora", "", "LocalDateTime")
                s.r(reloj, restablecer, "LocalDateTime")
                s.m(restablecer, cuenta2, "buscarTokenVigente", "TipoToken.RECUPERACION_CREDENCIAL, reloj.ahora()",
                    "Optional<TokenSeguridad>")
                s.r(cuenta2, restablecer, "Optional<TokenSeguridad>")
                with s.frag("opt", "[token vigente presente]"):
                    s.m(restablecer, t, "coincide", "codigo", "boolean")
                    s.r(t, restablecer, "boolean")
            with s.frag("break", "[enlace.isEmpty()]  FE-4", "Enlace inexistente, vencido o ya usado."):
                s.c(restablecer, r2, "ResultadoRecuperacion.de", "CodigoRecuperacion.ENLACE_NO_VALIDO, MENSAJE_ENLACE",
                    otra_rama=True)
            # 19 Actualizar contraseña en el almacén Usuario
            s.m(restablecer, generador_sal, "generar", "", "String")
            s.r(generador_sal, restablecer, "sal: String")
            s.m(restablecer, cuenta2, "cambiarCredencial", "nueva, generadorSal.generar()")
            s.m(restablecer, t, "marcarUsado")
            s.m(restablecer, cuenta2, "reiniciarIntentos")
            s.m(restablecer, cuenta2, "estadoCuenta", "", "EstadoCuenta")
            s.r(cuenta2, restablecer, "EstadoCuenta")
            with s.frag("opt", "[cuenta.estadoCuenta() == EstadoCuenta.BLOQUEADA]  FA-1",
                        "R1 = a: la cuenta bloqueada por ACC-002 queda activa."):
                s.m(restablecer, cuenta2, "activar")
            s.m(restablecer, usuarios, "guardar", "cuenta")
            s.m(restablecer, cuenta2, "nombreUsuario", "", "String")
            s.r(cuenta2, restablecer, "String")
            s.c(restablecer, r2, "ResultadoRecuperacion", 'CodigoRecuperacion.CLAVE_ACTUALIZADA, "", '
                                                          'cuenta.nombreUsuario(), ""', otra_rama=True)
            s.operando("[catch (ErrorAccesoDatos e)]  FE-3")
            s.c(restablecer, r2, "ResultadoRecuperacion.de", "CodigoRecuperacion.ERROR_CONEXION_BD, e.getMessage()",
                otra_rama=True)
        s.r(restablecer, ctrl, "r: ResultadoRecuperacion")
        with s.frag("try", "[try]", "RecuperarContrasenaControlador.cambiarContrasena(): try { lanzarSiFalla(r); } "
                                    "catch (ExcepcionRed e) { throw new ExcepcionNegocio(e.getMessage()); }"):
            lanzar_si_falla(s, ctrl, r2, ex_bd2, ex_red2, ex_neg2, panel, ctrl)
            s.operando("[catch (ExcepcionRed e)]")
            s.m(ctrl, ex_red2, "getMessage", "", "String")
            s.r(ex_red2, ctrl, "String")
            s.c(ctrl, ex_neg2, "ExcepcionNegocio", "e.getMessage()", otra_rama=True)
            s.throw(ctrl, panel, "ExcepcionNegocio")
        s.r(ctrl, panel, "void")
        # 20 Mensaje de cambio exitoso
        s.m(panel, mensajes, "exito", 'this, "Cambio exitoso", "Su contraseña fue actualizada. Ya puede iniciar '
                                      'sesión."')
        s.m(panel, panel_acceso, "mostrar", "PanelAcceso.INICIO")
        s.m(panel_acceso, panel_acceso, "tarjetas.show", "contenido, tarjeta")
        s.operando("[catch (ExcepcionNegocio ex)]  FE-4 / FE-5")
        s.m(panel, nueva_campo, "marcarError", "true")
        s.m(panel, confirmar_campo, "marcarError", "true")
        s.m(panel, ex_neg2, "getMessage", "", "String")
        s.m(panel, mensajes, "error", 'this, "Error en los datos", ex.getMessage()')
        s.operando("[catch (ExcepcionBaseDatos ex)]  FE-3")
        s.m(panel, ex_bd2, "getMessage", "", "String")
        s.m(panel, mensajes, "errorBaseDatos", "this, ex.getMessage()")
