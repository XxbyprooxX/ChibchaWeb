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
  ea_guid e ID); las especificaciones `DS-ACC-00x-*.md` de esta carpeta quedan como antecedente.
- **Exportación:** `modelo/` es la exportación de la v16 con `scripts/ea_export.py` (mismos IDs que `docs/modelo/`).
  `ModeloEstructuralTest` y `ConformidadDiagramasActividadesTest` la comparan con el código.

Regenerar (después de `gradlew compileJava`, que compila con `-parameters`):

```
java scripts/VolcarCodigo.java app/build/classes/java/main > build/codigo-dominio.tsv
python scripts/generar_qea_v16.py docs/modelo/fuente/Nuevo_Modelado_and-CL_29_11_2026_v15.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --codigo build/codigo-dominio.tsv --cambios docs/modelo-v16/CAMBIOS-v16.md
python scripts/ea_export.py docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --salida docs/modelo-v16/modelo
```

## Diagramas de secuencia en el `.qea` (2026-12-02)

`scripts/generar_ds_v16.py` agrega al .qea v16 los diagramas de secuencia tomados del código y las clases que sus
líneas de vida necesitan. Reglas acordadas con el usuario:

- **DS-ACC-001 Cargar Interfaz es «Iniciar aplicación»**: `App.main` ejemplifica («create») la ventana, las pantallas
  de acceso y sus widgets hasta `ventana.setVisible(true)`. Para que se pueda leer, cada pantalla tiene su diagrama de
  detalle enlazado con `ref` (ACC-001.1 PanelAcceso, .2 InicioAccesoPanel, .3 IniciarSesionPanel, .4 CrearPerfilPanel,
  .5 RecuperarContrasenaPanel). Todas sus líneas de vida viven en el paquete `ACC-001 Cargar Interfaz`.
- **Diagramas y detalle (`ref`):** cada DS vive en su subpaquete de `Diagramas de Secuencia`:
  - ACC-001 Cargar Interfaz: .1 PanelAcceso, .2 InicioAccesoPanel, .3 IniciarSesionPanel, .4 CrearPerfilPanel,
    .5 RecuperarContrasenaPanel, .6 Componer servicios (lo que `App` ejemplifica para la Capa de Servicios).
  - ACC-002 Iniciar Sesion: .1 Ejemplificar PanelAplicacion, .2 Registrar vistas, .3 Ejemplificar BarraLateral,
    .4 Ejemplificar PanelInicio.
  - ACC-004 Crear Perfil: .1 Obtener datos del formulario, .2 Armar la solicitud de validacion (incluye ACC-005 y
    ACC-006 con `ref`).
  - ACC-005 Validar Datos: .1 Ensamblar persona, .2 Verificar tarjeta.
  - ACC-006 Realizar Autenticacion en Dos Pasos: .1 Ejemplificar VerificacionCorreoDialog, .2 Enviar codigo.
- **Repository:** el DS llega hasta la clase que inyecta `App` (`UsuariosEnTransicion`, `PersonasConEspejoGui`,
  `RepositoriosCatalogoJpa`) y termina ahí con una nota; lo que devuelve un Repository no lleva «create».
- **Paneles de módulo:** en ACC-002.2 solo se ejemplifican y registran (`nav.registrar`), sin sus widgets.
- **Clases de la GUI con nombre del dominio** (`Usuario`, `Persona`, `Rol`, `DatosPerfil`…) se agregan con alias
  `gui:` y una nota que las distingue de las del dominio.
- **Reutilización:** los demás DS ponen en su diagrama el mismo elemento de EA (no lo vuelven a crear); EA lo muestra
  *from «ACC-001 Cargar Interfaz»*. El primer objeto que recibe el mensaje del actor es el widget (p. ej. `ingresar :
  Boton`), y el widget llama directo al método del panel (`ingresar()`), sin línea de vida `ActionListener`.
- **Ejemplificar antes de usar:** todo objeto que recibe un mensaje tiene antes su «create», viene de ACC-001 o lo
  devuelve un repositorio (el objeto lo crea el repositorio; se anota en el elemento).
- **Qué se dibuja:** contenedores en el camino del `JFrame` a un widget interactivo y los widgets interactivos; no los
  `JLabel`, los layouts ni las llamadas cosméticas (`setFont`, `setOpaque`, `setBorder`…). Los botones sin variable
  son líneas de vida anónimas (`: Boton`) con su texto en la nota.
- **Clases:** cada línea de vida está enlazada a su clase. Las de la vista, el controlador, los interactores y Swing
  se agregaron leyendo el código (`scripts/fuente_java.py`): paquetes `Modelado Estructural/Vista y Controlador`
  (Aplicacion, Vista, Controlador), `Capa de Servicios/Casos de Uso (interactores)` y `Modelado Estructural/Bibliotecas
  Java (Swing)` («library», solo las operaciones que se usan). Los widgets se tipan con la clase del código
  (`Boton`, `CampoTexto`, `CampoClave`) que generaliza a la de Swing (`JButton`, `JTextField`, `JPasswordField`).
- El script valida que cada mensaje sea una operación de la clase de su línea de vida (o de sus padres) y falla si no.

Los DS se generan con `scripts/ds_acc_001.py`, `ds_acc_002.py` y `ds_acc_004.py` (ACC-004, 005 y 006). Un DS que ya
estaba en la exportación conserva su ea_guid, así que su ID no cambia al regenerar.

Regenerar desde la v16 sin diagramas nuevos (el script se niega a correr dos veces sobre el mismo archivo):

```
git show f0d68de:docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea > build/v16-base.qea
python scripts/generar_ds_v16.py build/v16-base.qea docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea
python scripts/ea_export.py docs/modelo/fuente/Nuevo_Modelado_and-CL_01_12_2026_v16.qea --salida docs/modelo-v16/modelo
```
