# Especificación de la v16 del modelo (diagramas de secuencia desde el código)

Por ADR-006 cada diagrama de secuencia debe representar el código literalmente. Estas especificaciones salen del
código por capas (ADR-005) y sirven para que el equipo dibuje los DS de la v16 en Enterprise Architect. **No se
modifica el `.qea`**: se actualiza a mano en EA y después se regenera `docs/modelo/` con `scripts/ea_export.py`.

Están aquí, y no en `docs/modelo/v16/`, porque `docs/modelo/` es la exportación del `.qea` y CLAUDE.md prohíbe
editarla a mano.

| DS | Archivo | Estado del código |
|---|---|---|
| DS-ACC-001 Cargar Interfaz («Iniciar aplicación») | **dibujado en el .qea v16** ([exportación](modelo/secuencia/DS-ACC-001-cargar-interfaz.md)) | implementado (CU-ACC-001) |
| DS-ACC-005 Validar Datos | [DS-ACC-005-Validar-Datos.md](DS-ACC-005-Validar-Datos.md) | implementado (CU-ACC-005) |
| DS-ACC-002 Iniciar Sesión | [DS-ACC-002-Iniciar-Sesion.md](DS-ACC-002-Iniciar-Sesion.md) | implementado (CU-ACC-002) |
| DS-ACC-006 Realizar Autenticación en Dos Pasos | [DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md](DS-ACC-006-Realizar-Autenticacion-en-Dos-Pasos.md) | implementado (CU-ACC-006) |
| DS-ACC-004 Crear Perfil | [DS-ACC-004-Crear-Perfil.md](DS-ACC-004-Crear-Perfil.md) | implementado (CU-ACC-004) |
| (historia) | [DS-ACC-004-y-ACC-006-cambios.md](DS-ACC-004-y-ACC-006-cambios.md) | cambios de la fase 2; reemplazado por los DS v16 completos |

Pasos al dibujar la v16: crear las líneas de vida con la clase del modelo estructural indicada, los mensajes con el
nombre exacto de la operación y los fragmentos indicados; luego exportar y confirmar con las matrices de
`docs/trazabilidad/` que no quedan diferencias.

## Archivo `.qea` v16 (2026-12-01)

`docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea` es una copia de la v15 sincronizada con el programa
actual. La v15 no se modifica (el script se niega a escribir sobre ella).

- **Qué cambia:** solo lo que está desarrollado en el código: clases, atributos (tipo y multiplicidad), operaciones
  con parámetros, literales, herencia y asociaciones del paquete `modelo.dominio` se agregan o se ajustan para que
  coincidan con el código, y los DA de los CU implementados tienen las ramas que el código implementa y no estaban
  dibujadas. Lista completa: [CAMBIOS-v16.md](CAMBIOS-v16.md).
- **Qué se conserva sin tocar:** nada de la v15 se borra. Lo que no está en el contrato (DIST-005…007, DOM-003,
  MIG-001…003) o no se desarrolló en el código queda exactamente como en la v15; se lista en la sección «Se conserva
  de la v15 sin código» de CAMBIOS-v16.md.
- **Diagramas de secuencia:** desde el 2026-12-02 se dibujan en el .qea con `scripts/generar_ds_v16.py` (ver abajo).
  ACC-002, ACC-004, ACC-005 y ACC-006 se rehicieron desde el código y reemplazan a los de la v15 (conservan su
  ea_guid e ID); desde el 2026-12-03 cada uno es un solo diagrama UML 2.x. Las especificaciones `DS-ACC-00x-*.md` de
  esta carpeta quedan como antecedente.
- **Exportación:** `modelo/` es la exportación de la v16 con `scripts/ea_export.py` (mismos IDs que `docs/modelo/`).
  `ModeloEstructuralTest` y `ConformidadDiagramasActividadesTest` la comparan con el código.

Regenerar (después de `gradlew compileJava`, que compila con `-parameters`):

```
java scripts/VolcarCodigo.java app/build/classes/java/main > build/codigo-dominio.tsv
python scripts/generar_qea_v16.py docs/modelo/fuente/Nuevo_Modelado_and-CL_29_11_2026_v15.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --codigo build/codigo-dominio.tsv --cambios docs/modelo-v16/CAMBIOS-v16.md
python scripts/ea_export.py docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --salida docs/modelo-v16/modelo
```

## Diagramas de secuencia en el `.qea` (2026-12-02, UML 2.x desde el 2026-12-03)

`scripts/generar_ds_v16.py` agrega al .qea v16 los diagramas de secuencia tomados del código y las clases que sus
líneas de vida necesitan. Reglas acordadas con el usuario:

- **Los 5 DS de la entrega** (decisión del usuario del 2026-12-03): un DS que existe solo porque otro CU lo incluye
  («include») no cuenta. ACC-005 y ACC-006 son «include» de ACC-004 (ACC-005 también de CLI-002), así que los 5 que
  cuentan son **ACC-001, ACC-002, ACC-003, ACC-004 y CLI-002**; DS-ACC-005 y DS-ACC-006 se conservan porque los
  referencian (`ref`). En el modelo, «include» une el CU base con el que siempre ejecuta (ACC-004 → ACC-005, ACC-006;
  CLI-002, EMP-002/003 y DIST-002/003 → ACC-005) y «extend» une un CU opcional con el que extiende (ACC-002, ACC-003 y
  ACC-004 → ACC-001; CLI-002 → CLI-001).
- **Un solo diagrama por CU** (regla del 2026-12-03): ACC-001, ACC-002, ACC-003, ACC-004, ACC-005, ACC-006 y CLI-002
  son un diagrama cada uno, sin diagramas de detalle. El cuerpo de cada método (constructores de las pantallas,
  `App.componerServicios`, `EnsambladorPersona.ensamblar`, `ValidacionMapper.aSolicitud`…) se dibuja en el punto del
  código en que se ejecuta; si se ejecuta dos veces, se dibuja dos veces y cada ejecución tiene sus propios objetos.
  Cada DS vive en su subpaquete de `Diagramas de Secuencia`.
- **DS-ACC-001 Cargar Interfaz es «Iniciar aplicación»**: `App.main` ejemplifica («create») los servicios, la ventana,
  las pantallas de acceso y sus widgets hasta `ventana.setVisible(true)`.
- **Boundary, Control y Entity (BCE, 2026-12-03):** cada línea de vida lleva el estereotipo de su capa (CLAUDE.md
  §4.3), como los elementos Boundary, Control y Entity de la caja de herramientas de secuencia de EA: «boundary» para
  la vista y el controlador (pantallas, widgets Swing, `Mensajes`, controladores, mappers y la GUI simulada),
  «control» para la Capa de Servicios (interactores, DTO y puertos) y «entity» para el Modelo de Dominio. `App`, la
  transición (`UsuariosEnTransicion`, `PersonasConEspejoGui`), la persistencia (Repository JPA), la integración
  (bandeja de correo, generadores, reloj, pasarela) y `java.lang` no son de esas tres capas y quedan sin estereotipo.
  Los `try` / `catch` de cara al usuario (mensajes de error) están en las líneas de vida «boundary» (los paneles).
- **try / catch:** cada bloque `try` va dentro de un Boundary de EA (el rectángulo de la caja de herramientas)
  llamado «try»: marca la región interrumpible, como lo enseña el profesor (UML no tiene notación de try). Los
  `.qea` hechos antes con `seq [try]` se convierten con `python scripts/try_a_boundary.py <archivo.qea>`. Sus `catch` van en el
  marco siguiente: `opt [catch (…)]` si hay uno solo (un multi-catch `A | B` es un solo catch) y `alt` con un operando
  por `catch` si hay dos o más.
- **if / else:** `opt` para un `if` sin `else`, `alt` para `if / else if / else` (y para un `switch`). Un `if` que
  termina el método (`return` o `throw`) se dibuja con `break`, el operador de UML 2.x para «el resto del fragmento
  que lo contiene no se ejecuta».
- **ref con gates:** solo se referencian otros DS principales (ACC-001 → ACC-002; ACC-004 → ACC-005 dos veces y →
  ACC-006; CLI-002 → ACC-005 dos veces, una por cada validación del código: la pantalla sobre la copia de la GUI y la
  Capa de Servicios sobre PostgreSQL). Cada `ref` lleva **Gates** en el borde del lado del llamador, como en Visual
  Paradigm: la llamada termina en el **Gate de entrada** y el retorno sale del **Gate de salida** (también con
  retorno `void`, para que la flecha no salga del borde sin Gate). El llamador queda fuera del marco. El DS llamado
  (DS-ACC-005, DS-ACC-006) tiene sus **Gates formales** en el borde izquierdo del diagrama: por el de entrada entra la
  llamada y por el de salida sale el valor que devuelve. Los Gates del `ref` llevan el mismo nombre que los del borde
  del DS llamado (`ejecutar` / `r: ResultadoValidacion`, `verificar` / `d.verificado: boolean`); el `ref` a ACC-002
  usa `alIniciarSesion` en los dos, porque DS-ACC-002 empieza con el clic del usuario y no tiene Gates de borde.
  Cada Gate muestra su nombre debajo («Show Labels» de EA: `LBL=…` en `ObjectStyle`).
  Un Gate se guarda como lo guarda EA 16 al arrastrar un «Diagram Gate» (comprobado en EA el 2026-12-03): elemento
  `MessageEndpoint` con `NType=2`, hijo (`ParentID`) de la Interaction del DS, sin filas en `t_xref`; en el diagrama,
  una caja de 14 × 14 centrada en la Y del mensaje y 2 unidades dentro del borde del `ref`. El mensaje termina (o
  empieza) en el borde exterior de la caja. En el export, el extremo se muestra como «gate de ref …».
- **Espaciado que respeta EA:** EA 16 recalcula la Y de los mensajes al abrir un DS: el primero va en −135 + SY y
  cada uno de los demás 35 por debajo del inicio del anterior, más su SY. SY se guarda en `PDATA5` (`SX=0;SY=n;`).
  El script calcula SY para que EA dibuje cada mensaje en la Y guardada; sin él EA junta los mensajes y los marcos
  (`try`, fragmentos, `ref` y Gates) quedan fuera de lugar.
- **Operandos de `alt`, `opt`, `loop`, `break`:** EA 16 guarda los operandos (`t_xref` «Partitions») de abajo hacia
  arriba y dibuja la guarda entre corchetes, así que el script los escribe en ese orden y sin los corchetes exteriores
  (`[else]  FA-1` → `else  FA-1`, que EA muestra como `[else  FA-1]`). `ea_export.py` los lee de arriba hacia abajo.
- **Capas:** en `t_diagramobjects.Sequence` el número menor se dibuja encima. El orden es el que guarda EA: Gates,
  `ref`, fragmentos, actor, líneas de vida y Boundary «try». Si el `ref` queda encima de sus Gates, EA no los muestra.
- **Auditoría de mensajes:** el script comprueba que cada mensaje (llamada, «create», retorno) una dos elementos que
  están en el diagrama (línea de vida, actor o un Gate de un `ref`), y falla si alguno queda suelto.
- **Retornos:** cada llamada lleva su tipo en el valor de retorno del mensaje; las flechas de retorno se dibujan donde
  el valor se usa después y en los gates.
- **Repository:** el DS llega hasta la clase que inyecta `App` (`UsuariosEnTransicion`, `PersonasConEspejoGui`,
  `RepositoriosCatalogoJpa`) y termina ahí con una nota; lo que devuelve un Repository no lleva «create».
- **Paneles de módulo:** en DS-ACC-002 solo se ejemplifican y registran (`nav.registrar`), sin sus widgets. Excepción:
  `GestionClientePanel` (su tarjeta «Modificar Perfil») y `ModificarPerfilClientePanel` (su `FormularioPerfil` en modo
  EDICION_CLIENTE y sus botones), porque DS-CLI-002 usa esos widgets y se ejemplifican al iniciar sesión.
- **Clases de la GUI con nombre del dominio** (`Usuario`, `Persona`, `Rol`, `DatosPerfil`…) se agregan con alias
  `gui:` y una nota que las distingue de las del dominio.
- **Reutilización:** los demás DS ponen en su diagrama el mismo elemento de EA (no lo vuelven a crear); EA lo muestra
  *from «ACC-001 Cargar Interfaz»*. El primer objeto que recibe el mensaje del actor es el widget (p. ej. `ingresar :
  Boton`), y el widget llama directo al método del panel (`ingresar()`), sin línea de vida `ActionListener`.
- **Ejemplificar antes de usar:** todo objeto que recibe un mensaje tiene antes su «create», viene de un DS que lo
  ejemplifica antes en ejecución (ACC-001, o ACC-004 para el controlador de ACC-006), lo devuelve un repositorio
  (se anota en el elemento) o llega como parámetro.
- **Qué se dibuja:** contenedores en el camino del `JFrame` a un widget interactivo y los widgets interactivos; no los
  `JLabel`, los layouts ni las llamadas cosméticas (`setFont`, `setOpaque`, `setBorder`…). Los botones sin variable
  son líneas de vida anónimas (`: Boton`) con su texto en la nota.
- **Clases:** cada línea de vida está enlazada a su clase. Las de la vista, el controlador, los interactores y Swing
  se agregaron leyendo el código (`scripts/fuente_java.py`): paquetes `Modelado Estructural/Vista y Controlador`
  (Aplicacion, Vista, Controlador), `Capa de Servicios/Casos de Uso (interactores)` y `Modelado Estructural/Bibliotecas
  Java (Swing)` («library», solo las operaciones que se usan). Los widgets se tipan con la clase del código
  (`Boton`, `CampoTexto`, `CampoClave`) que generaliza a la de Swing (`JButton`, `JTextField`, `JPasswordField`).
- El script valida que cada mensaje sea una operación de la clase de su línea de vida (o de sus padres) y falla si no.

Los DS se generan con `scripts/ds_acc_001.py`, `ds_acc_002.py`, `ds_acc_003.py`, `ds_acc_004.py` (ACC-004, 005 y
006) y `ds_cli_002.py` (también los constructores de las dos pantallas de clientes que llama DS-ACC-002). Un DS que ya
estaba en la exportación conserva su ea_guid, así que su ID no cambia al regenerar.

**Modelo de Dominio (2026-12-03):** el mismo script tipa con `String` los atributos del dominio que tenían una
Enumeration como tipo (`Usuario.estadoCuenta`, `TokenSeguridad.tipo`, `AsignacionPermiso.alcance`, `Dominio.origen`,
`SolicitudEliminacion.estado`, `Venta.estado`, `Cargo.estado`, `SolicitudDominio.tipo` y `estado`,
`LoteMigracion.estado`, `IteradorVentasPorEstado.estadoFiltro`): es el tipo con que se guardan (el nombre del literal,
texto en PostgreSQL). Las «enumeration» quedan aparte, con su dependencia, como catálogo de valores permitidos, y la
nota del atributo dice cuál. El código conserva el enum; `ModeloEstructuralTest` acepta `String` en el modelo cuando el
campo es un enum que está en el modelo como Enumeration.

Regenerar desde la v16 sin diagramas nuevos (el script se niega a correr dos veces sobre el mismo archivo):

```
git show f0d68de:docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea > build/v16-base.qea
python scripts/generar_ds_v16.py build/v16-base.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea
python scripts/ea_export.py docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --salida docs/modelo-v16/modelo
```
