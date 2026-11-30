# ADR-003 Reutilizar la interfaz Swing de chibchaweb-gui como capa de presentación

- **Fecha:** 2026-11-29
- **Estado:** aceptada (decisión del equipo)

## Contexto

El equipo ya tiene una interfaz de escritorio completa en Java Swing (`codigo_gui` en `ChibchaWEB_Proyecto.zip`,
paquete `co.chibchaweb`, unas 145 clases y 9 000 líneas, JDK 17 con Maven). Esa interfaz se presentó en el
trabajo como la apariencia del sistema, y de su código salen los 4 diagramas de secuencia de la v15. Sus
servicios son simulados: guardan los datos en memoria (`AlmacenDatos`) y las pantallas los crean directamente
(`new ServicioX()` en unas 32 llamadas y acceso estático a `AlmacenDatos`). Por eso no siguen las decisiones de
la v15 (JPA, Proxy de protección, contingencia) ni la arquitectura limpia de `CLAUDE.md`.

## Decisión

1. **La apariencia y los flujos de las pantallas se conservan** tal como se presentaron: las mismas vistas,
   textos, botones, mensajes y navegación (`CardLayout`, tema FlatLaf/Nimbus).
2. El código pasa al repositorio bajo `edu.udistrital.ChibchaWeb.presentation` (`ui.*` → `presentation.*`),
   compilado con Gradle y Java 25 (ADR-001). Las clases `modelo` y `servicio` de la GUI **no** se trasladan
   como dominio; son la referencia del comportamiento observable.
3. Los servicios simulados se reemplazan por la capa `application` (un interactor por CU) y la persistencia
   JPA/PostgreSQL de la v15. Las pantallas dependen de interfaces de entrada (puertos), no de clases concretas,
   y el composition root (`App`) las conecta.
4. FlatLaf sigue siendo opcional: la GUI lo carga por reflexión si su `.jar` está en `lib/`, y si no usa Nimbus.
   No se agrega como dependencia de Gradle sin aprobación.
5. El orden de las colaboraciones de los DS v15 (ACC-002, ACC-004, ACC-005, ACC-006) se respeta en la frontera
   presentación → aplicación.

## Alternativas consideradas

- **Reescribir la interfaz:** más limpia, pero cambia lo que ya se presentó y duplica trabajo.
- **Dejar la GUI tal cual con sus servicios simulados:** no cumple la v15 (JPA, Proxy, contingencia) ni los RNF.

## Consecuencias

- Habrá una etapa de transición en la que algunas pantallas usan interactores reales y otras todavía usan
  servicios simulados; cada CU migrado se marca en `docs/trazabilidad.md`.
- Las pruebas de aceptación prueban los interactores. La GUI se verifica a mano o con las capturas por rol.
- Las pantallas de los CU fuera del contrato (DIST-005…007, DOM-003, MIG-001…003) existen en la GUI; su
  tratamiento se decide en `docs/plan-migracion-gui.md`.
