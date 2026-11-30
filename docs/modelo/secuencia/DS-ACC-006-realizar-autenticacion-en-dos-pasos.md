<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-006 Realizar Autenticacion en Dos Pasos

- **ID estable:** `DS-ACC-006` · **ea_guid:** `{8E056A3C-EF2F-4952-B7D6-A80249556D03}`
- **Caso de uso:** CU-ACC-006 Realizar Autenticacion en Dos Pasos

Diagrama de secuencia de ACC-006 Realizar Autenticacion en Dos Pasos obtenido del codigo fuente (chibchaweb-gui).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | Usuario | Actor |  | Usuario | Instancia del actor Usuario que inicia ACC-006 Realizar Autenticacion en Dos Pasos. |
| 2 | crearPerfilPanel : CrearPerfilPanel | Sequence |  |  | CrearPerfilPanel (codigo fuente). Existe en memoria antes de que empiece la interaccion. |
| 3 | VerificacionCorreoDialog | Sequence | utility |  | VerificacionCorreoDialog (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 4 | Componentes | Sequence | utility |  | Componentes (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 5 | d : VerificacionCorreoDialog | Sequence |  |  | VerificacionCorreoDialog (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 4). Su ciclo de vida termina con dispose() (X). |
| 6 | servicio : ServicioVerificacionCorreo | Sequence |  |  | ServicioVerificacionCorreo (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 5). |
| 7 | Seguridad | Sequence | utility |  | Seguridad (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 8 | NotificadorCorreo | Sequence | utility |  | NotificadorCorreo (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |
| 9 | c : NotificadorCorreo.CorreoEnviado | Sequence |  |  | NotificadorCorreo.CorreoEnviado (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 25). |
| 10 | ex : ExcepcionRed | Sequence |  |  | ExcepcionRed (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 17). |
| 11 | ex : ExcepcionNegocio | Sequence |  |  | ExcepcionNegocio (codigo fuente). Se crea en tiempo de ejecucion (primer mensaje «create»: n.º 8). |
| 12 | Mensajes | Sequence | utility |  | Mensajes (codigo fuente). Clase con metodos estaticos (clase cargada en la JVM; no se instancia). |

## Fragmentos combinados

- **break** [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) — Fragmento combinado break con guarda(s) [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio).
- **break** [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) — Fragmento combinado break con guarda(s) [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed).
- **alt** [!enviado] | [else] — Fragmento combinado alt con guarda(s) [!enviado], [else].
- **loop** [mientras el diálogo modal esté visible] — Fragmento combinado loop con guarda(s) [mientras el diálogo modal esté visible].
- **alt** [el usuario pulsa «Verificar»] | [el usuario pulsa «Reenviar código»] | [el usuario pulsa «Cancelar»] — Fragmento combinado alt con guarda(s) [el usuario pulsa «Verificar»], [el usuario pulsa «Reenviar código»], [el usuario pulsa «Cancelar»].
- **break** [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) — Fragmento combinado break con guarda(s) [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio).
- **alt** [codigoVigente != null && codigoVigente.equals(codigo.trim())] verificado = true | [else] intentosFallidos++ — Fragmento combinado alt con guarda(s) [codigoVigente != null && codigoVigente.equals(codigo.trim())] verificado = true, [else] intentosFallidos++.
- **alt** [ok] verificado = true | [else] — Fragmento combinado alt con guarda(s) [ok] verificado = true, [else].
- **alt** [restantes <= 0] | [else] — Fragmento combinado alt con guarda(s) [restantes <= 0], [else].

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | crearPerfilPanel : CrearPerfilPanel | VerificacionCorreoDialog | verificar(padre: Component, correo: String) | Synchronous |  |
| 2 | VerificacionCorreoDialog | Componentes | ventanaDe(padre) | Synchronous |  |
| 3 | Componentes | VerificacionCorreoDialog | w: Window | retorno |  |
| 4 | VerificacionCorreoDialog | d : VerificacionCorreoDialog | «create» VerificacionCorreoDialog(w, correo) | Synchronous · new |  |
| 5 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | «create» ServicioVerificacionCorreo(correo) | Synchronous · new |  |
| 6 | VerificacionCorreoDialog | d : VerificacionCorreoDialog | enviar | Synchronous |  |
| 7 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | enviarCodigo | Synchronous |  |
| 8 | servicio : ServicioVerificacionCorreo | ex : ExcepcionNegocio | «create» ExcepcionNegocio("Se alcanzó el límite de 5 envíos del código.") | Synchronous · new | break [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) |
| 9 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | break [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) |
| 10 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage | Synchronous | break [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) |
| 11 | ex : ExcepcionNegocio | d : VerificacionCorreoDialog | mensaje: String | retorno | break [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) |
| 12 | d : VerificacionCorreoDialog | Mensajes | advertencia(this, "Límite de envíos alcanzado", ex.getMessage()) | Synchronous | break [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) |
| 13 | d : VerificacionCorreoDialog | VerificacionCorreoDialog | true | retorno | break [enviosRealizados >= MAX_ENVIOS (5)] catch (ExcepcionNegocio) |
| 14 | servicio : ServicioVerificacionCorreo | Seguridad | codigoNumerico(6) | Synchronous |  |
| 15 | Seguridad | servicio : ServicioVerificacionCorreo | codigoVigente: String | retorno |  |
| 16 | servicio : ServicioVerificacionCorreo | NotificadorCorreo | enviar(correo, "Código de verificación ChibchaWeb", cuerpo) | Synchronous |  |
| 17 | NotificadorCorreo | ex : ExcepcionRed | «create» ExcepcionRed("No fue posible contactar el servidor de correo.") | Synchronous · new | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 18 | NotificadorCorreo | servicio : ServicioVerificacionCorreo | throw ExcepcionRed | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 19 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | throw ExcepcionRed | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 20 | d : VerificacionCorreoDialog | ex : ExcepcionRed | getMessage | Synchronous | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 21 | ex : ExcepcionRed | d : VerificacionCorreoDialog | mensaje: String | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 22 | d : VerificacionCorreoDialog | Mensajes | errorRed(this, ex.getMessage()) | Synchronous | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 23 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose | Synchronous · delete | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 24 | d : VerificacionCorreoDialog | VerificacionCorreoDialog | false | retorno | break [Boolean.getBoolean("chibchaweb.simularErrorRed")] catch (ExcepcionRed) |
| 25 | NotificadorCorreo | c : NotificadorCorreo.CorreoEnviado | «create» CorreoEnviado(destinatario, asunto, cuerpo) | Synchronous · new |  |
| 26 | NotificadorCorreo | NotificadorCorreo | BANDEJA.add(c) | Synchronous |  |
| 27 | NotificadorCorreo | servicio : ServicioVerificacionCorreo | c: CorreoEnviado | retorno |  |
| 28 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | c: CorreoEnviado | retorno |  |
| 29 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado | Synchronous |  |
| 30 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | getIntentosRestantes | Synchronous |  |
| 31 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | restantes: int | retorno |  |
| 32 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | getEnviosRealizados | Synchronous |  |
| 33 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | envios: int | retorno |  |
| 34 | d : VerificacionCorreoDialog | VerificacionCorreoDialog | enviado: boolean | retorno |  |
| 35 | VerificacionCorreoDialog | crearPerfilPanel : CrearPerfilPanel | false | retorno | alt [!enviado] |
| 36 | VerificacionCorreoDialog | d : VerificacionCorreoDialog | pack | Synchronous | alt [else] |
| 37 | VerificacionCorreoDialog | d : VerificacionCorreoDialog | setLocationRelativeTo(w) | Synchronous | alt [else] |
| 38 | VerificacionCorreoDialog | d : VerificacionCorreoDialog | setVisible(true) | Synchronous | alt [else] |
| 39 | Usuario | d : VerificacionCorreoDialog | clic en «Verificar» | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] |
| 40 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | verificar | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] |
| 41 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | validar(codigo.valor()) | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] |
| 42 | servicio : ServicioVerificacionCorreo | ex : ExcepcionNegocio | «create» ExcepcionNegocio("Se agotaron los intentos de verificación.") | Synchronous · new | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › break [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) |
| 43 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | throw ExcepcionNegocio | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › break [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) |
| 44 | d : VerificacionCorreoDialog | ex : ExcepcionNegocio | getMessage | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › break [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) |
| 45 | ex : ExcepcionNegocio | d : VerificacionCorreoDialog | mensaje: String | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › break [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) |
| 46 | d : VerificacionCorreoDialog | Mensajes | error(this, "Código inválido", ex.getMessage()) | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › break [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) |
| 47 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose | Synchronous · delete | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › break [intentosFallidos >= MAX_INTENTOS (3)] catch (ExcepcionNegocio) |
| 48 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | ok = true | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [codigoVigente != null && codigoVigente.equals(codigo.trim())] verificado = true |
| 49 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | ok = false | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] intentosFallidos++ |
| 50 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose | Synchronous · delete | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [ok] verificado = true |
| 51 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | actualizarEstado | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 52 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | getIntentosRestantes | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 53 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | restantes: int | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 54 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | getEnviosRealizados | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 55 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | envios: int | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 56 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | getIntentosRestantes | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 57 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | restantes: int | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] |
| 58 | d : VerificacionCorreoDialog | Mensajes | error(this, "Código inválido", "Se agotaron los intentos…") | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] › alt [restantes <= 0] |
| 59 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose | Synchronous · delete | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] › alt [restantes <= 0] |
| 60 | d : VerificacionCorreoDialog | Mensajes | error(this, "Código inválido", "El código ingresado no es correcto.") | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Verificar»] › alt [else] › alt [else] |
| 61 | Usuario | d : VerificacionCorreoDialog | clic en «Reenviar código» | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Reenviar código»] |
| 62 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | enviar | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Reenviar código»] |
| 63 | d : VerificacionCorreoDialog | servicio : ServicioVerificacionCorreo | enviarCodigo | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Reenviar código»] |
| 64 | servicio : ServicioVerificacionCorreo | d : VerificacionCorreoDialog | c: CorreoEnviado (mismas ramas del primer envío) | retorno | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Reenviar código»] |
| 65 | Usuario | d : VerificacionCorreoDialog | clic en «Cancelar» | Synchronous | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Cancelar»] |
| 66 | d : VerificacionCorreoDialog | d : VerificacionCorreoDialog | dispose | Synchronous · delete | alt [else] › loop [mientras el diálogo modal esté visible] › alt [el usuario pulsa «Cancelar»] |
| 67 | VerificacionCorreoDialog | crearPerfilPanel : CrearPerfilPanel | verificado = d.verificado: boolean | retorno | alt [else] |
