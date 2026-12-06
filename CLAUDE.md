# CLAUDE.md — ChibchaWeb

> Instrucciones permanentes para Claude en este repositorio. Léelas completas antes de cualquier tarea.
> Configurado el 2026-11-29 (stack: `docs/adr/ADR-001`, IDs: `docs/adr/ADR-002`).

---

## 1. Contexto del proyecto

- **Descripción:** Sistema de gestión de ChibchaWeb, empresa de hosting y registro de dominios: perfiles de clientes, distribuidores y empleados; cobro con tarjeta de crédito; solicitud de dominios a un registrador externo (XML); comisiones de distribuidores (Básico/Premium); tickets de soporte técnico por niveles, y migración del sistema anterior.
- **Curso / contexto:** Proyecto de Ingeniería de Software.
- **Interfaz:** la GUI Swing de `chibchaweb-gui` se conserva tal como se presentó, en `vista` (ADR-003, ADR-007, `docs/plan-migracion-gui.md`). Ejecutar: `.\gradlew.bat run`.
- **Alcance:** solo se implementan los **31 CU de la cláusula primera** de `contrato_casos_de_uso.pdf` (ACC-001…006, CLI-001…004, EMP-001…004, DIST-001…004, CONS-001…004, DOM-001, DOM-002, PAG-001, PAG-002 y TCK-001…005). DIST-005, DIST-006, DIST-007, DOM-003 y MIG-001…003 quedan fuera (cláusula segunda); ver `docs/trazabilidad.md`.
- **Lenguaje y framework:** Java 25 (toolchain Gradle 25) + JPA/Hibernate ORM 7.4 sin Spring; build con Gradle 9.9.3 (wrapper); pruebas con JUnit Jupiter 6.
- **Base de datos:** PostgreSQL 17 en Docker (contenedor `chibchaweb-db`, BD `chibchaweb`, puerto 5432). Desde ACC-004 la app usa el esquema `chibchaweb` para los CU migrados y carga los datos iniciales al arrancar (`docker start chibchaweb-db` antes de `.\gradlew.bat run`).
- **Idioma del código:** español. Los nombres del dominio se escriben **igual que en el modelo UML**.
- **Modelo fuente:** `docs/modelo/fuente/Nuevo_Modelado_and-CL_29_11_2026_v15.qea` (Enterprise Architect).

### Comandos

| Acción | Comando |
|---|---|
| Instalar dependencias | `.\gradlew.bat build -x test` (Gradle descarga las dependencias) |
| Compilar | `.\gradlew.bat build` |
| Ejecutar tests | `docker start chibchaweb-db` y luego `.\gradlew.bat test` (sin PostgreSQL las pruebas de integración fallan; `-Dchibchaweb.requiereBD=false` las salta a propósito) |
| Tests de un caso de uso | `.\gradlew.bat test --tests "*CuAcc002*"` |
| Lint / formato | _no configurado todavía_ (proponer Spotless o Checkstyle y pedir aprobación) |
| Regenerar modelo desde EA | `python scripts/ea_export.py docs/modelo/fuente/Nuevo_Modelado_and-CL_29_11_2026_v15.qea` |
| Generar el `.qea` v16 desde el código | ver `docs/modelo-v16/README.md` (`scripts/VolcarCodigo.java` + `scripts/generar_qea_v16.py`; nunca sobre la v15) |
| Dibujar los DS en el `.qea` v16 | ver `docs/modelo-v16/README.md` (`scripts/generar_ds_v16.py`; DS-ACC-001 es la base «Iniciar aplicación») |
| DS básicos en el `.qea` v18 | ver `docs/modelo-v18/README.md` (`scripts/generar_ds_basicos.py`, ADR-009: flujo principal, solo rectángulos de activación) |
| Base de datos (Docker) | `docker start chibchaweb-db` |
| Actualizar grafo | `graphify update .` |

---

## 2. Fuente de verdad

El **modelo UML de Enterprise Architect es la fuente de verdad de los requisitos**. El código implementa el modelo; no al revés.

Prioridad cuando hay dudas:

1. Casos de uso (qué debe hacer el sistema y para quién).
2. Modelo de dominio (qué conceptos existen y cómo se relacionan).
3. Diagramas de secuencia (quién colabora con quién y en qué orden).
4. Diagramas de actividades (la lógica paso a paso y sus decisiones).
5. Decisiones registradas en `docs/adr/`.

### Dónde está el modelo en texto

El `.qea` es binario; trabaja con su versión exportada (se regenera con el script de la tabla de comandos):

```
docs/modelo/
├── fuente/                 # Copia del .qea (SOLO LECTURA, nunca modificar)
├── indice.md               # Índice de todos los artefactos con sus IDs
├── ids.json                # Mapa ea_guid → ID estable (no editar a mano)
├── casos-de-uso/CU-XXX-*.md
├── dominio.md              # Clases, atributos, operaciones, asociaciones
├── secuencia/DS-XXX-*.md
├── actividades/DA-XXX-*.md
└── discrepancias.md        # Huecos o contradicciones encontradas en el modelo
```

Si existe el servidor MCP `enterprise-architect`, puedes usarlo para consultar el modelo directamente; si su respuesta difiere de `docs/modelo/`, regenera la exportación y avisa.

### Regla de oro

**Nunca inventes requisitos.** Si el modelo está incompleto, es ambiguo o se contradice:
1. No adivines.
2. Registra el problema en `docs/modelo/discrepancias.md` (fecha, artefacto, descripción, propuesta).
3. Pregúntame antes de seguir con esa parte.

---

## 3. Convención de identificadores

| Artefacto UML | Prefijo | Ejemplo |
|---|---|---|
| Caso de uso | `CU-` | `CU-003 Registrar pedido` |
| Flujo principal | `FP` | `CU-003/FP` |
| Flujo alterno | `FA-n` | `CU-003/FA-1` |
| Flujo de excepción | `FE-n` | `CU-003/FE-2` |
| Diagrama de secuencia | `DS-` | `DS-003` (mismo número que su CU cuando aplica) |
| Diagrama de actividades | `DA-` | `DA-003` |
| Clase del dominio | nombre exacto | `Pedido`, `LineaPedido` |
| Requisito no funcional | `RNF-` | `RNF-002 Tiempo de respuesta < 2 s` |

Los IDs son estables: salen de `docs/modelo/ids.json`. Nunca renumeres.

**Flujos (ADR-004):** el modelo no tiene escenarios; los flujos de cada CU se derivan de su diagrama de actividades. FP = camino principal hasta el éxito; FA-n = otra rama de decisión que termina de forma válida; FE-n = rama que termina en error o evento de interrupción.

**En este proyecto** el modelo ya numera sus CU por módulo (`ACC`, `CLI`, `CONS`, `DIST`, `DOM`, `EMP`, `MIG`, `PAG`, `TCK`), así que el ID es `CU-<código>`: `CU-ACC-002`, `CU-ACC-002/FA-1`, `DS-ACC-002`, `DA-ACC-002`. Los requisitos funcionales conservan su código (`RF-29`). Los nombres en Java siguen ese patrón: `CuAcc002IniciarSesionTest` y `cuAcc002_fa1_...`. Ver ADR-002.

---

## 4. Arquitectura limpia

### 4.1 Capas y regla de dependencia

Estructura MVC (ADR-007) con las tres capas de Fowler dentro del modelo (ADR-008): **vista** (Swing) → **controlador** →
**modelo** (`modelo.servicios` = Capa de Servicios, con sus Gateway externos en `modelo.servicios.integracion`;
`modelo.dominio` = Modelo de negocio; `modelo.persistencia` = JPA/PostgreSQL y contingencia).

```
   vista  ──►  controlador  ──►  modelo.servicios  ──►  modelo.dominio
          modelo.persistencia, modelo.servicios.integracion  ──►  modelo.dominio (y puertos de modelo.servicios)
```

- Las dependencias **solo apuntan hacia adentro** (hacia `modelo.dominio`).
- `modelo.dominio` no importa nada de las otras capas ni de frameworks (ORM, web, etc.).
- `modelo.servicios` conoce `modelo.dominio` y define **puertos** (interfaces); no conoce implementaciones concretas.
- `vista` y `controlador` (entrada) y `modelo.persistencia` y `modelo.servicios.integracion` (salida) son **adaptadores**; el resto de `modelo.servicios` no importa `modelo.servicios.integracion`.
- Solo el **composition root** (`edu.udistrital.ChibchaWeb.App`) crea las implementaciones concretas y las inyecta.

### 4.1.1 Orden estricto de capas (ADR-005, regla del equipo)

**GUI → Capa de Servicios → Modelo de dominio → Base de datos.** Nunca se salta una capa:
- La `vista` solo usa el `controlador` (sus puertos y modelos de pantalla); el `controlador` solo llama a `modelo.servicios`; nunca importan `modelo.dominio`, `modelo.persistencia` ni `modelo.servicios.integracion`.
- La Capa de Servicios (Fowler, Service Layer) orquesta: obtiene y guarda los objetos del dominio por las interfaces Repository del dominio; no usa JPA ni contiene reglas que son de una entidad.
- El Modelo de dominio (Fowler, Domain Model) tiene las reglas y define los Repository; no conoce la base de datos.
- `modelo.persistencia` implementa los Repository con JPA sobre PostgreSQL y depende solo de `modelo.dominio`. Los sistemas externos se alcanzan con Adapter/Gateway desde la Capa de Servicios.
- Patrones según el modelo v15: Gamma et al. como origen y Kuchana para la estructura (Composite, State, Template Method, Adapter, Iterator, Proxy de protección, Strategy). Unit of Work, Data Mapper e Identity Map no se usan (los cubre JPA).
- La prueba `ArquitecturaCapasTest` falla si algún paquete importa una capa que no le corresponde.

### 4.1.2 Trazabilidad DS = código (ADR-006, regla del equipo)

- **Regla permanente:** trazabilidad en todo momento, con matriz por CU en `docs/trazabilidad/CU-XXX.md`:
  - CU con DS (ACC-002, ACC-004, ACC-005 y ACC-006 por decisión del profesor, ACC-001 como diagrama base «Iniciar aplicación» por decisión del usuario, 2026-12-02, y ACC-003 y CLI-002 por decisión del usuario, 2026-12-03: los 5 DS de la entrega son ACC-001, ACC-002, ACC-003, ACC-004 y CLI-002, porque ACC-005 y ACC-006 son «include» y no cuentan): **CU → DA → DS → código → test**.
  - Resto: **CU → DA → modelo de dominio → código → test** (sin DS ni especificación v16); el código cumple el CU y el DA y usa las clases, atributos y operaciones del dominio con sus nombres.
- El diagrama de secuencia representa el código **literalmente**: cada lifeline es una clase real y cada mensaje una llamada real, con el mismo nombre, el mismo orden y los mismos fragmentos `alt`/`opt`/`loop`/`ref`.
- Cada diferencia DS ↔ código se registra con su salida (a) ajustar el código o (b) actualizar el DS en la v16; decide el equipo. Un CU no está "hecho" con diferencias abiertas.

### 4.2 Estructura de carpetas

```
src/
├── domain/
│   ├── entities/          # Entidades y agregados (del modelo de dominio)
│   ├── value_objects/     # Objetos valor (inmutables, validan su invariante)
│   ├── services/          # Servicios de dominio (reglas que no pertenecen a una sola entidad)
│   ├── events/            # Eventos de dominio
│   ├── exceptions/        # Errores de negocio
│   └── repositories/      # Interfaces de repositorio (puertos), una por agregado
├── application/
│   ├── use_cases/         # Un interactor por caso de uso: CU-003 → RegistrarPedido
│   ├── dto/               # Datos de entrada/salida de cada caso de uso
│   └── ports/             # Puertos de salida (notificaciones, pagos, reloj, etc.)
├── infrastructure/
│   ├── persistence/       # Implementación de repositorios, mapeo ORM
│   ├── external/          # Clientes de sistemas externos (actores no humanos)
│   └── config/
├── presentation/
│   ├── controllers/       # API / vistas / CLI: adaptadores de entrada por actor
│   └── mappers/           # Request/Response ↔ DTO
└── App.java              # Composition root
tests/
├── unit/domain/
├── unit/application/
├── integration/
└── acceptance/            # Un archivo por caso de uso: CuAcc002IniciarSesionTest.java
docs/
├── modelo/
├── trazabilidad.md
└── adr/                   # Decisiones de arquitectura (ADR-001-*.md)
scripts/
└── ea_export.py
```

**En este proyecto (Java):** el código vive en `app/src/main/java/edu/udistrital/ChibchaWeb/` y los tests en `app/src/test/java/edu/udistrital/ChibchaWeb/`. Los paquetes (MVC, ADR-007) son `edu.udistrital.ChibchaWeb.vista.{vistas, componentes, principal, navegacion, tema}`, `...controlador` (controladores) con `...controlador.{puertos, mappers, simulado}`, `...modelo.servicios.{usecases, dto, ports, integracion}`, `...modelo.dominio.{entities, valueobjects, services, events, exceptions, repositories}` y `...modelo.persistencia.{config, entidades, contingencia}` (ADR-008: una carpeta por capa de Fowler); el puente temporal es `...transicion` (ADR-003); los tests van en `...unit.domain`, `...unit.application`, `...integration` y `...acceptance`. `docs/`, `scripts/` y `graphify-out/` están en la raíz.

### 4.3 De UML a código

| Elemento UML | Dónde vive en el código | Regla |
|---|---|---|
| **Caso de uso** | `modelo/servicios/usecases/` | Una clase interactor por CU, con un único método público (`ejecutar`/`execute`). Nombre = verbo + objeto del CU. |
| Flujo principal / alterno / excepción | Ramas del interactor + tests | Cada flujo tiene al menos un test de aceptación. Las excepciones del CU son excepciones de dominio o resultados explícitos. |
| Precondiciones | Validación al inicio del interactor | Si no se cumplen → error de dominio con mensaje claro. |
| Postcondiciones | Aserciones de los tests | Todo test de aceptación verifica las postcondiciones. |
| `<<include>>` | Otro interactor o servicio reutilizado | Se inyecta; no se copia código. |
| `<<extend>>` | Punto de extensión explícito (estrategia, evento o flag del DTO) | El CU base no depende del que lo extiende. |
| **Actor humano** | `controlador/` | Un adaptador de entrada por actor o rol; los permisos del actor se aplican aquí. |
| **Actor sistema externo** | Puerto en `modelo/servicios/ports/` + adaptador en `modelo/servicios/integracion/` | El dominio nunca llama a un sistema externo directamente. |
| **Clase del modelo de dominio** | `modelo/dominio/entities/` o `modelo/dominio/valueobjects/` | Mismo nombre, atributos y tipos que el modelo. Sin anotaciones de framework en el dominio: JPA/Hibernate solo en `infrastructure.persistence` (ADR-001). |
| Atributo | Campo privado + comportamiento | Nada de getters/setters vacíos por defecto: expón comportamiento (`pedido.agregarLinea(...)`), no datos. |
| Operación | Método de la entidad | Si la operación del modelo involucra varias entidades → servicio de dominio. |
| Asociación / multiplicidad | Referencias o colecciones | Respeta la multiplicidad: `1` = obligatorio en el constructor, `0..1` = opcional explícito, `*` = colección encapsulada. |
| Composición | Agregado | La raíz del agregado controla el ciclo de vida de sus partes; un repositorio por raíz. |
| Generalización | Herencia o interfaz | Solo si la relación "es-un" cumple LSP (ver 5.3). |
| **Diagrama de secuencia** | Orden de llamadas | Cada *lifeline* corresponde a una clase o puerto; cada mensaje, a una llamada. El orden en el código coincide con el del diagrama. |
| Estereotipos BCE | Capas | `<<boundary>>` → vista/controlador · `<<control>>` → modelo.servicios · `<<entity>>` → modelo.dominio. |
| Fragmentos `alt` / `opt` / `loop` | `if/else` / condición / iteración | Cada rama `alt` tiene su test. |
| **Diagrama de actividades** | Algoritmo del interactor o servicio de dominio | Cada nodo de decisión con guarda → una condición con nombre (método o constante) y un test por rama. |
| Carriles (*swimlanes*) | Componente responsable | La acción se implementa en la capa o clase del carril, no en otra. |
| Nodos fork/join | Concurrencia o pasos independientes | Implementa concurrencia solo si el RNF lo exige; si no, registra en un ADR que se hace en secuencia. |

---

## 5. Principios SOLID (reglas verificables)

### 5.1 SRP — Responsabilidad única
- Una clase tiene **un solo motivo de cambio**. Un interactor = un caso de uso.
- Ninguna clase mezcla reglas de negocio con persistencia, HTTP o formato de presentación.
- Señales de alerta, que obligan a revisar: más de 200 líneas, más de 7 métodos públicos o un nombre con "Manager", "Helper", "Utils" o "And".

### 5.2 OCP — Abierto/cerrado
- El comportamiento nuevo se añade **con clases nuevas** (estrategia, polimorfismo, nuevos adaptadores), no editando condicionales existentes.
- Un `switch`/`if` sobre el *tipo* de un objeto dentro del dominio indica que falta polimorfismo.

### 5.3 LSP — Sustitución de Liskov
- Un subtipo cumple el contrato completo de su base: no endurece precondiciones, no debilita postcondiciones y no lanza "no implementado".
- Para cada jerarquía, los tests del contrato de la base se ejecutan también contra cada subtipo.
- Si una generalización del modelo no cumple LSP, regístrala en `discrepancias.md` y propón composición.

### 5.4 ISP — Segregación de interfaces
- Puertos pequeños y específicos de cada uso (`BuscadorDeClientes`, `NotificadorDePedidos`), no interfaces gigantes de tipo "Service".
- Un repositorio por agregado, solo con los métodos que usan los casos de uso.

### 5.5 DIP — Inversión de dependencias
- `modelo.dominio` y `modelo.servicios` dependen de **abstracciones** (puertos) definidas por ellas mismas.
- Inyección por constructor. Prohibido instanciar infraestructura (`new RepositorioSQL()`) fuera del composition root.
- Reloj, generador de IDs y aleatoriedad también se inyectan, para que los tests sean deterministas.

### 5.6 Complementos
- **KISS / YAGNI:** no implementes nada que no esté en un CU, un RNF o un ADR.
- **DRY:** duplicar una regla de negocio es un error; duplicar código de prueba por claridad está permitido.
- **Nombres:** del lenguaje del dominio (lenguaje ubicuo). Nada de `data`, `info`, `obj`, `tmp`.
- **Funciones:** cortas (≈ 20 líneas), un nivel de abstracción y sin números mágicos.
- **Errores:** las excepciones de dominio tienen nombre de negocio (`StockInsuficiente`), no genérico.

---

## 6. Trazabilidad (obligatoria)

### 6.1 En el código
Toda clase o función que implemente un artefacto del modelo lleva una etiqueta de traza en su comentario de cabecera:

```
@trace CU-003 DS-003 DA-003
```
- Interactores: CU + DS (+ DA si aplica).
- Entidades: `@trace dominio:Pedido`.
- Ramas importantes: `@trace CU-003/FA-1` junto al `if` correspondiente.

### 6.2 En los tests
- Archivo de aceptación por CU: `app/src/test/java/edu/udistrital/ChibchaWeb/acceptance/CuAcc002IniciarSesionTest.java`.
- Nombre de cada test: `cu003_fp_...`, `cu003_fa1_...`, `cu003_fe2_...` (o el equivalente idiomático del lenguaje, conservando el ID).
- Cada flujo (FP, FA-n, FE-n) del caso de uso tiene **al menos un** test. Cada rama de un diagrama de actividades, también.

### 6.3 En Git
- Ramas: `feature/CU-003-registrar-pedido`.
- Commits: `feat(CU-003): implementa flujo alterno FA-1` · `test(CU-003): ...` · `fix(CU-003): ...` · `refactor: ...` · `docs(modelo): ...`.
- Cada PR indica los CU, DS y DA que cubre y actualiza `docs/trazabilidad.md`.

### 6.4 Matriz de trazabilidad (`docs/trazabilidad.md`)

| CU | Nombre | Actor(es) | Entidades | Interactor | Adaptadores | DS | DA | Tests (FP/FA/FE) | Estado |
|---|---|---|---|---|---|---|---|---|---|
| CU-ACC-002 | Iniciar Sesion | Usuario | Usuario, Rol, ModuloSistema | IniciarSesion | IniciarSesionController, UsuarioRepositorioJpa | DS-ACC-002 | DA-ACC-002 | 1/2/1 | pendiente · en progreso · hecho |

- Se actualiza **en el mismo commit** que cambia la implementación.
- Comprobación: ningún CU en "hecho" puede tener un flujo sin test; ninguna clase de `modelo/servicios/usecases` puede quedar sin `@trace`.

### 6.5 Sincronización con el modelo
Cuando cambie el `.qea`:
1. Copia la nueva versión en `docs/modelo/fuente/`.
2. Ejecuta el script de exportación.
3. Revisa `git diff docs/modelo/` y lista qué CU, entidades o diagramas cambiaron.
4. Marca en la matriz los CU afectados como "requiere revisión" y pregúntame cómo priorizarlos.

---

## 7. Flujo de trabajo por caso de uso

1. **Leer:** el CU, su DS, su DA y las entidades del dominio involucradas. Resume en 5–10 líneas lo que vas a construir.
2. **Detectar huecos:** si falta información → `discrepancias.md` + pregunta (sección 2).
3. **Planificar:** lista de archivos por capa y lista de tests (un test por flujo y por rama). Espera mi aprobación si el plan toca más de 5 archivos o cambia el dominio.
4. **TDD:** test de aceptación del FP en rojo → dominio → interactor → adaptadores → verde. Repite con cada FA/FE.
5. **Refactorizar** con los tests en verde, aplicando SOLID.
6. **Revisar:** pasa la lista de la sección 8 (usa el plugin de *code review* si está disponible).
7. **Trazar:** etiquetas `@trace`, matriz actualizada, commit con el formato de 6.3.

Si el plugin Superpowers está instalado, úsalo en este orden: brainstorming → plan → TDD → revisión.

---

## 8. Definición de "hecho"

- [ ] Todos los flujos del CU (FP, FA-n, FE-n) tienen test y pasan.
- [ ] Cada rama del DA asociado tiene test.
- [ ] El orden de colaboración coincide con el DS.
- [ ] Las entidades coinciden con el modelo de dominio (nombres, atributos, multiplicidades).
- [ ] `modelo.dominio` no importa frameworks ni capas externas.
- [ ] No hay instanciación de infraestructura fuera del composition root.
- [ ] Lint y formato sin errores.
- [ ] Cobertura: dominio ≥ 90 %, aplicación ≥ 80 % (JaCoCo aún no configurado: pedir aprobación para añadirlo).
- [ ] Etiquetas `@trace` presentes; `docs/trazabilidad.md` actualizado.
- [ ] Matriz `docs/trazabilidad/CU-XXX.md` creada y al día (ADR-006): paso del DA → mensaje del DS → clase.método → test en los CU con DS; paso del DA → elemento del dominio → clase.método → test en los demás.
- [ ] CU con DS: el código coincide con el DS (especificación v16 en `docs/modelo-v16/`), o cada diferencia está registrada en `docs/modelo/discrepancias.md` con su salida (a)/(b) decidida por el equipo.
- [ ] CU sin DS: cada paso y rama del DA está en el código y tiene test, y el código usa los nombres del modelo de dominio; toda diferencia está registrada en `discrepancias.md`. Sin esto ningún CU se da por terminado.
- [ ] Sin TODOs sin ID ni código comentado.

---

## 9. Prohibido

- Modificar el archivo `.qea` o editar a mano `docs/modelo/` (se regenera con el script).
- Inventar requisitos, actores, atributos o reglas que no estén en el modelo.
- Lógica de negocio en controladores, repositorios o mapeadores.
- Que el dominio dependa de ORM, framework web, librerías de serialización o del reloj del sistema.
- Getters/setters públicos generados "por si acaso" que rompan el encapsulamiento de una entidad.
- Saltarse tests o marcarlos como ignorados para que la build pase.
- Añadir dependencias nuevas sin explicar por qué y sin mi aprobación.
- Commits sin ID de caso de uso cuando el cambio implementa uno.

---

## 10. Decisiones de arquitectura (ADR)

Toda decisión que se aparte de este documento o que elija entre alternativas reales (base de datos, patrón, librería) se registra en `docs/adr/ADR-XXX-titulo.md` con: contexto, decisión, alternativas consideradas y consecuencias.

---

## 11. Memoria y grafo de conocimiento

### Grafo (Graphify): cómo está hecho el proyecto
- Antes de responder preguntas de arquitectura o de empezar un caso de uso, lee `graphify-out/GRAPH_REPORT.md` y consulta el grafo en lugar de buscar archivo por archivo.
- Úsalo para comprobar la trazabilidad: cada CU de `docs/modelo/` debe conectar con su interactor, sus entidades y sus tests. Un CU sin conexiones en el grafo está incompleto.
- Reconstruye el grafo al terminar un caso de uso y después de regenerar el modelo desde EA.

### Memoria (Memory MCP): lo que se decidió
- Al inicio de cada sesión, busca en la memoria el estado del proyecto y las decisiones relacionadas con la tarea.
- Guarda en la memoria: decisiones tomadas (con su ADR si existe), respuestas mías a discrepancias del modelo, requisitos del profesor o del curso, y el estado de cada CU al cerrar una sesión.
- No guardes código ni contenido que ya esté en el repositorio: la memoria guarda el *porqué*, el repositorio guarda el *qué*.
- Si la memoria contradice este archivo o el modelo UML, manda el modelo y luego este archivo; avísame de la contradicción.

---

## 12. Comunicación conmigo

- Responde en español.
- Antes de un cambio grande, muéstrame el plan; después, un resumen corto: qué CU avanzó, tests, archivos tocados y discrepancias abiertas.
- Si una regla de este archivo impide hacer algo razonable, dilo y propón cambiar la regla; no la ignores en silencio.

## graphify

This project has a knowledge graph at graphify-out/ with god nodes, community structure, and cross-file relationships.

Rules:
- When graphify-out/graph.json exists, run `graphify query "<question>"` before your first grep, search or source-file read for a codebase question, and put this rule in every subagent prompt that explores code. Read raw files only for lines the graph or an earlier read already located. Use `graphify path "<A>" "<B>"` for relationships and `graphify explain "<concept>"` for focused concepts. When the answer is under a Markdown heading, `graphify section "<heading>"` prints that section's text, so the .md need not be opened. These return a scoped subgraph, usually much smaller than GRAPH_REPORT.md or raw grep output.
- If graphify-out/wiki/index.md exists, use it for broad navigation instead of raw source browsing.
- Read graphify-out/GRAPH_REPORT.md only for broad architecture review or when query/path/explain do not surface enough context.
- After modifying code, run `graphify update .` to keep the graph current (AST-only, no API cost).
- A committed graphify-out/graph.json is rewritten whole on every build, so a large diff to it in a pull request is expected. Do not flag it as churn or suggest skipping the graph rebuild or its hooks.
