# ADR-009 Diagramas de secuencia básicos (flujo principal, solo rectángulos de activación)

- **Fecha:** 2026-12-06
- **Estado:** aceptada (pedido del usuario y regla del profesor)
- **Modifica:** ADR-006 (punto 2) y las reglas de dibujo de `docs/modelo-v16/README.md` (BCE, Gates, ref, «try»)

## Contexto

Los DS de la v16/v17 dibujaban el código completo (hasta 145 líneas de vida y cientos de mensajes en ACC-002), con
estereotipos «boundary»/«control»/«entity» que EA muestra con círculos, Gates y ocurrencias `ref`. El profesor pidió
que en las líneas de vida solo haya rectángulos de activación, y el usuario pidió DS cortos y básicos, como el ejemplo
«CU-17 Mostrar solicitudes de dominio» (actor → vista → controlador → servicio → repositorio), congruentes con el
código.

## Decisión

1. Cada DS muestra solo el **flujo principal** del CU entre las capas de ADR-005: actor → pantalla (`vista`) →
   controlador → servicio del caso de uso → Repository / objeto del dominio / sistema externo.
2. Las líneas de vida no llevan estereotipo ni icono. Una línea de vida por clase.
3. Cada mensaje es una llamada que existe en el código, con el mismo nombre y en el mismo orden; los argumentos usan
   los nombres de los parámetros del código. Se omiten widgets Swing, DTO, mappers y clases de apoyo con métodos
   estáticos (`LectorParametros`, `AplicadorDatosPerfil`, `Mensajes`).
4. Las decisiones del código se dibujan con fragmentos: `alt` para if / else if / else y `switch` (y para los catch
   que deciden lo que ve el usuario), `opt` para un if sin else y `break` para un if que termina el método con
   `return`. Las guardas usan las condiciones del código. Los `catch` van en el marco siguiente a la región: `opt` si
   hay uno solo y `alt` con un operando por catch si hay dos o más. La región interrumpible (try) es un Boundary de EA llamado
   «Región interrumpible»; en DS-ACC-004 el `alt [catch (ErrorAccesoDatos e)]` muestra la contingencia
   (`IAlmacenContingencia.guardarCliente`).
5. Cada «include» (y ACC-001 → ACC-002, dentro de `opt [Sesion.activa()]` de `mostrarAcceso`) es un `ref` a su DS
   con **Gates** en el borde del lado del llamador, como los definió el README v16 («ref con gates»): la llamada
   termina en el Gate de entrada y el retorno sale del Gate de salida. ACC-004 → ACC-005 (dos veces) y ACC-006;
   CLI-002 → ACC-005 (dos veces). El DS llamado tiene sus **Gates formales** en el borde izquierdo con los mismos
   nombres: `validarDatos` / `r: ResultadoValidacion` (ACC-005) y `verificar` / `d.verificado: boolean` (ACC-006).
   Los Gates van en el marco del `ref` o del diagrama, no en las líneas de vida.
6. Los DS se generan con `scripts/generar_ds_basicos.py` sobre la v17 y dan la v18; conservan el ea_guid de cada
   diagrama (sus IDs DS-… no cambian).

## Alternativas consideradas

- Mantener los DS literales de la v17 y quitar solo los iconos: siguen siendo ilegibles y no cumplen «cortos».
- Un DS por flujo (FP, FA, FE): multiplica los diagramas; las ramas siguen en los DA y en los tests.

## Consecuencias

- El DS ya no es el código completo: lo omitido (ramas de error, helpers) se verifica con el DA y los tests.
- Las matrices `docs/trazabilidad/CU-XXX.md` que citan mensajes de los DS anteriores deben apuntar a los mensajes de
  la v18 (pendiente).
