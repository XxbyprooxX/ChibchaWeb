# Plan CU-ACC-002 Iniciar Sesión

**Estado:** propuesta, pendiente de aprobación (CLAUDE.md §7.3: cambia el dominio y toca más de 5 archivos).

## 1. Qué se construye

ACC-002 extiende a ACC-001 (punto de extensión "Iniciar sesión"); RF-29 y RF-31. Precondición del modelo (nota
vinculada): el usuario ya tiene un perfil. El modelo v15 lo reparte así, siguiendo ADR-005
(GUI → Capa de Servicios → Modelo de dominio → Base de datos):

- **Capa de Servicios:** `ServicioAutenticacion.iniciarSesion(nombreUsuario, credencial): Sesion` y
  `cargarInterfaz(sesion): ModuloSistema[*]` → interactor `IniciarSesion`, que autentica y devuelve la sesión con
  los módulos habilitados en orden (FP del DA: "Cargar perfil y rol" → "Mostrar ventana principal con los módulos
  habilitados según el rol").
- **Modelo de dominio:** `Usuario` (hash con sal, RNF-07; estado de la cuenta; control de intentos),
  `Rol` con sus permisos por el patrón **Composite** (Kuchana, Design Approach II): `Permiso` (Component),
  `PermisoSimple` (Leaf), `GrupoPermisos` (Composite), `AsignacionPermiso` (alcance) y `ModuloSistema`;
  `ParametroSistema` (máximo de intentos como dato) y `Sesion` (no se persiste).
- **Repository:** `IRepositorioUsuarios.buscarPorNombreUsuario/guardar`, `IRepositorioParametros.buscarPorCodigo`,
  `IRepositorioPersonas.buscarPorCuenta`.
- **Base de datos:** implementaciones JPA (usuario con hash, sal, estado, intentos y rol; rol, permiso con tabla
  única SIMPLE/GRUPO, asignación, módulo, parámetro) y pruebas contra PostgreSQL.

## 2. Flujos derivados de DA-ACC-002 (ADR-004) y ramas de DS-ACC-002

| ID | Rama | Resultado |
|---|---|---|
| CU-ACC-002/FP | ¿Credenciales válidas? = Sí | Reinicia intentos, registra el último acceso, crea la Sesion y devuelve persona, rol y módulos en orden |
| CU-ACC-002/FE-1 | ¿Credenciales válidas? = No (usuario inexistente o hash distinto) | "Usuario o contraseña incorrectos. Intentos restantes: n" y vuelve a pedir credenciales |
| CU-ACC-002/FE-1 (DS `alt`) | al llegar al máximo de intentos | Bloquea la cuenta: "Se superó el número máximo de intentos. La cuenta ha sido bloqueada." |
| CU-ACC-002/FE-1 (DS `break`) | cuenta BLOQUEADA / INACTIVA | Mensajes de la GUI, sin sumar intentos |
| CU-ACC-002/FE-2 | evento "Error al conectar a la base de datos" | Mensaje de error de BD y vuelve a la pantalla de inicio |

Los campos vacíos (primer `break` del DS) los valida la pantalla, como hoy.

## 3. Decisiones que necesito (registradas en `docs/modelo/discrepancias.md`)

1. **Módulos según el rol (RF-31).** Hoy la GUI los decide con una lista fija por rol (`Modulo.permite`). El
   modelo los obtiene del Composite de permisos del Rol. **Propuesta:** migrarlo ya (es parte del FP): la ventana
   principal muestra los módulos que devuelve `IniciarSesion`. Los permisos de cada rol se siembran con la misma
   tabla rol → módulos de la GUI, así que lo que ve cada usuario no cambia.
2. **Cuentas PENDIENTE_VERIFICACION.** El modelo solo deja entrar a cuentas ACTIVA (`estaHabilitado()`); la GUI
   también deja entrar a las pendientes de verificar el correo. **Propuesta:** seguir el modelo y mostrar
   "La cuenta aún no ha verificado su correo electrónico." Hoy no hay cuentas sembradas en ese estado.
3. **Función de hash.** El modelo y la GUI usan SHA-256. **Propuesta:** SHA-256(sal + credencial) como dice el
   modelo (con sal vacía coincide con los hashes de la GUI, así la transición no rompe las cuentas de
   demostración). Alternativa más robusta sin dependencias nuevas: PBKDF2 de la JDK (exige una v16 del modelo).

## 4. Archivos por capa (≈ 35)

- **domain:** `Usuario` (ampliado), `EstadoCuenta`, `Rol` (ampliado), `Permiso`, `PermisoSimple`, `GrupoPermisos`,
  `AsignacionPermiso`, `AlcancePermiso`, `ModuloSistema`, `ParametroSistema`, `Sesion`; Repository
  `IRepositorioUsuarios` (ampliado), `IRepositorioParametros`, `IRepositorioPersonas.buscarPorCuenta`;
  excepción `CredencialesInvalidas` no: los resultados son explícitos (DTO), como en ACC-005.
- **application:** `IniciarSesion` (interactor), `ResultadoInicioSesion` y `ModuloHabilitado` (DTO); usa `Reloj`.
- **infrastructure:** entidades y repositorios JPA de usuario, rol/permisos, módulo y parámetro.
- **transicion:** el puente sobre el almacén de la GUI suma usuarios (lectura y escritura de intentos/estado),
  roles con permisos sembrados y el parámetro `MAX_INTENTOS_SESION` = 5.
- **presentation:** `IniciarSesionControlador` (implementa `PuertoIniciarSesion`; deja la sesión de la GUI lista
  para los CU aún simulados) y `PanelAplicacion`/`BarraLateral` toman los módulos de la sesión, no de `Modulo.permite`.

## 5. Tests

- `acceptance/CuAcc002IniciarSesionTest`: `cuAcc002_fp_…` (intentos en 0, último acceso, módulos del rol en
  orden), `cuAcc002_fe1_credencialInvalida`, `cuAcc002_fe1_usuarioInexistente`, `cuAcc002_fe1_bloqueaAlMaximo`,
  `cuAcc002_fe1_cuentaBloqueada`, `cuAcc002_fe1_cuentaInactiva`, `cuAcc002_fe2_errorBaseDatos`.
- `unit/domain`: hash con sal (dos usuarios con la misma clave tienen hashes distintos), control de intentos y
  bloqueo; Composite (`otorga`, `obtenerModulos` de un grupo anidado; el Leaf rechaza `agregar`); contrato LSP de
  `Permiso` contra `PermisoSimple` y `GrupoPermisos` en lo que comparten.
- `integration`: camino de la GUI con las cuentas de demostración (cada rol ve los mismos módulos que hoy) y
  repositorios JPA contra PostgreSQL.
- Capturas de ACC-002 y del inicio de cada rol comparadas con las actuales.
