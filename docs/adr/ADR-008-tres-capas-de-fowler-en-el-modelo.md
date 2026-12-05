# ADR-008 Tres capas de Fowler dentro del modelo (servicios, dominio, persistencia)

- **Fecha:** 2026-12-05
- **Estado:** aceptada (pedido del usuario)
- **Relacionado con:** ADR-005 (orden estricto de capas), ADR-007 (estructura MVC de paquetes)

## Contexto

El usuario pidió que el código se viera organizado por las capas que explica Fowler (diagrama del patrón Service Layer:
Service Layer → Domain Model → Data Source Layer, con *User Interfaces*, *Data Loaders* e *Integration Gateway* en el
borde de la Capa de Servicios), con el MVC en la raíz y, dentro de `modelo`, **una carpeta por capa**: todos los
servicios, el modelo de dominio y toda la persistencia.

Después de ADR-007 el `modelo` ya tenía `servicios`, `dominio` y `persistencia` (esta con `config`, `entidades` JPA,
mapeadores y `contingencia`), pero conservaba una cuarta carpeta, `modelo.integracion`, con los Gateway/Adapter hacia
sistemas externos (correo, pasarela de pago, registrador de dominios, reloj y generadores).

## Decisión

`modelo.integracion` pasa a `modelo.servicios.integracion` (con `git mv`), en el borde de la Capa de Servicios, como el
*Integration Gateway* del diagrama de Fowler. El modelo queda con exactamente tres carpetas:

| Carpeta | Capa de Fowler | Contenido |
|---|---|---|
| `modelo.servicios` | Service Layer | `usecases` (interfaces e implementaciones por CU), `dto`, `ports` y `integracion` (Gateway/Adapter que implementan los puertos) |
| `modelo.dominio` | Domain Model | `entities`, `valueobjects`, `services`, `events`, `exceptions` y `repositories` (interfaces Repository) |
| `modelo.persistencia` | Data Source Layer | Repository JPA, mapeadores, `entidades` JPA, `config` y `contingencia` (archivo cifrado) |

No cambian:

- `vista` y `controlador` (incluido `controlador.simulado`): la vista usa directamente los modelos de pantalla
  simulados de la GUI (ADR-003); llevarlos a `modelo` haría que la vista se saltara el controlador.
- `transicion` y `App`: son el composition root y su puente temporal con la GUI simulada; ven todas las capas a
  propósito y desaparecen o se reducen al migrar todos los CU.

`ArquitecturaCapasTest` se ajusta:

- El resto de `modelo.servicios` (usecases, dto, ports) **no** puede importar `modelo.servicios.integracion`: la Capa
  de Servicios sigue sin conocer sus adaptadores (DIP); solo `App` los crea.
- `modelo.servicios.integracion` puede usar los puertos de `modelo.servicios` y `modelo.dominio`, nunca
  `modelo.persistencia`, `vista`, `controlador`, `transicion` ni JPA.
- `vista`, `controlador` y `modelo.persistencia` no pueden importar `modelo.servicios.integracion` (ya lo cubría su
  prohibición de `modelo.servicios` o se añade).

## Alternativas consideradas

- **Gateways dentro de `modelo.persistencia`:** Fowler (PoEAA cap. 1) cuenta la comunicación con otros sistemas en la
  Data Source Layer. Se descartó porque el diagrama que adjuntó el usuario los pone en el borde del Service Layer y
  porque la persistencia aquí depende solo del dominio, mientras que los Gateway implementan puertos de servicios.
- **Dejar `modelo.integracion` aparte:** no cumple «tres carpetas».
- **Mover `controlador.simulado` a `modelo`:** rompe «la vista solo usa el controlador» (48 pantallas lo importan).

## Consecuencias

- Solo cambian `package` e `import` de 11 clases y 5 pruebas; el comportamiento no cambia.
- CLAUDE.md (§4.1, §4.1.1, §4.2, §4.3) y `scripts/generar_ds_v16.py` usan el paquete nuevo.
- El `.qea` v17 no se edita. Para alinearlo en la siguiente versión:
  - Mover el paquete «Integracion (adaptadores)» (hoy hijo de «Modelado Estructural») dentro de «Capa de Servicios»,
    junto a «Integracion Externa» (los puertos), y cambiar su nota a `edu.udistrital.ChibchaWeb.modelo.servicios.integracion`.
  - Revisar «Integracion Externa (Gateways)» dentro de «Modelo de Persistencia» (`AdaptadorSistemaLegado`,
    `SistemaLegadoChibchaWeb`, `NotificadorCorreo`): por coherencia también va al borde de la Capa de Servicios,
    aunque sus clases son de CU fuera de alcance o de la GUI simulada.
  - Los DS nombran clases, no paquetes, así que no cambian.
