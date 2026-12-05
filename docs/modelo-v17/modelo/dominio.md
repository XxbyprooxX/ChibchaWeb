<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# Modelo de dominio

Paquete raíz: **Modelo de Dominio** · 58 clasificadores · 89 relaciones.


## Paquete: Acceso y Seguridad

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Acceso y Seguridad_

### AlcancePermiso (Enumeration)

Alcance de una asignacion de permiso. SE MANTIENE: es cerrado por la logica de autorizacion (registro propio o cualquier registro) y el proxy de autorizacion ramifica sobre el.
Origen: Notas de condicion de CONS-001..004 y CLI

Literales: `PROPIO`, `TODOS`

### AsignacionPermiso («persistent»)

Clase asociacion entre Rol y Permiso. La relacion tiene datos propios: el alcance con el que el rol recibe el permiso. Ej.: el Administrador tiene CONS-002 con alcance TODOS y el Cliente tiene CONS-002 con alcance PROPIO.
Origen: Decision de diseno 2; notas de condicion de CONS-001..004 ('unicamente sus propios datos')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| alcance | String | Private | 1 |  | Alcance de la asignacion (PROPIO: solo registros de la persona en sesion; TODOS). Valores permitidos: los literales de l |
| permiso | Permiso | Private | 1 |  | v16: agregado desde el código (AsignacionPermiso.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| permiteAccesoTotal() | Boolean | Public | Indica si el alcance es TODOS. |

### EstadoCuenta (Enumeration)

Estados de una cuenta de Usuario. SE MANTIENE COMO ENUMERACION: conjunto cerrado por naturaleza tecnica (ciclo de vida de una credencial) y el codigo solo ramifica en una guarda (estaHabilitado). No se aplica State porque no hay varias operaciones cuyo comportamiento cambie por estado.
Origen: ACC-002, ACC-004, ACC-006

Literales: `PENDIENTE_VERIFICACION`, `ACTIVA`, `BLOQUEADA`, `INACTIVA`

### GrupoPermisos («persistent»)

Compuesto del Composite: agrupa permisos simples u otros grupos (p. ej. 'Gestionar Empleado' agrupa EMP-002, EMP-003 y EMP-004). Un permiso puede pertenecer a varios grupos (agregacion compartida). Participa en: Composite: Composite.
Origen: Decision de diseno 2; casos de uso 'Gestionar ...' (EMP-001, DIST-001, CLI-001, CONS-001, TCK-001, PAG-001, DOM-001, MIG-001)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| hijos | Permiso | Private | 1..* |  | Agregacion compartida (todo -> parte). Extremo de GrupoPermisos hacia Permiso [1..*]. Permisos agrupados (Composite). Ag |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| otorga(codigoOperacion: String) | Boolean | Public | Delega en cada hijo; verdadero si alguno otorga. |
| obtenerOperaciones() | String | Public | Union de las operaciones de los hijos. |
| obtenerModulos() | ModuloSistema | Public | Union de su modulo y los de sus hijos. |
| agregar(permiso: Permiso) | void | Public | Redefine Permiso.agregar(): agrega un hijo a la coleccion hijos (no admite ciclos). Equivale a addComponent() de DirComp |
| remover(permiso: Permiso) | void | Public | Redefine Permiso.remover(): retira un hijo de la coleccion hijos. |
| obtenerHijo(posicion: Integer) | Permiso | Public | Redefine Permiso.obtenerHijo(): retorna el hijo en esa posicion (getComponent(int) de DirComponent, Kuchana p. 154). |
| contiene(otro: Permiso) | Boolean | Protected | v16: agregado desde el código (GrupoPermisos.java). |

### ModuloSistema («persistent»)

Catalogo de modulos funcionales de la interfaz (Clientes, Empleados, Distribuidores y Comisiones, Pagos, Dominios, Consultas, Soporte, Migracion). Se usa para cargar la ventana principal segun el rol.
Origen: RF-31; ACC-002 ('modulos habilitados segun el rol'); carpetas de casos de uso

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| orden | Integer | Private | 1 |  | Posicion del modulo en el menu principal. |
| rutaVista | String | Private | 1 |  | Clave de la vista que se abre al elegir el modulo (ruta registrada en el navegador de la interfaz, ej. "clientes"). |
| casoDeUsoGestion | String | Private | 1 |  | Codigo del caso de uso 'Gestionar ...' que el modulo agrupa (ej. CLI-001, DIST-001). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| precedeA(otro: ModuloSistema) | Boolean | Public | Compara el orden de presentacion. |

### ParametroSistema («persistent»)

Catalogo clave-valor con los datos iniciales de la empresa y los umbrales operativos (maximo de intentos, maximo de envios del codigo, vigencia de tokens, limite de resultados). Los umbrales son datos, no constantes en codigo. El codigo heredado actua como clave.
Origen: ACC-001 ('Cargar Datos Iniciales De Empresa'); ACC-004 (intentos < 3); ACC-006 (envios < 5)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| valor | String | Private | 1 |  | Valor del parametro en texto. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| comoEntero() | Integer | Public | Convierte el valor a entero. |

### Permiso («persistent», abstracta)

Componente del patron Composite. Representa un permiso de forma uniforme, sea simple (una operacion) o un grupo de permisos (un modulo o funcionalidad compuesta). Es dato de catalogo (codigo, nombre). Sigue el Design Approach II de Kuchana (p. 151-153): Permiso es la clase abstracta comun que declara tanto las operaciones uniformes (otorga, obtenerOperaciones, obtenerModulos) como las propias del compuesto (agregar, remover, obtenerHijo) con implementacion por defecto que lanza excepcion; asi el cliente (Rol) no tiene que comprobar si trata con un grupo. Participa en: Composite: Component.
Origen: Decision de diseno 2; RF-31 (modulos segun el rol)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| modulo | ModuloSistema | Private | 1 |  | Asociacion. Extremo de Permiso hacia ModuloSistema [1]. Modulo de la interfaz al que pertenece el permiso. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| otorga(codigoOperacion: String) | Boolean | Public | Indica si el permiso (o alguno de sus hijos) otorga la operacion. |
| obtenerOperaciones() | String | Public | Codigos de operacion cubiertos por el permiso. |
| obtenerModulos() | ModuloSistema | Public | Modulos cubiertos por el permiso. |
| agregar(permiso: Permiso) | void | Public | Implementacion por defecto del Component (Kuchana, Composite, Design Approach II, p. 152): un permiso simple no contiene |
| remover(permiso: Permiso) | void | Public | Implementacion por defecto del Component (Kuchana, Composite, Design Approach II, p. 152): un permiso simple no contiene |
| obtenerHijo(posicion: Integer) | Permiso | Public | Implementacion por defecto del Component (Kuchana, Composite, Design Approach II, p. 152): un permiso simple no contiene |
| contiene(otro: Permiso) | Boolean | Protected | v16: agregado desde el código (Permiso.java). |

### PermisoSimple («persistent»)

Hoja del Composite: permiso sobre una unica operacion del sistema (codigo de caso de uso u operacion, p. ej. 'EMP-002'). Participa en: Composite: Leaf.
Origen: Decision de diseno 2; casos de uso concretos (p. ej. EMP-002, CONS-002)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| codigoOperacion | String | Private | 1 |  | Codigo de la operacion protegida (dato, p. ej. 'CONS-002'). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| otorga(codigo: String) | Boolean | Public | Compara su codigoOperacion con el recibido. v16: parámetros como en el código. |
| obtenerOperaciones() | String | Public | Retorna una lista con su codigoOperacion. |
| obtenerModulos() | ModuloSistema | Public | Retorna su modulo. |

### Rol («persistent»)

Rol de aplicacion (entidad de catalogo, NO enumeracion: R2). Su codigo y nombre son datos, por lo que la empresa puede crear roles nuevos sin cambiar el codigo. Agrupa un conjunto de permisos con su alcance mediante la clase asociacion AsignacionPermiso; los permisos de un usuario dependen de su rol. Participa en: Composite: Client.
Origen: RF-29, RF-31; ACC-002 (rol cargado desde Usuario); actores Administrador, Cliente, Distribuidor, Empleado, Personal RR.HH., Personal Soporte Tecnico

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| asignaciones | AsignacionPermiso | Private | 0..* |  | v16: agregado desde el código (Rol.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| tienePermiso(codigoOperacion: String) | Boolean | Public | Recorre sus permisos (Composite) y responde si alguno otorga la operacion. |
| obtenerAlcance(codigoOperacion: String) | AlcancePermiso | Public | Alcance con el que el rol tiene la operacion (PROPIO o TODOS). Retorno opcional [0..1]. |
| obtenerModulosHabilitados() | ModuloSistema | Public | Modulos del sistema que el rol puede ver (carga de interfaz, RF-31). |
| agregarPermiso(permiso: Permiso, alcance: AlcancePermiso) | void | Public | Asigna un permiso al rol con su alcance: crea el enlace AsignacionPermiso. Regla: no se repite un permiso ya asignado. |
| obtenerPermisos() | Permiso | Public | Retorna los permisos asignados al rol [1..*]. |

### Sesion

Contexto del usuario autenticado durante su uso de la aplicacion. No se persiste.
Origen: ACC-002 (perfil y rol cargados del usuario autenticado); TCK-002 ('sesion activa') (propuesta)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| fechaInicio | DateTime | Private | 1 |  | Momento del inicio de sesion. |
| ultimaActividad | DateTime | Private | 1 |  | Ultima interaccion. |
| usuario | Usuario | Private | 1 |  | Asociacion. Extremo de Sesion hacia Usuario [1]. Usuario autenticado. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| estaVigente(fecha: DateTime) | Boolean | Public | Verifica la inactividad maxima parametrizada. |

### TipoToken (Enumeration)

Proposito de un TokenSeguridad. SE MANTIENE: conjunto cerrado tecnico (solo existen los dos flujos de seguridad definidos) y el servicio ramifica sobre el.
Origen: ACC-003, ACC-006

Literales: `VERIFICACION_CORREO`, `RECUPERACION_CREDENCIAL`

### TokenSeguridad («persistent»)

Token de seguridad de un usuario: codigo de verificacion de correo (ACC-006) o enlace de recuperacion de contrasena (ACC-003). Es parte de Usuario (composicion): no existe sin su cuenta.
Origen: ACC-003, ACC-006

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| tipo | String | Private | 1 |  | Proposito del token. Valores permitidos: los literales de la «enumeration» TipoToken (se guarda el nombre del literal co |
| codigoHash | String | Private | 1 |  | Hash del codigo o enlace enviado; el codigo en claro no se persiste. |
| fechaEmision | DateTime | Private | 1 |  | Momento de emision. |
| fechaExpiracion | DateTime | Private | 1 |  | Momento a partir del cual el token deja de ser valido. |
| usado | Boolean | Private | 1 | false | Indica si ya fue consumido. |
| enviosRealizados | Integer | Private | 1 | 0 | Numero de envios del codigo (ACC-006: maximo 5, parametrizable). |
| intentosFallidos | Integer | Private | 1 |  | v16: agregado desde el código (TokenSeguridad.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| estaVigente(fecha: DateTime) | Boolean | Public | No usado y fecha anterior a fechaExpiracion. |
| coincide(codigo: String) | Boolean | Public | Compara el hash del codigo recibido con codigoHash. |
| marcarUsado() | void | Public | Marca el token como consumido. |
| registrarEnvio() | void | Public | Incrementa enviosRealizados. |
| superaMaximoEnvios(maximo: Integer) | Boolean | Public | Indica si se alcanzo el maximo de envios parametrizado. |
| registrarIntentoFallido() | void | Public | v16: agregado desde el código (TokenSeguridad.java). |
| superaMaximoIntentos(maximo: Integer) | Boolean | Public | v16: agregado desde el código (TokenSeguridad.java). |
| intentosRestantes(maximo: Integer) | Integer | Public | v16: agregado desde el código (TokenSeguridad.java). |
| renovarCodigo(nuevoHash: String, emision: DateTime, vigenciaMinutos: Integer) | void | Package | v16: agregado desde el código (TokenSeguridad.java). |
| esDeTipo(otro: TipoToken) | Boolean | Package | v16: agregado desde el código (TokenSeguridad.java). |
| hashDe(codigo: String) | String | Public | v16: agregado desde el código (TokenSeguridad.java). |

### Usuario («persistent»)

Cuenta de acceso a la aplicacion. Contiene SOLO datos de acceso: nombre de usuario, credencial (hash), estado de la cuenta, control de intentos y tokens de seguridad. No navega hacia Persona: los datos personales no son accesibles desde la cuenta; la persona conoce su cuenta (Persona.cuenta). El perfil se obtiene con IRepositorioPersonas.buscarPorCuenta(usuario).
Origen: RF-29, RF-31; ACC-002, ACC-003, ACC-004, ACC-006, EMP-002, DIST-002

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| nombreUsuario | String | Private | 1 |  | Usuario/Nickname con el que se inicia sesion (formularios ACC-004, EMP-002, DIST-002). |
| hashCredencial | String | Private | 1 |  | Hash de la contrasena; la contrasena en claro nunca se persiste. |
| sal | String | Private | 1 |  | Sal aleatoria y unica de la cuenta (RNF-07). Se concatena con la contrasena antes de calcular hashCredencial, de modo qu |
| estadoCuenta | String | Private | 1 |  | Estado de la cuenta (pendiente de verificacion, activa, bloqueada, inactiva). Valores permitidos: los literales de la «e |
| intentosFallidos | Integer | Private | 1 | 0 | Intentos fallidos consecutivos de inicio de sesion (control de intentos). |
| fechaUltimoAcceso | DateTime | Private | 0..1 |  | Fecha y hora del ultimo inicio de sesion exitoso. |
| rol | Rol | Private | 1 |  | Asociacion. Extremo de Usuario hacia Rol [1]. Rol de aplicacion; determina los permisos del usuario. |
| tokens | TokenSeguridad | Private | 0..* |  | Composicion (todo -> parte). Extremo de Usuario hacia TokenSeguridad [0..*]. Tokens de seguridad emitidos para la cuenta |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| verificarCredencial(credencial: String) | Boolean | Public | Compara el hash de la credencial recibida con hashCredencial. Calcula el hash de la credencial recibida con la sal de la |
| estaHabilitado() | Boolean | Public | Indica si el estado de la cuenta permite iniciar sesion (ACTIVA). |
| registrarIntentoFallido() | void | Public | Incrementa intentosFallidos. |
| superaMaximoIntentos(maximo: Integer) | Boolean | Public | Indica si intentosFallidos alcanzo el maximo parametrizado. |
| reiniciarIntentos() | void | Public | Pone intentosFallidos en cero. |
| bloquear() | void | Public | Cambia el estado de la cuenta a BLOQUEADA. |
| activar() | void | Public | Cambia el estado a ACTIVA (correo verificado, ACC-006). |
| emitirToken(tipo: TipoToken, codigoHash: String, emision: DateTime, vigenciaMinutos: Integer) | TokenSeguridad | Public | Crea un token propio de la cuenta (parte de su composicion). v16: parámetros como en el código. |
| buscarTokenVigente(tipo: TipoToken, fecha: DateTime) | TokenSeguridad | Public | Retorna el token vigente del tipo indicado. Retorno opcional [0..1]. |
| removerTokensVencidos(fecha: DateTime) | void | Public | Elimina de la composicion los tokens vencidos o usados a la fecha recibida. |
| cambiarCredencial(nuevaCredencial: String, nuevaSal: String) | void | Public | Genera una sal nueva y recalcula hashCredencial con la nueva contrasena (ACC-003, RNF-07). La contrasena en claro no se |
| intentosRestantes(maximo: Integer) | Integer | Public | v16: agregado desde el código (Usuario.java). |
| registrarAcceso(fecha: DateTime) | void | Public | v16: agregado desde el código (Usuario.java). |
| asignarRol(nuevoRol: Rol) | void | Public | v16: agregado desde el código (Usuario.java). |
| cambiarNombreUsuario(nuevoNombre: String) | void | Public | v16: agregado desde el código (Usuario.java). |
| desactivar() | void | Public | v16: agregado desde el código (Usuario.java). |
| restaurarToken(token: TokenSeguridad) | void | Public | v16: agregado desde el código (Usuario.java). |
| esNombreUsuarioValido(nombreUsuario: String) | Boolean | Public | v16: agregado desde el código (Usuario.java). |
| esCredencialSegura(credencial: String) | Boolean | Public | v16: agregado desde el código (Usuario.java). |
| mismoHashQue(otro: Usuario) | Boolean | Public | v16: agregado desde el código (Usuario.java). |
| tieneNombreUsuario(otro: String) | Boolean | Public | v16: agregado desde el código (Usuario.java). |
| calcularHash(sal: String, credencial: String) | String | Public | v16: agregado desde el código (Usuario.java). |


## Paquete: Clientes

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Clientes_

### Cliente («persistent»)

Cliente directo de ChibchaWeb. Su perfil incluye datos personales (Persona), sitios web, modo de pago (tarjetas heredadas de Pagador) y los dominios registrados (DOM-002 guarda el dominio en el almacen Cliente). Participa en: Template Method: ConcreteClass.
Origen: RF-01, RF-02, RF-03, RF-04; ACC-004, CLI-001..004; almacen Cliente

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| sitiosWeb | SitioWeb | Private | 0..* |  | Composicion (todo -> parte). Extremo de Cliente hacia SitioWeb [0..*]. Sitios web alojados del cliente. |
| dominios | Dominio | Private | 0..* |  | Composicion (todo -> parte). Extremo de Cliente hacia Dominio [0..*]. Dominios registrados o transferidos a nombre del c |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| tieneSitiosActivos() | Boolean | Public | Indica si tiene al menos un sitio web activo. |
| agregarSitio(sitio: SitioWeb) | void | Public | Agrega un sitio web a la composicion. Regla: el sitio debe tener plan de hosting y periodo de pago (getPlan() y getPerio |
| agregarDominio(dominio: Dominio) | void | Public | Agrega un dominio a la composicion. Regla: no se admite una URL repetida entre los dominios del cliente (usa buscarDomin |
| verificarEstructuraEspecifica(informe: InformeEstructura) | Boolean | Protected | Implementa el paso variable: direccion completa (Direccion.estaCompleta() y validarCodigoPostal(), campo 'Ubicacion' de |

### Dominio («persistent»)

Dominio registrado o transferido a nombre de un cliente. Es parte del Cliente (composicion).
Origen: RF-18, RF-20; DOM-002 ('Guardar dominio registrado en el almacen Cliente'), DOM-003

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| url | String | Private | 1 |  | Nombre de dominio (URL). |
| fechaRegistro | Date | Private | 1 |  | Fecha en que el registrador confirmo el registro o la transferencia. |
| fechaVencimiento | Date | Private | 0..1 |  | Fecha de vencimiento del registro (propuesta). |
| origen | String | Private | 1 |  | Indica si provino de un registro nuevo o de una transferencia. Valores permitidos: los literales de la «enumeration» Tip |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| estaVigente(fecha: Date) | Boolean | Public | Indica si el dominio esta vigente. |

### EstadoSolicitudEliminacion (Enumeration)

SE MANTIENE COMO ENUMERACION: ciclo cerrado de una sola transicion (pendiente -> atendida o cancelada); aplicar State seria decorativo (criterio consistente con EstadoTicket).
Origen: CLI-003 (Eliminar / Cancelar)

Literales: `PENDIENTE`, `ATENDIDA`, `CANCELADA`

### PeriodoPago («persistent»)

Catalogo de periodos de pago (mensual, trimestral, semestral, anual). Convertido de enumeracion a catalogo (R2): meses y descuento son datos.
Origen: ACC-004 ('Plan de pago')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| numeroMeses | Integer | Private | 1 |  | Meses que cubre el periodo. |
| porcentajeDescuento | Decimal | Private | 1 | 0 | Descuento aplicado al periodo (propuesta). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| aplicarDescuento(valor: Decimal) | Decimal | Public | Aplica el porcentaje de descuento al valor. |

### PlanHosting («persistent»)

Catalogo de paquetes de hosting. Se modela como catalogo (no jerarquia ni enumeracion) porque la empresa crea y ajusta paquetes y precios como datos.
Origen: ACC-004 ('Tipo de paquete a Comprar')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| precioMensual | Decimal | Private | 1 |  | Precio mensual del paquete. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| calcularValor(meses: Integer) | Decimal | Public | Precio mensual por numero de meses. |

### SitioWeb («persistent»)

Sitio web alojado de un cliente, con su paquete de hosting y su periodo de pago. Es parte del Cliente (composicion).
Origen: RF-01 (sitio Web), RF-23; ACC-004 ('Tipo de paquete', 'Plan de pago')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| nombre | String | Private | 1 |  | Nombre o URL del sitio. |
| activo | Boolean | Private | 1 | true | Indica si el hosting esta vigente. |
| plan | PlanHosting | Private | 1 |  | Asociacion. Extremo de SitioWeb hacia PlanHosting [1]. Paquete de hosting contratado. |
| periodoPago | PeriodoPago | Private | 1 |  | Asociacion. Extremo de SitioWeb hacia PeriodoPago [1]. Periodo de pago elegido. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| calcularValorPeriodo() | Decimal | Public | Valor a cobrar por periodo = precio del plan x meses del periodo con descuento. |
| estaActivo() | Boolean | Public | v16: agregado desde el código (SitioWeb.java). |
| cambiarPlan(nuevoPlan: PlanHosting, nuevoPeriodo: PeriodoPago) | void | Public | v16: agregado desde el código (SitioWeb.java). |

### SolicitudEliminacion («persistent»)

Solicitud que registra el cliente para que el administrador elimine su perfil (CLI-004) y que el administrador atiende o cancela (CLI-003).
Origen: RF-03; CLI-003, CLI-004; almacen 'Solicitud de Eliminacion'

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| fechaSolicitud | DateTime | Private | 1 |  | Momento del registro de la solicitud. |
| estado | String | Private | 1 |  | Estado de la solicitud. Valores permitidos: los literales de la «enumeration» EstadoSolicitudEliminacion (se guarda el n |
| fechaAtencion | DateTime | Private | 0..1 |  | Momento en que fue atendida o cancelada. |
| solicitante | Cliente | Private | 1 |  | Asociacion. Extremo de SolicitudEliminacion hacia Cliente [1]. Cliente que pide eliminar su perfil. |
| motivo | String | Private | 1 |  | v16: agregado desde el código (SolicitudEliminacion.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| estaPendiente() | Boolean | Public | Indica si aun no ha sido atendida. |
| marcarAtendida(fecha: DateTime) | void | Public | Cambia el estado a ATENDIDA. |
| cancelar(fecha: DateTime) | void | Public | Cambia el estado a CANCELADA. |

### TipoSolicitudDominio (Enumeration)

SE MANTIENE: conjunto cerrado por el protocolo con el registrador (registro o transferencia); el servicio y la validacion de cantidad de opciones ramifican sobre el.
Origen: DOM-002, DOM-003

Literales: `REGISTRO`, `TRANSFERENCIA`


## Paquete: Comun

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Comun_

### AccesoDenegado («exception»)

v16: agregado desde el código (AccesoDenegado.java). Excepción del dominio (error de negocio con nombre propio, CLAUDE.md 5.6).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

### CatalogoBase (abstracta)

Superclase abstracta de los catalogos ("clases parametro"): clases cuyos valores no se fijan en el codigo sino que se registran como datos, para que la empresa pueda agregar o parametrizar valores sin recompilar (roles, permisos, modulos, franquicias, tipos de identificacion, planes, periodos, areas, categorias, niveles y parametros). Se usan en lugar de enumeraciones cuando el conjunto de valores puede cambiar (regla R2); si el conjunto es cerrado y el codigo ramifica sobre el, se usa una enumeracion.
Atributos comunes: codigo (clave de negocio), nombre, descripcion y activo (los valores no se borran: se desactivan para no romper el historico).
Origen: regla R2 del profesor (catalogos en lugar de enumeraciones)

v17 (P4): ¿de dónde emerge? Los catálogos que el administrador cambia sin tocar código (tipos de identificación, franquicias, áreas, niveles, categorías, planes, periodos, roles, módulos, parámetros, permisos) los usan ACC-001, ACC-004/005, CLI-002, EMP, DIST, PAG-002 y TCK: código es la clave de negocio y nombre lo que se muestra. Son clases parámetro (P5: por confirmar con el docente).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| codigo | String | Protected | 1 |  | Clave de negocio del valor: texto corto, unico y legible que usan los usuarios y los parametros (ej. ROL_CLIENTE, VISA, |
| nombre | String | Protected | 1 |  | Nombre visible del valor. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| tieneCodigo(otroCodigo: String) | Boolean | Public | Compara el codigo del valor con el recibido. v16: parámetros como en el código. |

### CatalogoIncompleto («exception»)

v16: agregado desde el código (CatalogoIncompleto.java). Excepción del dominio (error de negocio con nombre propio, CLAUDE.md 5.6).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

### EntidadBase (abstracta)

Superclase abstracta de todas las entidades del dominio (las que tienen identidad propia). Aporta la identidad (id) y los datos de auditoria (fechaCreacion, fechaModificacion), que si no se repetirian en cada clase.
id vs. codigo: id es la identidad del objeto, sin significado de negocio y nunca cambia; codigo (en CatalogoBase) es la clave de negocio que el usuario ve y escribe (ej. ROL_CLIENTE, VISA) y puede corregirse sin romper las referencias.
Origen: propuesta (identidad de las entidades; TCK-002 ID del ticket)

v17 (P4): ¿de dónde emerge? Todos los casos de uso que guardan o buscan un objeto (ACC-002…006, CLI, EMP, DIST, PAG-002, DOM-002, TCK) necesitan identificarlo: id es la identidad de cada entidad y esLaMismaQue() la compara. No representa un concepto del negocio.

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| id | Long | Protected | 1 |  | Identidad del objeto: numero unico sin significado de negocio que distingue a cada entidad aunque cambien sus datos (por |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| esLaMismaQue(otra: EntidadBase) | Boolean | Public | v16: agregado desde el código (EntidadBase.java). |

### ErrorAccesoDatos («exception»)

v16: agregado desde el código (ErrorAccesoDatos.java). Excepción del dominio (error de negocio con nombre propio, CLAUDE.md 5.6).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

### TransicionNoPermitida («exception»)

v16: agregado desde el código (TransicionNoPermitida.java). Excepción del dominio (error de negocio con nombre propio, CLAUDE.md 5.6).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |


## Paquete: Distribuidores y Comisiones

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Distribuidores y Comisiones_

### CategoriaDistribuidor («persistent»)

Catalogo de categorias de distribuidor (Type Object). Porcentaje de comision (10 % Basico / 15 % Premium) y umbral de ventas activas (<= 100 Basico) son DATOS, no constantes en codigo.
Origen: RF-11, RF-21; DIST-006, DIST-007

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| porcentajeComision | Decimal | Private | 1 |  | Porcentaje de comision (p. ej. 10.00 o 15.00). v17: fuera de alcance (D4). |
| ventasActivasMinimas | Integer | Private | 1 |  | Limite inferior (inclusive) de ventas activas para la categoria. |
| ventasActivasMaximas | Integer | Private | 0..1 |  | Limite superior (inclusive); vacio = sin limite. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| aplicaPara(cantidadVentasActivas: Integer) | Boolean | Public | Indica si la cantidad cae en el rango de la categoria. |
| aplicarPorcentaje(totalVentas: Decimal) | Decimal | Public | Calculo atomico: retorna totalVentas x porcentajeComision / 100. Se llama aplicarPorcentaje (y no calcularComision) para |
| inicial(categorias: CategoriaDistribuidor) | CategoriaDistribuidor | Public | v16: agregado desde el código (CategoriaDistribuidor.java). |

### ChequeComision («fuera de alcance»)

Cheque de pago de comision a un distribuidor. Conserva una copia de los datos con que se calculo (porcentaje, base y cantidad de ventas) para que el historico no cambie si el catalogo cambia.
Origen: RF-22; DIST-005 ('Generar documento de cheque')

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| numero | String | Private | 1 |  | Numero consecutivo del cheque. |
| fechaEmision | Date | Private | 1 |  | Fecha de emision. |
| valor | Decimal | Private | 1 |  | Valor de la comision pagada. |
| porcentajeAplicado | Decimal | Private | 1 |  | Porcentaje de la categoria al momento del calculo. |
| totalVentasBase | Decimal | Private | 1 |  | Total de ventas activas usado como base. |
| cantidadVentasActivas | Integer | Private | 1 |  | Cantidad de ventas activas usada para clasificar. |
| beneficiario | Distribuidor | Private | 1 |  | Asociacion. Extremo de ChequeComision hacia Distribuidor [1]. Distribuidor que recibe el pago. |
| categoriaAplicada | CategoriaDistribuidor | Private | 1 |  | Asociacion. Extremo de ChequeComision hacia CategoriaDistribuidor [1]. Categoria con la que se calculo. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| validarValor() | Boolean | Public | Verifica valor = totalVentasBase x porcentajeAplicado / 100 y valor > 0. |

### Distribuidor («persistent»)

Distribuidor autorizado. Es un Pagador (ChibchaWeb le cobra, RF-17). Su categoria (Basico/Premium) es un catalogo con porcentaje y criterio parametrizables: no se modelan subclases Basico/Premium porque el distribuidor se reclasifica periodicamente (DIST-007). Participa en: Template Method: ConcreteClass; Iterator: Container.
Origen: RF-08..RF-11, RF-13, RF-17, RF-21, RF-22; DIST-001..007; almacen Distribuidor

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| codigoDistribuidor | String | Private | 1 |  | 'ID Distribuidor' del formulario DIST-002. |
| categoria | CategoriaDistribuidor | Private | 1 |  | Asociacion. Extremo de Distribuidor hacia CategoriaDistribuidor [1]. Categoria vigente (Basico/Premium). |
| ventas | Venta | Private | 0..* |  | Composicion (todo -> parte). Extremo de Distribuidor hacia Venta [0..*]. Ventas del distribuidor. v17: fuera de alcance |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| contarVentasActivas() | Integer | Public | Cuenta sus ventas activas recorriendo obtenerVentasPorEstado(ACTIVA) con tieneSiguiente()/siguiente() (DIST-007, 'Filtra |
| totalizarVentasActivas() | Decimal | Public | Suma el valor de sus ventas activas recorriendo obtenerVentasPorEstado(ACTIVA) (DIST-006, 'Filtrar' y 'Sumar Ventas Acti |
| validarCodigoDistribuidor() | Boolean | Public | Verifica la estructura del codigo de distribuidor. |
| registrarVenta(venta: Venta) | void | Public | Agrega una venta a la composicion. Regla: la venta entra en estado ACTIVA, porque solo las ventas activas cuentan para l |
| verificarEstructuraEspecifica(informe: InformeEstructura) | Boolean | Protected | Implementa el paso variable: validarCodigoDistribuidor() ('ID Distribuidor' de DIST-002). v16: parámetros como en el cód |
| obtenerVentasPorEstado(estado: EstadoVenta) | IteradorVentas | Public | Crea y retorna un IteradorVentasPorEstado sobre sus ventas con ese estado (como getCertifiedCandidates(), Kuchana p. 166 |
| cambiarCodigoDistribuidor(nuevoCodigo: String) | void | Public | v16: agregado desde el código (Distribuidor.java). |
| tieneCodigoDistribuidor(codigo: String) | Boolean | Public | v16: agregado desde el código (Distribuidor.java). |

### EstadoVenta (Enumeration, «fuera de alcance»)

SE MANTIENE COMO ENUMERACION: el negocio solo distingue venta activa o inactiva para clasificar y calcular la comision; conjunto cerrado y el codigo ramifica en estaActiva().
Origen: DIST-006, DIST-007 ('ventas activas')

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

Literales: `ACTIVA`, `INACTIVA`

### IteradorVentas (Interface, «fuera de alcance»)

Iterator del patron Iterator (Kuchana cap. 16, p. 158-159): interfaz propia para recorrer en orden las ventas de un distribuidor sin conocer como estan guardadas (Kuchana admite una interfaz de iterador propia en lugar de java.util.Iterator). Participa en: Iterator: Iterator.
Origen: DIST-006, DIST-007 (propuesta)

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| remover() | void | Public | remove() (Tabla 16.2): no se usa (las ventas no se borran recorriendolas); como en el ejemplo de Kuchana, no hace nada. |
| siguiente() | Venta | Public | next() (Tabla 16.2): retorna la siguiente venta; si no hay, lanza excepcion. |
| tieneSiguiente() | Boolean | Public | hasNext() (Tabla 16.2): indica si quedan ventas por recorrer. |

### IteradorVentasPorEstado («fuera de alcance»)

ConcreteIterator: iterador externo filtrado (Kuchana p. 164-166, como CertifiedCandidates). Recibe el contenedor (Distribuidor) y el criterio (estadoFiltro) y retorna, una por una, solo las ventas en ese estado. Lo crea Distribuidor.obtenerVentasPorEstado(). Corresponde a 'Filtrar Ventas Activas Asociadas al Distribuidor' de DIST-006 y DIST-007. Participa en: Iterator: ConcreteIterator.
Origen: DIST-006, DIST-007 (propuesta)

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| contenedor | Distribuidor | Private | 1 |  | Asociacion. Extremo de IteradorVentasPorEstado hacia Distribuidor [1]. Contenedor que se recorre (como ac: AllCandidates |
| estadoFiltro | String | Private | 1 |  | Criterio del filtro: solo se retornan las ventas en este estado (como certificationType en CertifiedCandidates). Valores |
| posicion | Integer | Private | 1 |  | Estado de la iteracion (posicion actual en las ventas del contenedor). En un iterador externo el estado lo guarda el ite |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| remover() | void | Public | No hace nada (como el ejemplo de Kuchana, p. 165). |
| siguiente() | Venta | Public | Retorna la venta encontrada por tieneSiguiente(); si no hay, lanza excepcion. |
| tieneSiguiente() | Boolean | Public | Avanza sobre las ventas del contenedor hasta encontrar una con estado = estadoFiltro; retorna si la encontro. |

### Venta («fuera de alcance»)

Venta de un servicio de hosting realizada por un distribuidor. Base para clasificar al distribuidor y calcular su comision. Es parte del Distribuidor (composicion).
Origen: DIST-006, DIST-007 (almacen Venta, 'ventas activas asociadas al distribuidor')

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| fecha | Date | Private | 1 |  | Fecha de la venta. |
| valor | Decimal | Private | 1 |  | Valor de la venta. |
| estado | String | Private | 1 |  | Estado de la venta. Valores permitidos: los literales de la «enumeration» EstadoVenta (se guarda el nombre del literal c |
| plan | PlanHosting | Private | 1 |  | Asociacion. Extremo de Venta hacia PlanHosting [1]. Paquete vendido (propuesta). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| estaActiva() | Boolean | Public | Indica si la venta esta en estado ACTIVA. |


## Paquete: Dominios

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Dominios_

### EstadoSolicitudDominio (Enumeration)

SE MANTIENE: estados de un proceso externo que el sistema solo registra; sin comportamiento por estado (criterio consistente con EstadoTicket).
Origen: DOM-002, DOM-003

Literales: `PENDIENTE`, `ENVIADA`, `REGISTRADA`, `RECHAZADA`

### OpcionDominio («persistent»)

URL candidata dentro de una solicitud de dominio, con su prioridad. Es parte de la solicitud.
Origen: DOM-002 ('Tres URL'; validez simulada aleatoriamente)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| url | String | Private | 1 |  | URL candidata. |
| prioridad | Integer | Private | 1 |  | Orden de preferencia (1 a 3). |
| valida | Boolean | Private | 0..1 |  | Resultado de la validacion (simulada). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| validarFormatoUrl() | Boolean | Public | Verifica la estructura de la URL. |
| registrarValidez(disponible: Boolean) | void | Public | v16: agregado desde el código (OpcionDominio.java). |
| esValida() | Boolean | Public | v16: agregado desde el código (OpcionDominio.java). |

### SolicitudDominio («persistent»)

Solicitud de registro de un dominio nuevo (hasta tres URL en orden de preferencia, DOM-002) o de transferencia de un dominio existente (una URL, DOM-003), con la identificacion del propietario. Guarda el XML enviado al registrador (RF-19).
Origen: RF-18, RF-19, RF-20; DOM-002, DOM-003

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| tipo | String | Private | 1 |  | Registro nuevo o transferencia. Valores permitidos: los literales de la «enumeration» TipoSolicitudDominio (se guarda el |
| fechaSolicitud | DateTime | Private | 1 |  | Momento de la solicitud. |
| estado | String | Private | 1 |  | Estado frente al registrador. Valores permitidos: los literales de la «enumeration» EstadoSolicitudDominio (se guarda el |
| identificacionPropietario | String | Private | 1 |  | Cedula/NIT del propietario (formularios DOM-002 y DOM-003). |
| contenidoXml | String | Private | 0..1 |  | XML generado y enviado al registrador (RF-19). |
| solicitante | Cliente | Private | 1 |  | Asociacion. Extremo de SolicitudDominio hacia Cliente [1]. Cliente que hace la solicitud. |
| opciones | OpcionDominio | Private | 1..3 |  | Composicion (todo -> parte). Extremo de SolicitudDominio hacia OpcionDominio [1..3]. URL candidatas en orden de priorida |
| dominioRegistrado | Dominio | Private | 1 |  | v16: agregado desde el código (SolicitudDominio.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| agregarOpcion(url: String, prioridad: Integer) | void | Public | Agrega una URL candidata a su composicion. |
| validarCantidadOpciones() | Boolean | Public | REGISTRO: entre 1 y 3 opciones; TRANSFERENCIA: exactamente 1. |
| marcarEnviada(xml: String) | void | Public | Guarda el XML y cambia el estado a ENVIADA. v16: parámetros como en el código. |
| marcarRegistrada(dominio: Dominio) | void | Public | Cambia el estado a REGISTRADA. v16: parámetros como en el código. |
| marcarRechazada() | void | Public | Cambia el estado a RECHAZADA. |
| esTransferencia() | Boolean | Public | Indica si tipo = TRANSFERENCIA. |
| validarIdentificacionPropietario() | Boolean | Public | v16: agregado desde el código (SolicitudDominio.java). |
| opcionesDistintas() | Boolean | Public | v16: agregado desde el código (SolicitudDominio.java). |
| erroresDeValidacion() | String | Public | v16: agregado desde el código (SolicitudDominio.java). |
| primeraOpcionValida() | OpcionDominio | Public | v16: agregado desde el código (SolicitudDominio.java). |


## Paquete: Empleados

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Empleados_

### AreaEmpleado («persistent»)

Catalogo de areas de la empresa (RR.HH., Soporte Tecnico, Administracion...). Cada area indica el Rol de aplicacion que recibe el usuario del empleado, de modo que agregar un area o un rol no requiere cambiar el codigo.
Origen: EMP-002 ('Rol dentro de empresa'); actores Personal RR.HH. y Personal Soporte Tecnico

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| rolAsociado | Rol | Private | 1 |  | Asociacion. Extremo de AreaEmpleado hacia Rol [1]. Rol de aplicacion asignado a los usuarios del area. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| esSoporteTecnico() | Boolean | Public | v16: agregado desde el código (AreaEmpleado.java). |

### Empleado («persistent»)

Empleado de ChibchaWeb. Su area ('Rol dentro de empresa' en EMP-002) es un catalogo (AreaEmpleado). El personal de Soporte Tecnico no es una subclase: es un Empleado de esa area con un nivel de soporte asignado (nivelSoporte [0..1]), porque solo se diferencia en ese dato. Supuesto: el Administrador es un Empleado cuyo usuario tiene el rol Administrador. Participa en: Template Method: ConcreteClass.
Origen: RF-05, RF-06, RF-07, RF-14; EMP-001..004; TCK-003..005; almacen Empleado

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| codigoEmpleado | String | Private | 1 |  | 'ID empleado' del formulario EMP-002. |
| area | AreaEmpleado | Private | 1 |  | Asociacion. Extremo de Empleado hacia AreaEmpleado [1]. Area de la empresa (power type). |
| nivelSoporte | NivelSoporte | Private | 0..1 |  | Nivel de soporte que atiende. Solo aplica a los empleados del area de Soporte Tecnico; por eso es opcional [0..1]. Lo as |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| validarCodigoEmpleado() | Boolean | Public | Verifica la estructura del codigo de empleado. |
| perteneceAArea(codigoArea: String) | Boolean | Public | Compara el codigo de su area. |
| verificarEstructuraEspecifica(informe: InformeEstructura) | Boolean | Protected | Implementa el paso variable: validarCodigoEmpleado() ('ID empleado' de EMP-002), que tenga area asignada y que solo teng |
| atiendeNivel(nivel: NivelSoporte) | Boolean | Public | Indica si el empleado atiende el nivel recibido (falso si no es de Soporte Tecnico o aun no tiene nivel). |
| cambiarDatosLaborales(nuevoCodigo: String, nuevaArea: AreaEmpleado, nuevoNivel: NivelSoporte) | void | Public | v16: agregado desde el código (Empleado.java). |
| tieneCodigoEmpleado(codigo: String) | Boolean | Public | v16: agregado desde el código (Empleado.java). |


## Paquete: Migracion de Datos

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Migracion de Datos_

### EstadoMigracion (Enumeration, «fuera de alcance»)

SE MANTIENE: estados tecnicos cerrados de un proceso por lotes; sin comportamiento por estado.
Origen: MIG-002, MIG-003

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

Literales: `EN_PROCESO`, `COMPLETADA`, `CON_ERRORES`

### LoteMigracion («fuera de alcance»)

Ejecucion de una migracion desde un sistema legado. Agrupa los registros migrados y sus resultados.
Origen: RF-27, RF-28; MIG-001..003

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| fechaEjecucion | DateTime | Private | 1 |  | Momento de la ejecucion. |
| sistemaOrigen | String | Private | 1 |  | Nombre del sistema legado de origen. |
| estado | String | Private | 1 |  | Estado del lote. Valores permitidos: los literales de la «enumeration» EstadoMigracion (se guarda el nombre del literal |
| totalLeidos | Integer | Private | 1 | 0 | Registros leidos del origen. |
| totalMigrados | Integer | Private | 1 | 0 | Registros insertados en el sistema nuevo. |
| totalRechazados | Integer | Private | 1 | 0 | Registros que no pasaron la verificacion. |
| registros | RegistroMigrado | Private | 0..* |  | Composicion (todo -> parte). Extremo de LoteMigracion hacia RegistroMigrado [0..*]. Registros procesados en el lote. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| registrarResultado(registro: RegistroMigrado) | void | Public | Agrega el registro y actualiza los totales. |
| calcularPorcentajeExito() | Decimal | Public | totalMigrados / totalLeidos x 100. |
| estaCompleto() | Boolean | Public | Indica si todos los registros leidos fueron verificados. |
| finalizar() | void | Public | Cierra el lote: COMPLETADA si totalRechazados = 0, CON_ERRORES en caso contrario. Requiere estaCompleto(). Origen: MIG-0 |

### RegistroMigrado («fuera de alcance»)

Registro individual migrado, con el hash de su contenido de origen para verificar la integridad tras la insercion (RF-28).
Origen: RF-27, RF-28; MIG-002, MIG-003 ('Verificar Datos Insertados')

v17 «fuera de alcance»: pertenece a un caso de uso de la cláusula segunda del contrato (DIST-005…007, DOM-003 o MIG-001…003). Se conserva para una iteración futura y no se desarrolla en esta (decisión D4 del 05/12/2026).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| identificadorOrigen | String | Private | 1 |  | Clave del registro en el sistema legado. |
| entidadDestino | String | Private | 1 |  | Entidad de destino (Cliente, Distribuidor, SitioWeb...). |
| identificadorDestino | Long | Private | 0..1 |  | Id asignado en el sistema nuevo. |
| hashOrigen | String | Private | 1 |  | Hash del contenido de origen. |
| valido | Boolean | Private | 0..1 |  | Resultado de la verificacion. |
| observacion | String | Private | 0..1 |  | Motivo de rechazo. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| verificarIntegridad(hashDestino: String) | Boolean | Public | Compara hashOrigen con el hash del registro insertado. |
| marcarValido() | void | Public | Marca el registro como valido. |
| marcarInvalido(motivo: String) | void | Public | Marca el registro como invalido con su motivo. |


## Paquete: Pagos y Facturacion

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Pagos y Facturacion_

### Cargo («persistent»)

Cargo de pago aplicado a la tarjeta de un Pagador (cliente: hosting, RF-16; distribuidor: cobro, RF-17) y enviado a la franquicia (simulada). Registra quien hizo el cobro.
Origen: RF-16, RF-17; PAG-002 (formulario: cobrador, ID cliente/distribuidor, motivo, monto)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| fecha | DateTime | Private | 1 |  | Momento del cargo. |
| monto | Decimal | Private | 1 |  | Monto total a pagar. |
| motivo | String | Private | 1 |  | Razon o motivo del cobro. |
| estado | String | Private | 1 |  | Resultado del cargo. Valores permitidos: los literales de la «enumeration» EstadoCargo (se guarda el nombre del literal |
| codigoAutorizacion | String | Private | 0..1 |  | Codigo devuelto por la franquicia si fue aprobado. |
| pagador | Pagador | Private | 1 |  | Asociacion. Extremo de Cargo hacia Pagador [1]. Cliente o distribuidor al que se cobra. |
| tarjeta | TarjetaCredito | Private | 1 |  | Asociacion. Extremo de Cargo hacia TarjetaCredito [1]. Tarjeta a la que se carga el pago. |
| cobrador | Persona | Private | 1 |  | Asociacion. Extremo de Cargo hacia Persona [1]. Persona que registra el cobro ('Nombre del cobrador', PAG-002). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| validarMonto() | Boolean | Public | Verifica que el monto sea mayor que cero. |
| aprobar(codigoAutorizacion: String) | void | Public | Cambia el estado a APROBADO. |
| rechazar() | void | Public | Cambia el estado a RECHAZADO. |
| estaAprobado() | Boolean | Public | Indica si el cargo fue aprobado. |

### EstadoCargo (Enumeration)

SE MANTIENE COMO ENUMERACION: resultado cerrado de una transaccion con la franquicia; una sola transicion, sin comportamiento por estado.
Origen: PAG-002 ('Pago aprobado?')

Literales: `PENDIENTE`, `APROBADO`, `RECHAZADO`


## Paquete: Perfiles

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Perfiles_

### Direccion (DataType)

Objeto valor (DataType) con la direccion de una persona. No tiene identidad propia; se embebe en la tabla persona. Se valida antes de persistir (RF-04).
Origen: RF-04; ACC-004 ('Ubicacion')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| linea | String | Private | 1 |  | Calle, numero y complemento. |
| ciudad | String | Private | 1 |  | Ciudad o municipio. |
| departamento | String | Private | 1 |  | Departamento o estado. |
| pais | String | Private | 1 |  | Pais. |
| codigoPostal | String | Private | 0..1 |  | Codigo postal. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| estaCompleta() | Boolean | Public | Verifica que linea, ciudad, departamento y pais tengan valor. |
| validarCodigoPostal() | Boolean | Public | Verifica la estructura del codigo postal si existe. |

### FranquiciaTarjeta («persistent»)

Catalogo de franquicias de tarjeta. Convertido de enumeracion a catalogo (R2): las reglas (longitudes del numero y del CVV, prefijos) son datos parametrizables en base de datos.
Origen: RF-16 (VISA, MASTERCARD, DINERS)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| longitudesNumero | Integer | Private | 1..* |  | Longitudes validas del numero separadas por coma (p. ej. '16' o '14'). |
| longitudCodigoSeguridad | Integer | Private | 1 |  | Longitud del CVV (p. ej. 3). |
| prefijos | String | Private | 1..* |  | Prefijos o rangos validos (p. ej. '4' o '51-55'). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| admiteLongitud(longitud: Integer) | Boolean | Public | Indica si la longitud del numero es valida. |
| admitePrefijo(numero: String) | Boolean | Public | Indica si el numero empieza por un prefijo valido. |
| admiteLongitudCodigo(longitud: Integer) | Boolean | Public | Indica si la longitud del CVV es valida. |

### InformeEstructura

v16: agregado desde el código (InformeEstructura.java).

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| errores | String | Private | 0..* |  | v16: agregado desde el código (InformeEstructura.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| exigir(condicion: Boolean, mensaje: String) | Boolean | Public | v16: agregado desde el código (InformeEstructura.java). |
| sinErrores() | Boolean | Public | v16: agregado desde el código (InformeEstructura.java). |

### Pagador («persistent», abstracta)

Persona a la que ChibchaWeb cobra con tarjeta de credito: Cliente (cargo de hosting, RF-16) o Distribuidor (cobro a distribuidores, RF-17). Permite que PAG-002 trate a ambos de forma uniforme. Conjunto de generalizacion {complete, disjoint}.
Origen: RF-16, RF-17; PAG-002 ('Seleccionar cliente o distribuidor', 'Buscar tarjeta segun ID')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| tarjetas | TarjetaCredito | Private | 0..* |  | Composicion (todo -> parte). Extremo de Pagador hacia TarjetaCredito [0..*]. Tarjetas de credito (modo de pago). Para Cl |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| obtenerTarjetaPredeterminada() | TarjetaCredito | Public | Tarjeta marcada como predeterminada. Retorno opcional [0..1]. |
| agregarTarjeta(tarjeta: TarjetaCredito) | void | Public | Agrega una tarjeta a la composicion. Regla: la primera tarjeta queda predeterminada (setEsPredeterminada(true)) y no se |
| establecerTarjetaPredeterminada(nueva: TarjetaCredito) | void | Public | v16: agregado desde el código (Pagador.java). |
| restaurarTarjeta(tarjeta: TarjetaCredito) | void | Public | v16: agregado desde el código (Pagador.java). |
| tieneTarjetas() | Boolean | Public | v16: agregado desde el código (Pagador.java). |

### Persona («persistent», abstracta)

Datos personales comunes a clientes, empleados y distribuidores (identificacion, nombre, correo, telefono, direccion). Separada de Usuario (decision 1). Conjunto de generalizacion {complete, disjoint}: toda persona es un Pagador (cliente o distribuidor) o un Empleado. Participa en: Template Method: AbstractClass.
Origen: RF-01, RF-05, RF-08; ACC-004, EMP-002, DIST-002; almacenes Cliente, Empleado, Distribuidor

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| identificacion | String | Private | 1 |  | Cedula/NIT (formularios ACC-004, EMP-002, DIST-002). |
| nombreCompleto | String | Private | 1 |  | Nombre completo o razon social. |
| correo | String | Private | 1 |  | Correo electronico de contacto (se verifica en ACC-006). |
| telefono | String | Private | 1 |  | Numero de telefono. |
| direccion | Direccion | Private | 0..1 |  | Composicion. Extremo de Persona hacia Direccion [0..1] (valor embebido, sin identidad). Ubicacion (objeto valor embebido |
| tipoIdentificacion | TipoIdentificacion | Private | 1 |  | Asociacion. Extremo de Persona hacia TipoIdentificacion [1]. Tipo de documento de la identificacion. |
| cuenta | Usuario | Private | 0..1 |  | Asociacion. Cuenta de acceso de la persona [0..1]. La navegacion va de Persona a Usuario: la cuenta no da acceso a los d |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| validarIdentificacion() | Boolean | Public | Valida la identificacion con las reglas de su TipoIdentificacion. |
| validarFormatoCorreo() | Boolean | Public | Verifica la estructura del correo. |
| validarFormatoTelefono() | Boolean | Public | Verifica la estructura del telefono. |
| tieneCamposObligatorios() | Boolean | Public | Verifica que los campos obligatorios no esten vacios. |
| verificarEstructura() | Boolean | Public | Metodo plantilla {leaf} (final, Kuchana p. 410): fija el algoritmo de verificacion de estructura de ACC-005 ('Verificar |
| verificarEstructuraEspecifica(informe: InformeEstructura) | Boolean | Protected | Paso variable del metodo plantilla (abstracto): cada tipo de perfil verifica sus campos propios (ACC-005: la estructura |
| texto(valor: String) | String | Protected | v16: agregado desde el código (Persona.java). |
| verificarEstructura(informe: InformeEstructura) | Boolean | Public | v16: agregado desde el código (Persona.java). |
| validarNombreCompleto() | Boolean | Public | v16: agregado desde el código (Persona.java). |
| tieneNombreUsuario(nombreUsuario: String) | Boolean | Public | v16: agregado desde el código (Persona.java). |
| actualizarDatosPersonales(nuevoTipo: TipoIdentificacion, nuevaIdentificacion: String, nuevoNombre: String, nuevoCorreo: String, nuevoTelefono: String, nuevaDireccion: Direccion) | void | Public | v16: agregado desde el código (Persona.java). |
| tieneIdentificacion(codigoTipo: String, otraIdentificacion: String) | Boolean | Public | v16: agregado desde el código (Persona.java). |
| tieneCorreo(otroCorreo: String) | Boolean | Public | v16: agregado desde el código (Persona.java). |
| esDuenaDe(usuario: Usuario) | Boolean | Public | v16: agregado desde el código (Persona.java). |

### TarjetaCredito («persistent»)

Tarjeta de credito de un Pagador. Expone las validaciones ATOMICAS que el servicio orquesta en verificarTarjeta() (ejemplo del profesor). El codigo de seguridad (CVV) NO se persiste: llega como parametro. v17: el número se guarda sin cifrar; RNF-07 («tarjeta nunca visible completa») se cumple con obtenerNumeroEnmascarado().
Origen: RF-01 (modo de pago), RF-04, RF-16; ACC-004, ACC-005, PAG-002

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| numero | String | Private | 1 |  | Numero de la tarjeta (se cifra al persistir). |
| nombreTitular | String | Private | 1 |  | Nombre impreso en la tarjeta. |
| mesVencimiento | Integer | Private | 1 |  | Mes de vencimiento (1-12). |
| anioVencimiento | Integer | Private | 1 |  | Anio de vencimiento. |
| esPredeterminada | Boolean | Private | 1 | false | Tarjeta usada por defecto para los cargos. |
| cupoDisponible | Decimal | Private | 1 |  | Cupo disponible simulado (la franquicia es simulada, PAG-002). |
| franquicia | FranquiciaTarjeta | Private | 1 |  | Asociacion. Extremo de TarjetaCredito hacia FranquiciaTarjeta [1]. Franquicia que define las reglas de validacion. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| verificarNumeroDigitos() | Boolean | Public | Verifica que la longitud del numero sea admitida por su franquicia. |
| verificarFranquicia() | Boolean | Public | Verifica que el prefijo del numero corresponda a su franquicia. |
| verificarDigitoControl() | Boolean | Public | Aplica el algoritmo Mod 10 (Luhn) al numero. |
| verificarCodigoSeguridad(codigo: String) | Boolean | Public | Verifica la estructura del CVV recibido segun la franquicia (no se almacena). |
| verificarVigencia(fecha: Date) | Boolean | Public | Verifica que la tarjeta no este vencida a la fecha. |
| verificarSaldo(monto: Decimal) | Boolean | Public | Verifica que el cupo disponible cubra el monto. |
| obtenerNumeroEnmascarado() | String | Public | Retorna el numero con solo los ultimos 4 digitos visibles. |
| marcarPredeterminada() | void | Package | v16: agregado desde el código (TarjetaCredito.java). |
| tieneMismoNumeroQue(otra: TarjetaCredito) | Boolean | Package | v16: agregado desde el código (TarjetaCredito.java). |
| desmarcarPredeterminada() | void | Package | v16: agregado desde el código (TarjetaCredito.java). |
| numeroSoloDigitos() | Boolean | Public | v16: agregado desde el código (TarjetaCredito.java). |
| tieneMesVencimientoValido() | Boolean | Public | v16: agregado desde el código (TarjetaCredito.java). |
| descontarCupo(monto: Decimal) | void | Public | v16: agregado desde el código (TarjetaCredito.java). |
| tieneTitular() | Boolean | Public | v16: agregado desde el código (TarjetaCredito.java). |
| copia() | TarjetaCredito | Public | v16: agregado desde el código (TarjetaCredito.java). |

### TipoIdentificacion («persistent»)

Catalogo de tipos de identificacion (CC, NIT, CE...). Convertido de enumeracion a catalogo (R2): sus reglas de formato son datos.
Origen: ACC-004, EMP-002, DIST-002 ('Cedula/NIT')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| patronFormato | String | Private | 1 |  | Expresion regular que debe cumplir el numero. |
| longitudMinima | Integer | Private | 1 |  | Longitud minima permitida. |
| longitudMaxima | Integer | Private | 1 |  | Longitud maxima permitida. |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| validarFormato(valor: String) | Boolean | Public | Aplica longitud y patron al valor recibido. |
| describirFormato() | String | Public | v16: agregado desde el código (TipoIdentificacion.java). |


## Paquete: Soporte Tecnico

_Model / Modelado Estructural / Modelo de Dominio / Modelo de Dominio / Soporte Tecnico_

### EstadoEnAtencion

Estado concreto: un empleado de soporte tomo el ticket y lo esta atendiendo en el nivel actual. Permite registrar la solucion (pasa a Resuelto), registrar que no se resolvio (pasa a No resuelto) o cambiar de nivel (vuelve a Pendiente en el otro nivel, sin empleado asignado). Participa en: State: ConcreteState.
Origen: TCK-004, TCK-005 (propuesta: estado de atencion)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| registrarSolucion(solucion: String, momento: DateTime) | void | Public | Transicion En atencion -> Resuelto: guarda la solucion y la fecha de resolucion. v16: parámetros como en el código. |
| registrarNoResuelto(descripcion: String, momento: DateTime) | void | Public | Transicion En atencion -> No resuelto: guarda lo intentado. v16: parámetros como en el código. |
| cambiarNivel(nivelDestino: NivelSoporte) | void | Public | Transicion En atencion -> Pendiente: pasa a otro nivel y libera al empleado asignado. |
| permiteModificacion() | Boolean | Public | Redefine: retorna verdadero (el ticket se esta atendiendo). |

### EstadoNoResuelto

Estado concreto: el nivel actual no pudo resolver. Permite volver a tomarlo en el mismo nivel (pasa a En atencion) o cambiarlo a otro nivel, superior o inferior (pasa a Pendiente). Participa en: State: ConcreteState.
Origen: TCK-005 ('No resuelto')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| cambiarNivel(nivelDestino: NivelSoporte) | void | Public | Transicion No resuelto -> Pendiente: escala (o devuelve) el ticket a otro nivel. |
| tomar(empleado: Empleado) | void | Public | Transicion No resuelto -> En atencion: otro intento en el mismo nivel, por el mismo u otro empleado. |
| permiteModificacion() | Boolean | Public | Redefine: retorna verdadero (solo para escalar). |

### EstadoPendiente

Estado concreto inicial: ticket abierto en espera de atencion en su nivel actual. Permite que un empleado lo tome (pasa a En atencion) o cambiarlo de nivel (sigue Pendiente). Participa en: State: ConcreteState.
Origen: TCK-002 (estado inicial Pendiente)

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| cambiarNivel(nivelDestino: NivelSoporte) | void | Public | Transicion Pendiente -> Pendiente: cambia nivelActual a cualquier otro nivel (sube o baja). Rechaza el mismo nivel. |
| tomar(empleado: Empleado) | void | Public | Transicion Pendiente -> En atencion: asigna el empleado (atendidoPor) si atiende el nivel actual. |
| permiteModificacion() | Boolean | Public | Redefine: retorna verdadero. |

### EstadoResuelto

Estado concreto final: ticket solucionado; no admite mas transiciones. Participa en: State: ConcreteState.
Origen: TCK-005 ('Resuelto')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| _(sin atributos)_ | | | | | |

### EstadoTicket (abstracta)

Clase State del patron State (Gamma et al., 1994): contiene el comportamiento comun a todos los estados (por defecto la operacion no esta permitida), la referencia a su contexto (contexto: Ticket) y la operacion de clase estadoInicial(ticket). Cada subclase redefine solo lo que su estado permite y hace la transicion. Estados: Pendiente, En atencion, No resuelto y Resuelto (ver el diagrama de maquina de estados del Ticket). Se persiste como su codigo con ConvertidorEstadoTicket.
Origen: RF-24, RF-26; TCK-002 (estado inicial Pendiente), TCK-004, TCK-005

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| codigo | String | Protected | 1 |  | Codigo del estado (PENDIENTE, EN_ATENCION, NO_RESUELTO, RESUELTO); es lo que se guarda en la base de datos. |
| contexto | Ticket | Private | 1 |  | Asociacion (extremo de EstadoTicket hacia Ticket [1]). Ticket al que pertenece este estado; Kuchana p. 379: cada State c |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| cambiarNivel(nivelDestino: NivelSoporte) | void | Public | Comportamiento por defecto de la clase State: la operacion no esta permitida en este estado y lanza excepcion. La redefi |
| registrarSolucion(solucion: String, momento: DateTime) | void | Public | Comportamiento por defecto de la clase State: la operacion no esta permitida en este estado y lanza excepcion. La redefi |
| tomar(empleado: Empleado) | void | Public | Comportamiento por defecto de la clase State: la operacion no esta permitida en este estado y lanza excepcion. La redefi |
| registrarNoResuelto(descripcion: String, momento: DateTime) | void | Public | Comportamiento por defecto de la clase State: la operacion no esta permitida en este estado y lanza excepcion. La redefi |
| permiteModificacion() | Boolean | Public | Comportamiento comun por defecto: retorna falso. EstadoPendiente y EstadoNoResuelto lo redefinen. |
| estadoInicial(ticket: Ticket) | EstadoTicket | Public | Operacion de clase (InitialState de Kuchana, p. 380): retorna un EstadoPendiente configurado con el ticket como contexto |
| noPermitida(operacion: String) | TransicionNoPermitida | Protected | v16: agregado desde el código (EstadoTicket.java). |
| desdeCodigo(codigo: String, ticket: Ticket) | EstadoTicket | Public | v16: agregado desde el código (EstadoTicket.java). |

### NivelSoporte («persistent»)

Catalogo de niveles de servicio de soporte. Convertido de enumeracion a catalogo (R2): la empresa puede agregar niveles. El orden lo da el numero.
Origen: RF-24; TCK-002 ('nivel 1 de enrutamiento'), TCK-004 ('Nivel 2 y Nivel 3')

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| numero | Integer | Private | 1 |  | Orden del nivel (1, 2, 3...). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| esSuperiorA(otro: NivelSoporte) | Boolean | Public | Compara los numeros de nivel. |

### Ticket («persistent»)

Ticket de soporte por una novedad reportada en un sitio web. Contexto del patron State (Gamma et al., 1994): delega en su EstadoTicket las operaciones cuyo comportamiento depende del estado (tomar, cambiarNivel, registrarSolucion, registrarNoResuelto). Al crearse queda Pendiente en el nivel 1 (TCK-002). El nivel (nivelActual) y el estado son datos distintos: cambiar de nivel no es cambiar de estado. Participa en: State: Context.
Origen: RF-23..RF-26; TCK-002..005; almacen Ticket

| Atributo | Tipo | Visibilidad | Multiplicidad | Inicial | Nota |
|---|---|---|---|---|---|
| titulo | String | Private | 1 |  | Titulo breve que describe el problema. |
| detalleAcciones | String | Private | 1 |  | Detalle secuencial de las acciones previas a la falla. |
| comportamientoAnomalo | String | Private | 1 |  | Explicacion del comportamiento anomalo o mensaje de error. |
| fechaIncidente | Date | Private | 1 |  | Fecha reportada por el cliente. |
| solucion | String | Private | 0..1 |  | Descripcion de la solucion (TCK-005). En estado No resuelto guarda la descripcion de lo intentado. |
| fechaResolucion | DateTime | Private | 0..1 |  | Momento de la resolucion. |
| reportante | Cliente | Private | 1 |  | Asociacion. Extremo de Ticket hacia Cliente [1]. Cliente que reporta la novedad (persona de la sesion activa, TCK-002). |
| sitioWeb | SitioWeb | Private | 0..1 |  | Asociacion. Extremo de Ticket hacia SitioWeb [0..1]. Sitio web afectado (RF-23). |
| nivelActual | NivelSoporte | Private | 1 |  | Asociacion. Extremo de Ticket hacia NivelSoporte [1]. Nivel de servicio actual (1 al crear). |
| atendidoPor | Empleado | Private | 0..1 |  | Empleado de Soporte Tecnico que toma y atiende el ticket (se asigna al pasar a En atencion). |
| estado | EstadoTicket | Private | 1 |  | Asociacion. Extremo de Ticket hacia EstadoTicket [1]. Estado actual (patron State). |
| fechaCreacion | DateTime | Private | 1 |  | v16: agregado desde el código (Ticket.java). |

| Operación | Retorno | Visibilidad | Nota |
|---|---|---|---|
| cambiarNivel(nivelDestino: NivelSoporte) | void | Public | Cambia el ticket a otro nivel de soporte (superior o inferior). Cambiar de nivel NO es cambiar de estado: el nivel es un |
| registrarSolucion(solucion: String, momento: DateTime) | void | Public | Registra la solucion. Reenvia a su estado: solo se permite En atencion (pasa a Resuelto). v16: parámetros como en el cód |
| tomar(empleado: Empleado) | void | Public | Un empleado de soporte toma el ticket para atenderlo. Reenvia a su estado: solo se permite en Pendiente o No resuelto (p |
| registrarNoResuelto(descripcion: String, momento: DateTime) | void | Public | Registra que el nivel actual no pudo resolver y lo intentado. Reenvia a su estado: solo se permite En atencion (pasa a N |
| permiteModificacion() | Boolean | Public | Delega en getEstado().permiteModificacion(). |
| validarDatosObligatorios() | Boolean | Public | Verifica titulo, detalle, comportamiento y fecha. |
| cambiarEstado(nuevo: EstadoTicket) | void | Package | v16: agregado desde el código (Ticket.java). |
| liberar() | void | Package | v16: agregado desde el código (Ticket.java). |
| fijarNivel(nivel: NivelSoporte) | void | Package | v16: agregado desde el código (Ticket.java). |
| asignar(empleado: Empleado) | void | Package | v16: agregado desde el código (Ticket.java). |
| fijarResultado(texto: String, momento: DateTime) | void | Package | v16: agregado desde el código (Ticket.java). |
| reconstituir(id: Long, titulo: String, detalleAcciones: String, comportamientoAnomalo: String, fechaIncidente: DateTime, fechaCreacion: DateTime, reportante: Cliente, sitioWeb: SitioWeb, nivelActual: NivelSoporte, codigoEstado: String, atendidoPor: Empleado, solucion: String, fechaResolucion: DateTime) | Ticket | Public | v16: agregado desde el código (Ticket.java). |
| fechaIncidenteValida(ahora: DateTime) | Boolean | Public | v16: agregado desde el código (Ticket.java). |
| estaEnAtencionPor(empleado: Empleado) | Boolean | Public | v16: agregado desde el código (Ticket.java). |


## Relaciones

| Tipo | Origen | Mult. origen | Destino | Mult. destino | Rol / nombre |
|---|---|---|---|---|---|
| composición | AsignacionPermiso | 1..* | Rol | 1 | asignaciones |
| composición | Direccion | 0..1 | Persona | 1 | direccion |
| composición | Dominio | 0..* | Cliente | 1 | dominios |
| composición | OpcionDominio | 1..3 | SolicitudDominio | 1 | opciones |
| agregación | Permiso | 1..* | GrupoPermisos | 0..* | hijos |
| composición | RegistroMigrado | 0..* | LoteMigracion | 1 | registros |
| composición | SitioWeb | 0..* | Cliente | 1 | sitiosWeb |
| composición | TarjetaCredito | 0..* | Pagador | 1 | tarjetas |
| composición | TokenSeguridad | 0..* | Usuario | 1 | tokens |
| composición | Venta | 0..* | Distribuidor | 1 | ventas |
| asociación | AreaEmpleado | 0..* | Rol | 1 | rolAsociado |
| asociación | AsignacionPermiso | 0..* | Permiso | 1 | permiso |
| asociación | Cargo | 0..* | Pagador | 1 | pagador |
| asociación | Cargo | 0..* | Persona | 1 | cobrador |
| asociación | Cargo | 0..* | TarjetaCredito | 1 | tarjeta |
| asociación | ChequeComision | 0..* | CategoriaDistribuidor | 1 | categoriaAplicada |
| asociación | ChequeComision | 0..* | Distribuidor | 1 | beneficiario |
| asociación | Distribuidor | 0..* | CategoriaDistribuidor | 1 | categoria |
| asociación | Empleado | 0..* | AreaEmpleado | 1 | area |
| asociación | Empleado | 0..* | NivelSoporte | 0..1 | nivelSoporte |
| asociación | IteradorVentasPorEstado | 0..* | Distribuidor | 1 | contenedor |
| asociación | Permiso | 0..* | ModuloSistema | 1 | modulo |
| asociación | Persona | 0..* | TipoIdentificacion | 1 | tipoIdentificacion |
| asociación | Persona | 1 | Usuario | 0..1 | cuenta |
| asociación | Sesion | 0..* | Usuario | 1 | usuario |
| asociación | SitioWeb | 0..* | PeriodoPago | 1 | periodoPago |
| asociación | SitioWeb | 0..* | PlanHosting | 1 | plan |
| asociación | SolicitudDominio | 0..* | Cliente | 1 | solicitante |
| asociación | SolicitudDominio | 0..1 | Dominio | 0..1 | dominioRegistrado |
| asociación | SolicitudEliminacion | 0..* | Cliente | 1 | solicitante |
| asociación | TarjetaCredito | 0..* | FranquiciaTarjeta | 1 | franquicia |
| asociación | Ticket | 0..* | Cliente | 1 | reportante |
| asociación | Ticket | 0..* | Empleado | 0..1 | atendidoPor |
| asociación | Ticket | 1 | EstadoTicket | 1 | contexto · estado |
| asociación | Ticket | 0..* | NivelSoporte | 1 | nivelActual |
| asociación | Ticket | 0..* | SitioWeb | 0..1 | sitioWeb |
| asociación | Usuario | 0..* | Rol | 1 | rol |
| asociación | Venta | 0..* | PlanHosting | 1 | plan |
| dependencia | AsignacionPermiso |  | AlcancePermiso |  |  |
| dependencia | Cargo |  | EstadoCargo |  |  |
| dependencia | Distribuidor |  | IteradorVentasPorEstado |  |  |
| dependencia | Dominio |  | TipoSolicitudDominio |  |  |
| dependencia | IteradorVentasPorEstado |  | EstadoVenta |  |  |
| dependencia | LoteMigracion |  | EstadoMigracion |  |  |
| dependencia | Rol |  | AlcancePermiso |  |  |
| dependencia | SolicitudDominio |  | EstadoSolicitudDominio |  |  |
| dependencia | SolicitudDominio |  | TipoSolicitudDominio |  |  |
| dependencia | SolicitudEliminacion |  | EstadoSolicitudEliminacion |  |  |
| dependencia | TokenSeguridad |  | TipoToken |  |  |
| dependencia | Usuario |  | EstadoCuenta |  |  |
| dependencia | Venta |  | EstadoVenta |  |  |
| generalización | AreaEmpleado |  | CatalogoBase |  |  |
| generalización | Cargo |  | EntidadBase |  |  |
| generalización | CatalogoBase |  | EntidadBase |  | {incomplete, disjoint} |
| generalización | CategoriaDistribuidor |  | CatalogoBase |  |  |
| generalización | ChequeComision |  | EntidadBase |  |  |
| generalización | Cliente |  | Pagador |  | {complete, disjoint} |
| generalización | Distribuidor |  | Pagador |  |  |
| generalización | Dominio |  | EntidadBase |  |  |
| generalización | Empleado |  | Persona |  |  |
| generalización | EstadoEnAtencion |  | EstadoTicket |  |  |
| generalización | EstadoNoResuelto |  | EstadoTicket |  |  |
| generalización | EstadoPendiente |  | EstadoTicket |  | {complete, disjoint} |
| generalización | EstadoResuelto |  | EstadoTicket |  |  |
| generalización | FranquiciaTarjeta |  | CatalogoBase |  |  |
| generalización | GrupoPermisos |  | Permiso |  |  |
| generalización | LoteMigracion |  | EntidadBase |  |  |
| generalización | ModuloSistema |  | CatalogoBase |  |  |
| generalización | NivelSoporte |  | CatalogoBase |  |  |
| generalización | OpcionDominio |  | EntidadBase |  |  |
| generalización | Pagador |  | Persona |  | {complete, disjoint} |
| generalización | ParametroSistema |  | CatalogoBase |  |  |
| generalización | PeriodoPago |  | CatalogoBase |  |  |
| generalización | Permiso |  | CatalogoBase |  |  |
| generalización | PermisoSimple |  | Permiso |  | {complete, disjoint} |
| generalización | Persona |  | EntidadBase |  |  |
| generalización | PlanHosting |  | CatalogoBase |  |  |
| generalización | RegistroMigrado |  | EntidadBase |  |  |
| generalización | Rol |  | CatalogoBase |  | {incomplete, disjoint} |
| generalización | SitioWeb |  | EntidadBase |  |  |
| generalización | SolicitudDominio |  | EntidadBase |  |  |
| generalización | SolicitudEliminacion |  | EntidadBase |  |  |
| generalización | TarjetaCredito |  | EntidadBase |  |  |
| generalización | Ticket |  | EntidadBase |  |  |
| generalización | TipoIdentificacion |  | CatalogoBase |  |  |
| generalización | TokenSeguridad |  | EntidadBase |  |  |
| generalización | Usuario |  | EntidadBase |  |  |
| generalización | Venta |  | EntidadBase |  |  |
| realización | IteradorVentasPorEstado |  | IteradorVentas |  |  |

## Diagrama de clases

```mermaid
classDiagram
    class AlcancePermiso {
        <<Enumeration>>
        PROPIO
        TODOS
    }
    class AsignacionPermiso {
        <<persistent>>
        alcance : String
        permiso : Permiso
        +permiteAccesoTotal()
    }
    class EstadoCuenta {
        <<Enumeration>>
        PENDIENTE_VERIFICACION
        ACTIVA
        BLOQUEADA
        INACTIVA
    }
    class GrupoPermisos {
        <<persistent>>
        hijos : Permiso
        +otorga()
        +obtenerOperaciones()
        +obtenerModulos()
        +agregar()
        +remover()
        +obtenerHijo()
        +contiene()
    }
    class ModuloSistema {
        <<persistent>>
        orden : Integer
        rutaVista : String
        casoDeUsoGestion : String
        +precedeA()
    }
    class ParametroSistema {
        <<persistent>>
        valor : String
        +comoEntero()
    }
    class Permiso {
        <<persistent>>
        modulo : ModuloSistema
        +otorga()
        +obtenerOperaciones()
        +obtenerModulos()
        +agregar()
        +remover()
        +obtenerHijo()
        +contiene()
    }
    class PermisoSimple {
        <<persistent>>
        codigoOperacion : String
        +otorga()
        +obtenerOperaciones()
        +obtenerModulos()
    }
    class Rol {
        <<persistent>>
        asignaciones : AsignacionPermiso
        +tienePermiso()
        +obtenerAlcance()
        +obtenerModulosHabilitados()
        +agregarPermiso()
        +obtenerPermisos()
    }
    class Sesion {
        fechaInicio : DateTime
        ultimaActividad : DateTime
        usuario : Usuario
        +estaVigente()
    }
    class TipoToken {
        <<Enumeration>>
        VERIFICACION_CORREO
        RECUPERACION_CREDENCIAL
    }
    class TokenSeguridad {
        <<persistent>>
        tipo : String
        codigoHash : String
        fechaEmision : DateTime
        fechaExpiracion : DateTime
        usado : Boolean
        enviosRealizados : Integer
        intentosFallidos : Integer
        +estaVigente()
        +coincide()
        +marcarUsado()
        +registrarEnvio()
        +superaMaximoEnvios()
        +registrarIntentoFallido()
        +superaMaximoIntentos()
        +intentosRestantes()
        +renovarCodigo()
        +esDeTipo()
        +hashDe()
    }
    class Usuario {
        <<persistent>>
        nombreUsuario : String
        hashCredencial : String
        sal : String
        estadoCuenta : String
        intentosFallidos : Integer
        fechaUltimoAcceso : DateTime
        rol : Rol
        tokens : TokenSeguridad
        +verificarCredencial()
        +estaHabilitado()
        +registrarIntentoFallido()
        +superaMaximoIntentos()
        +reiniciarIntentos()
        +bloquear()
        +activar()
        +emitirToken()
        +buscarTokenVigente()
        +removerTokensVencidos()
        +cambiarCredencial()
        +intentosRestantes()
        +registrarAcceso()
        +asignarRol()
        +cambiarNombreUsuario()
        +desactivar()
        +restaurarToken()
        +esNombreUsuarioValido()
        +esCredencialSegura()
        +mismoHashQue()
        +tieneNombreUsuario()
        +calcularHash()
    }
    class Cliente {
        <<persistent>>
        sitiosWeb : SitioWeb
        dominios : Dominio
        +tieneSitiosActivos()
        +agregarSitio()
        +agregarDominio()
        +verificarEstructuraEspecifica()
    }
    class Dominio {
        <<persistent>>
        url : String
        fechaRegistro : Date
        fechaVencimiento : Date
        origen : String
        +estaVigente()
    }
    class EstadoSolicitudEliminacion {
        <<Enumeration>>
        PENDIENTE
        ATENDIDA
        CANCELADA
    }
    class PeriodoPago {
        <<persistent>>
        numeroMeses : Integer
        porcentajeDescuento : Decimal
        +aplicarDescuento()
    }
    class PlanHosting {
        <<persistent>>
        precioMensual : Decimal
        +calcularValor()
    }
    class SitioWeb {
        <<persistent>>
        nombre : String
        activo : Boolean
        plan : PlanHosting
        periodoPago : PeriodoPago
        +calcularValorPeriodo()
        +estaActivo()
        +cambiarPlan()
    }
    class SolicitudEliminacion {
        <<persistent>>
        fechaSolicitud : DateTime
        estado : String
        fechaAtencion : DateTime
        solicitante : Cliente
        motivo : String
        +estaPendiente()
        +marcarAtendida()
        +cancelar()
    }
    class TipoSolicitudDominio {
        <<Enumeration>>
        REGISTRO
        TRANSFERENCIA
    }
    class AccesoDenegado {
        <<exception>>
    }
    class CatalogoBase {
        codigo : String
        nombre : String
        +tieneCodigo()
    }
    class CatalogoIncompleto {
        <<exception>>
    }
    class EntidadBase {
        id : Long
        +esLaMismaQue()
    }
    class ErrorAccesoDatos {
        <<exception>>
    }
    class TransicionNoPermitida {
        <<exception>>
    }
    class CategoriaDistribuidor {
        <<persistent>>
        porcentajeComision : Decimal
        ventasActivasMinimas : Integer
        ventasActivasMaximas : Integer
        +aplicaPara()
        +aplicarPorcentaje()
        +inicial()
    }
    class ChequeComision {
        <<fuera de alcance>>
        numero : String
        fechaEmision : Date
        valor : Decimal
        porcentajeAplicado : Decimal
        totalVentasBase : Decimal
        cantidadVentasActivas : Integer
        beneficiario : Distribuidor
        categoriaAplicada : CategoriaDistribuidor
        +validarValor()
    }
    class Distribuidor {
        <<persistent>>
        codigoDistribuidor : String
        categoria : CategoriaDistribuidor
        ventas : Venta
        +contarVentasActivas()
        +totalizarVentasActivas()
        +validarCodigoDistribuidor()
        +registrarVenta()
        +verificarEstructuraEspecifica()
        +obtenerVentasPorEstado()
        +cambiarCodigoDistribuidor()
        +tieneCodigoDistribuidor()
    }
    class EstadoVenta {
        <<fuera de alcance>>
        ACTIVA
        INACTIVA
    }
    class IteradorVentas {
        <<fuera de alcance>>
        +remover()
        +siguiente()
        +tieneSiguiente()
    }
    class IteradorVentasPorEstado {
        <<fuera de alcance>>
        contenedor : Distribuidor
        estadoFiltro : String
        posicion : Integer
        +remover()
        +siguiente()
        +tieneSiguiente()
    }
    class Venta {
        <<fuera de alcance>>
        fecha : Date
        valor : Decimal
        estado : String
        plan : PlanHosting
        +estaActiva()
    }
    class EstadoSolicitudDominio {
        <<Enumeration>>
        PENDIENTE
        ENVIADA
        REGISTRADA
        RECHAZADA
    }
    class OpcionDominio {
        <<persistent>>
        url : String
        prioridad : Integer
        valida : Boolean
        +validarFormatoUrl()
        +registrarValidez()
        +esValida()
    }
    class SolicitudDominio {
        <<persistent>>
        tipo : String
        fechaSolicitud : DateTime
        estado : String
        identificacionPropietario : String
        contenidoXml : String
        solicitante : Cliente
        opciones : OpcionDominio
        dominioRegistrado : Dominio
        +agregarOpcion()
        +validarCantidadOpciones()
        +marcarEnviada()
        +marcarRegistrada()
        +marcarRechazada()
        +esTransferencia()
        +validarIdentificacionPropietario()
        +opcionesDistintas()
        +erroresDeValidacion()
        +primeraOpcionValida()
    }
    class AreaEmpleado {
        <<persistent>>
        rolAsociado : Rol
        +esSoporteTecnico()
    }
    class Empleado {
        <<persistent>>
        codigoEmpleado : String
        area : AreaEmpleado
        nivelSoporte : NivelSoporte
        +validarCodigoEmpleado()
        +perteneceAArea()
        +verificarEstructuraEspecifica()
        +atiendeNivel()
        +cambiarDatosLaborales()
        +tieneCodigoEmpleado()
    }
    class EstadoMigracion {
        <<fuera de alcance>>
        EN_PROCESO
        COMPLETADA
        CON_ERRORES
    }
    class LoteMigracion {
        <<fuera de alcance>>
        fechaEjecucion : DateTime
        sistemaOrigen : String
        estado : String
        totalLeidos : Integer
        totalMigrados : Integer
        totalRechazados : Integer
        registros : RegistroMigrado
        +registrarResultado()
        +calcularPorcentajeExito()
        +estaCompleto()
        +finalizar()
    }
    class RegistroMigrado {
        <<fuera de alcance>>
        identificadorOrigen : String
        entidadDestino : String
        identificadorDestino : Long
        hashOrigen : String
        valido : Boolean
        observacion : String
        +verificarIntegridad()
        +marcarValido()
        +marcarInvalido()
    }
    class Cargo {
        <<persistent>>
        fecha : DateTime
        monto : Decimal
        motivo : String
        estado : String
        codigoAutorizacion : String
        pagador : Pagador
        tarjeta : TarjetaCredito
        cobrador : Persona
        +validarMonto()
        +aprobar()
        +rechazar()
        +estaAprobado()
    }
    class EstadoCargo {
        <<Enumeration>>
        PENDIENTE
        APROBADO
        RECHAZADO
    }
    class Direccion {
        <<DataType>>
        linea : String
        ciudad : String
        departamento : String
        pais : String
        codigoPostal : String
        +estaCompleta()
        +validarCodigoPostal()
    }
    class FranquiciaTarjeta {
        <<persistent>>
        longitudesNumero : Integer
        longitudCodigoSeguridad : Integer
        prefijos : String
        +admiteLongitud()
        +admitePrefijo()
        +admiteLongitudCodigo()
    }
    class InformeEstructura {
        errores : String
        +exigir()
        +sinErrores()
    }
    class Pagador {
        <<persistent>>
        tarjetas : TarjetaCredito
        +obtenerTarjetaPredeterminada()
        +agregarTarjeta()
        +establecerTarjetaPredeterminada()
        +restaurarTarjeta()
        +tieneTarjetas()
    }
    class Persona {
        <<persistent>>
        identificacion : String
        nombreCompleto : String
        correo : String
        telefono : String
        direccion : Direccion
        tipoIdentificacion : TipoIdentificacion
        cuenta : Usuario
        +validarIdentificacion()
        +validarFormatoCorreo()
        +validarFormatoTelefono()
        +tieneCamposObligatorios()
        +verificarEstructura()
        +verificarEstructuraEspecifica()
        +texto()
        +verificarEstructura()
        +validarNombreCompleto()
        +tieneNombreUsuario()
        +actualizarDatosPersonales()
        +tieneIdentificacion()
        +tieneCorreo()
        +esDuenaDe()
    }
    class TarjetaCredito {
        <<persistent>>
        numero : String
        nombreTitular : String
        mesVencimiento : Integer
        anioVencimiento : Integer
        esPredeterminada : Boolean
        cupoDisponible : Decimal
        franquicia : FranquiciaTarjeta
        +verificarNumeroDigitos()
        +verificarFranquicia()
        +verificarDigitoControl()
        +verificarCodigoSeguridad()
        +verificarVigencia()
        +verificarSaldo()
        +obtenerNumeroEnmascarado()
        +marcarPredeterminada()
        +tieneMismoNumeroQue()
        +desmarcarPredeterminada()
        +numeroSoloDigitos()
        +tieneMesVencimientoValido()
        +descontarCupo()
        +tieneTitular()
        +copia()
    }
    class TipoIdentificacion {
        <<persistent>>
        patronFormato : String
        longitudMinima : Integer
        longitudMaxima : Integer
        +validarFormato()
        +describirFormato()
    }
    class EstadoEnAtencion {
        +registrarSolucion()
        +registrarNoResuelto()
        +cambiarNivel()
        +permiteModificacion()
    }
    class EstadoNoResuelto {
        +cambiarNivel()
        +tomar()
        +permiteModificacion()
    }
    class EstadoPendiente {
        +cambiarNivel()
        +tomar()
        +permiteModificacion()
    }
    class EstadoResuelto {
    }
    class EstadoTicket {
        codigo : String
        contexto : Ticket
        +cambiarNivel()
        +registrarSolucion()
        +tomar()
        +registrarNoResuelto()
        +permiteModificacion()
        +estadoInicial()
        +noPermitida()
        +desdeCodigo()
    }
    class NivelSoporte {
        <<persistent>>
        numero : Integer
        +esSuperiorA()
    }
    class Ticket {
        <<persistent>>
        titulo : String
        detalleAcciones : String
        comportamientoAnomalo : String
        fechaIncidente : Date
        solucion : String
        fechaResolucion : DateTime
        reportante : Cliente
        sitioWeb : SitioWeb
        nivelActual : NivelSoporte
        atendidoPor : Empleado
        estado : EstadoTicket
        fechaCreacion : DateTime
        +cambiarNivel()
        +registrarSolucion()
        +tomar()
        +registrarNoResuelto()
        +permiteModificacion()
        +validarDatosObligatorios()
        +cambiarEstado()
        +liberar()
        +fijarNivel()
        +asignar()
        +fijarResultado()
        +reconstituir()
        +fechaIncidenteValida()
        +estaEnAtencionPor()
    }
    Rol "1" *-- "1..*" AsignacionPermiso
    Persona "1" *-- "0..1" Direccion
    Cliente "1" *-- "0..*" Dominio
    SolicitudDominio "1" *-- "1..3" OpcionDominio
    GrupoPermisos "0..*" o-- "1..*" Permiso
    LoteMigracion "1" *-- "0..*" RegistroMigrado
    Cliente "1" *-- "0..*" SitioWeb
    Pagador "1" *-- "0..*" TarjetaCredito
    Usuario "1" *-- "0..*" TokenSeguridad
    Distribuidor "1" *-- "0..*" Venta
    AreaEmpleado "0..*" --> "1" Rol
    AsignacionPermiso "0..*" --> "1" Permiso
    Cargo "0..*" --> "1" Pagador
    Cargo "0..*" --> "1" Persona
    Cargo "0..*" --> "1" TarjetaCredito
    ChequeComision "0..*" --> "1" CategoriaDistribuidor
    ChequeComision "0..*" --> "1" Distribuidor
    Distribuidor "0..*" --> "1" CategoriaDistribuidor
    Empleado "0..*" --> "1" AreaEmpleado
    Empleado "0..*" --> "0..1" NivelSoporte
    IteradorVentasPorEstado "0..*" --> "1" Distribuidor
    Permiso "0..*" --> "1" ModuloSistema
    Persona "0..*" --> "1" TipoIdentificacion
    Persona "1" --> "0..1" Usuario
    Sesion "0..*" --> "1" Usuario
    SitioWeb "0..*" --> "1" PeriodoPago
    SitioWeb "0..*" --> "1" PlanHosting
    SolicitudDominio "0..*" --> "1" Cliente
    SolicitudDominio "0..1" --> "0..1" Dominio
    SolicitudEliminacion "0..*" --> "1" Cliente
    TarjetaCredito "0..*" --> "1" FranquiciaTarjeta
    Ticket "0..*" --> "1" Cliente
    Ticket "0..*" --> "0..1" Empleado
    Ticket "1" --> "1" EstadoTicket
    Ticket "0..*" --> "1" NivelSoporte
    Ticket "0..*" --> "0..1" SitioWeb
    Usuario "0..*" --> "1" Rol
    Venta "0..*" --> "1" PlanHosting
    AsignacionPermiso ..> AlcancePermiso
    Cargo ..> EstadoCargo
    Distribuidor ..> IteradorVentasPorEstado
    Dominio ..> TipoSolicitudDominio
    IteradorVentasPorEstado ..> EstadoVenta
    LoteMigracion ..> EstadoMigracion
    Rol ..> AlcancePermiso
    SolicitudDominio ..> EstadoSolicitudDominio
    SolicitudDominio ..> TipoSolicitudDominio
    SolicitudEliminacion ..> EstadoSolicitudEliminacion
    TokenSeguridad ..> TipoToken
    Usuario ..> EstadoCuenta
    Venta ..> EstadoVenta
    CatalogoBase <|-- AreaEmpleado
    EntidadBase <|-- Cargo
    EntidadBase <|-- CatalogoBase
    CatalogoBase <|-- CategoriaDistribuidor
    EntidadBase <|-- ChequeComision
    Pagador <|-- Cliente
    Pagador <|-- Distribuidor
    EntidadBase <|-- Dominio
    Persona <|-- Empleado
    EstadoTicket <|-- EstadoEnAtencion
    EstadoTicket <|-- EstadoNoResuelto
    EstadoTicket <|-- EstadoPendiente
    EstadoTicket <|-- EstadoResuelto
    CatalogoBase <|-- FranquiciaTarjeta
    Permiso <|-- GrupoPermisos
    EntidadBase <|-- LoteMigracion
    CatalogoBase <|-- ModuloSistema
    CatalogoBase <|-- NivelSoporte
    EntidadBase <|-- OpcionDominio
    Persona <|-- Pagador
    CatalogoBase <|-- ParametroSistema
    CatalogoBase <|-- PeriodoPago
    CatalogoBase <|-- Permiso
    Permiso <|-- PermisoSimple
    EntidadBase <|-- Persona
    CatalogoBase <|-- PlanHosting
    EntidadBase <|-- RegistroMigrado
    CatalogoBase <|-- Rol
    EntidadBase <|-- SitioWeb
    EntidadBase <|-- SolicitudDominio
    EntidadBase <|-- SolicitudEliminacion
    EntidadBase <|-- TarjetaCredito
    EntidadBase <|-- Ticket
    CatalogoBase <|-- TipoIdentificacion
    EntidadBase <|-- TokenSeguridad
    EntidadBase <|-- Usuario
    EntidadBase <|-- Venta
    IteradorVentas <|.. IteradorVentasPorEstado
```
