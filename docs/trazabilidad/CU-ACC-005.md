# Trazabilidad CU-ACC-005 Validar Datos

Estado: **implementado**. Las diferencias D1–D11 están decididas (D6 con (a): código ajustado; el resto (b)) y el código coincide con la especificación v16 [`DS-ACC-005-Validar-Datos.md`](../modelo-v16/DS-ACC-005-Validar-Datos.md), Dibujado en el .qea v16 el 2026-12-02 desde el código ([`DS-ACC-005`](../modelo-v16/modelo/secuencia/DS-ACC-005-validar-datos.md); desde el 2026-12-03 un solo diagrama en UML 2.x, con try/catch en marcos y `ref` con gates), pendiente de la revisión del usuario en EA.

Cadena CU → DA → DS → código → test (ADR-006). DS-ACC-005 salió por ingeniería inversa de la GUI heredada
(`ValidadorDatos`); el código nuevo sigue el orden de capas de ADR-005. La columna **Estado** indica si el mensaje
del DS coincide literalmente con el código (✓), si difiere (Δ, ver la diferencia D-n abajo) o si el paso no tiene
mensaje en el DS (—).

## Matriz

| Paso de DA-ACC-005 | Mensaje(s) de DS-ACC-005 | Código (clase.método) | Test | Estado |
|---|---|---|---|---|
| Entrada `datosRegistro` (parámetro de actividad) | 1 `crearPerfilPanel → servicio: validar(datos, Rol.CLIENTE, null)` | `CrearPerfilPanel.confirmar` → `PuertoCrearPerfil.validar` → `ValidarDatosControlador.validar` → `ValidacionMapper.aSolicitud` | `ValidarDatosDesdeLaGuiTest.*` | ✓ v16 (D1) |
| — | 2 `servicio → validador: validar(d, rol, excluir)` | `ServicioValidarDatos.validarDatos(SolicitudValidacion)` | `CuAcc005ValidarDatosTest.*` | ✓ v16 (D1) |
| (preparación, sin nodo en el DA) | — | `EnsambladorPersona.ensamblar` → `IRepositorioPersonas.buscarPorId`, Repository de catálogos | `cuAcc005_fe2_alModificarNoSeCuentaASiMisma` | ✓ v16 (D4) |
| 2 Verificar estructura de los datos según el rol | 3–29 (`errores` + regex en `ValidadorDatos`, `tipoIdentificacion.esValida`, `rol == CLIENTE`, `rol.esEmpleado()`) | `Persona.verificarEstructura(InformeEstructura)` (Template Method) → `validarIdentificacion` → `TipoIdentificacion.validarFormato`, `validarNombreCompleto`, `validarFormatoCorreo`, `validarFormatoTelefono`, `verificarEstructuraEspecifica` (Cliente/Empleado/Distribuidor); `Usuario.esNombreUsuarioValido`, `Usuario.esCredencialSegura` | `PersonaContratoTest.*`, `cuAcc005_fe1_*` | ✓ v16 (D2, D3, D8, D10) |
| 3 ¿Estructura de datos válida? / 4 Asignar resultado: estructura no válida | 30–34 `errores.isEmpty()`, `«create» ResultadoValidacion(ESTRUCTURA_NO_VALIDA)` | `ValidarDatos.validar` (rama FE-1) → `new ResultadoValidacion(ESTRUCTURA_NO_VALIDA, …)` | `cuAcc005_fe1_estructuraNoValida`, `cuAcc005_fe1_estructuraSegunElRol`, `cuAcc005_fe1_contrasenaDebilOSinConfirmar`, `cuAcc005_fe1_tarjetaDiligenciadaSinFranquicia` | ✓ / Δ D6 |
| Evento "Error al conectar a la base de datos" → 18 Asignar resultado: error de conexión | 35–42 `almacen.verificarConexion`, `«create» ExcepcionBaseDatos`, `ResultadoValidacion(ERROR_CONEXION_BD)` | Repository lanza `ErrorAccesoDatos` → `ServicioValidarDatos.validarDatos` (catch) → `ResultadoValidacion(ERROR_CONEXION_BD)` | `cuAcc005_fe4_errorConexionBaseDatos`, `cuAcc005_fe4_simulacionDeErrorDeBaseDeDatos`, `RepositoriosJpaTest.cuAcc005_fe4_*` | ✓ v16 (D4) |
| 5 Verificar que los datos no estén en la base de datos | 43–60 `todasLasPersonas()` + `loop` sobre personas, empleados y distribuidores con `p != excluir` | `ValidarDatos.verificarNoRegistrado` → `IRepositorioPersonas.existeIdentificacion/existeCorreo/existeCodigoEmpleado/existeCodigoDistribuidor`, `IRepositorioUsuarios.existeNombreUsuario` (solo los datos que cambian) | `cuAcc005_fe2_*`, `RepositoriosJpaTest.consultasDeExistenciaDeAcc005` | ✓ v16 (D5) |
| 7 ¿Datos ya registrados? / 9 Asignar resultado: datos ya registrados | 61–65 `duplicados.isEmpty()`, `ResultadoValidacion(DATOS_YA_REGISTRADOS)` | `ValidarDatos.validar` (rama FE-2) | `cuAcc005_fe2_datosYaRegistrados`, `cuAcc005_fe2_usuarioYCodigosDeEmpleadoYDistribuidorRepetidos`, `cuAcc005_fe2_alModificar*` | ✓ |
| 10 Verificar si el usuario es Cliente / 12 ¿Es Cliente? | 66 `opt [rol == Rol.CLIENTE && d.incluyeTarjeta]` | `ValidarDatos.esCliente(solicitud)` y `candidata.tarjetaNueva() != null` | `cuAcc005_fa1_*` | ✓ |
| 13 Verificar datos de la Tarjeta de Crédito | 66–74… `validarTarjeta(d)`, `franquicia.longitudValida`, `franquicia.prefijoValido`, `luhn` | `ServicioValidarDatos.verificarTarjeta` → `TarjetaCredito.numeroSoloDigitos/verificarNumeroDigitos/verificarFranquicia/verificarDigitoControl/tieneTitular/tieneMesVencimientoValido/verificarVigencia/verificarCodigoSeguridad` → `IPasarelaPago.validarTarjeta` | `VerificarTarjetaTest.*`, `TarjetaCreditoTest.*` | ✓ v16 (D7, D9) |
| 15 ¿Tarjeta válida? / 17 Asignar resultado: tarjeta no válida | `return "…"` en `validarTarjeta` → `ResultadoValidacion(TARJETA_NO_VALIDA)` | `ServicioValidarDatos.rechazo` | `cuAcc005_fe3_*` | ✓ |
| 16 Asignar resultado: datos válidos / 8 Retornar resultado (salida `datosValidos`) | `ResultadoValidacion.valido()` y retornos 33/34 | `ResultadoValidacion.datosValidos()` → `ValidacionMapper.aPantalla` | `cuAcc005_fp_*`, `cuAcc005_fa1_*` | ✓ |
| Almacenes «datastore» Usuario, Cliente, Empleado, Distribuidor | `almacen : AlmacenDatos` | `IRepositorioUsuarios`, `IRepositorioPersonas` (JPA: `RepositorioUsuariosJpa`, `RepositorioPersonasJpa`; transición: `RepositoriosAlmacenGui`) | `RepositoriosJpaTest.*` | ✓ v16 (D1) |

## Diferencias DS-ACC-005 ↔ código (propuesta (a) ajustar el código o (b) actualizar el DS en la v16)

| ID | Diferencia | Propuesta | Decisión (2026-11-30) |
|---|---|---|---|
| D1 | Líneas de vida: el DS tiene `CrearPerfilPanel → ServicioPerfiles → ValidadorDatos → AlmacenDatos`; el código tiene `CrearPerfilPanel → ValidarDatosControlador → ValidarDatos (Capa de Servicios) → Persona/Usuario/TarjetaCredito (dominio) → Repository → JPA`. | **(b)** ADR-005 exige pasar por la Capa de Servicios y el dominio. | **(b)** DS en la v16 |
| D2 | El DS valida cada campo con expresiones regulares dentro de `ValidadorDatos` y una lista `errores`; el código usa el método plantilla `Persona.verificarEstructura` del modelo y un `InformeEstructura`. | **(b)** Template Method es del modelo estructural v15 (prioridad 2 sobre el DS). | **(b)** DS en la v16 |
| D3 | El DS ramifica por `rol == Rol.CLIENTE` y `rol.esEmpleado()`; el código usa el polimorfismo de `verificarEstructuraEspecifica` (OCP). | **(b)** | **(b)** DS en la v16 |
| D4 | El DS llama a `almacen.verificarConexion()` justo antes de buscar duplicados; en el código cualquier acceso a un Repository (incluidos los catálogos y `buscarPorId`, que ocurren antes de la estructura) puede interrumpir con `ErrorAccesoDatos`. | **(b)** La región interrumpible cubre todo acceso a datos; el DS v16 debe mostrar los Repository. | **(b)** DS en la v16 |
| D5 | El DS recorre todas las personas en un `loop` y excluye la persona modificada (`p != excluir`); el código consulta `existe…` en los Repository (como `verificarNoRegistrado` del modelo) y solo para los datos que cambiaron. | **(b)** | **(b)** DS en la v16 |
| D6 | Tarjeta diligenciada sin franquicia: el DS devuelve `TARJETA_NO_VALIDA` ("Seleccione la franquicia…" dentro de `validarTarjeta`); el código devuelve `ESTRUCTURA_NO_VALIDA` con el mismo mensaje. | **(a)** Ajustar el código para devolver `TARJETA_NO_VALIDA`, como el DS. | **(a)** código ajustado |
| D7 | El DS verifica la tarjeta dentro de `ValidadorDatos.validarTarjeta` y `luhn`; el código lo hace en `ServicioValidarDatos` (ServicioVerificacionTarjeta del modelo) con las operaciones atómicas de `TarjetaCredito` y valida al final ante la franquicia por `IPasarelaPago` (Adapter). | **(b)** | **(b)** DS en la v16 |
| D8 | Orden de los mensajes de estructura: el DS añade usuario y contraseña antes de las reglas por rol; el código añade primero el paso específico del rol. | **(a)** posible (evaluar las reglas de la cuenta antes del paso específico) o **(b)**; recomiendo (b). | **(b)** DS en la v16 |
| D9 | Textos abreviados en el DS ("…corresponde a la franquicia."); el código (como la GUI real) dice el nombre de la franquicia ("…corresponde a VISA."). | **(b)** | **(b)** DS en la v16 |
| D10 | El DS llama `tipoIdentificacion.esValida(...)` (nombre de la GUI); el código llama `TipoIdentificacion.validarFormato(...)` (nombre del modelo estructural). | **(b)** | **(b)** DS en la v16 |
| D11 | DS-ACC-004/006: `VerificacionCorreoDialog` crea `ServicioVerificacionCorreo` con «create»; desde la fase 2 lo recibe ya creado (ADR-003). | **(b)** (o (a) cuando se migre ACC-006, si se decide crearlo dentro del diálogo a través de una fábrica). | **(b)** DS en la v16 |

## Cambios 2026-12-01 (auditoría y modelo v16)

- `ValidarDatos` informa un catálogo de categorías incompleto como error de datos (FE-4) en lugar de dejar escapar `CatalogoIncompleto`; test `cuAcc005_fe4_sinCategoriasDeDistribuidorSaleComoErrorDeDatosSinExcepcion`.
- Ramas del DA cubiertas en `app/src/test/resources/trazabilidad/ramas-da.tsv` (`ConformidadDiagramasActividadesTest`).
