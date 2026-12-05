<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-006 Realizar Autenticacion en dos pasos

- **ID estable:** `DA-ACC-006` · **ea_guid:** `{82B12FC0-9E0A-3030-A941-B8AC84584490}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-006 Realizar Autenticacion en dos pasos
- **Caso de uso:** CU-ACC-006 Realizar Autenticacion en Dos Pasos

## Carriles

- **Actor:** nodos 6, 7, 8, 9, 22, 23
- **Sistema:** nodos 1, 2, 3, 4, 5, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 24, 25, 26, 27, 28, 29, 30

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Sistema |
| 2 | MergeNode | Merge | Sistema |
| 3 | Action | Generar Codigo de Verificacion | Sistema |
| 4 | Action | Enviar Codigo a Correo Electronico | Sistema |
| 5 | Action | Mostrar formulario de verificación con opciones: Verificar, Reenviar código y Cancelar | Sistema |
| 6 | MergeNode | Merge | Actor |
| 7 | Action | Ingresar Codigo de Verificacion | Actor |
| 8 | Action | Seleccionar opción | Actor |
| 9 | Decision | ¿Opción seleccionada? | Actor |
| 10 | Action | Validar código ingresado | Sistema |
| 11 | Decision | ¿Envíos realizados < 5? | Sistema |
| 12 | MergeNode | Merge | Sistema |
| 13 | Decision | ¿Intentos fallidos < 3? | Sistema |
| 14 | Action | Mostrar mensaje de límite de envíos alcanzado con opción Aceptar | Sistema |
| 15 | Action | Cerrar ventana de verificación (correo no verificado) | Sistema |
| 16 | Decision | ¿Codigo valido? | Sistema |
| 17 | Action | Mostrar mensaje de intentos agotados con opción Aceptar | Sistema |
| 18 | MergeNode | Merge | Sistema |
| 19 | StateNode | Final de actividad (Final) | Sistema |
| 20 | Action | Registrar correo como verificado | Sistema |
| 21 | Action | Mostrar mensaje de código inválido con opción Aceptar | Sistema |
| 22 | Action | Seleccionar "Aceptar" | Actor |
| 23 | Action | Seleccionar "Aceptar" | Actor |
| 24 | Action | Mostrar mensaje de error de red con opción Aceptar | Sistema |
| 25 | ActionPin | correo | Sistema |
| 26 | ActionPin | correoVerificado | Sistema |
| 27 | ActivityParameter | correo | Sistema |
| 28 | ActivityParameter | correoVerificado | Sistema |
| 29 | Event | Error de red al enviar el correo | Sistema |
| 30 | InterruptibleActivityRegion | Region Interrumpible | Sistema |

## Decisiones

- **9. ¿Opción seleccionada?**
  - [Verificar] → 10. Validar código ingresado
  - [Reenviar código] → 11. ¿Envíos realizados < 5?
  - [Cancelar] → 12. Merge
- **11. ¿Envíos realizados < 5?**
  - [Sí] → 2. Merge
  - [No] → 14. Mostrar mensaje de límite de envíos alcanzado con opción Aceptar
- **13. ¿Intentos fallidos < 3?**
  - [Sí] → 16. ¿Codigo valido?
  - [No] → 17. Mostrar mensaje de intentos agotados con opción Aceptar
- **16. ¿Codigo valido?**
  - [Sí] → 20. Registrar correo como verificado
  - [No] → 21. Mostrar mensaje de código inválido con opción Aceptar

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow |  |
| 6 | 7 | ControlFlow |  |
| 7 | 8 | ControlFlow |  |
| 8 | 9 | ControlFlow |  |
| 9 | 10 | ControlFlow | Verificar |
| 9 | 11 | ControlFlow | Reenviar código |
| 9 | 12 | ControlFlow | Cancelar |
| 10 | 13 | ControlFlow |  |
| 11 | 2 | ControlFlow | Sí |
| 11 | 14 | ControlFlow | No |
| 12 | 15 | ControlFlow |  |
| 13 | 16 | ControlFlow | Sí |
| 13 | 17 | ControlFlow | No |
| 14 | 18 | ControlFlow |  |
| 15 | 19 | ControlFlow |  |
| 16 | 20 | ControlFlow | Sí |
| 16 | 21 | ControlFlow | No |
| 17 | 18 | ControlFlow |  |
| 18 | 22 | ControlFlow |  |
| 20 | 19 | ControlFlow |  |
| 21 | 23 | ControlFlow |  |
| 22 | 12 | ControlFlow |  |
| 23 | 6 | ControlFlow |  |
| 24 | 18 | ControlFlow |  |
| 26 | 28 | ObjectFlow |  |
| 27 | 25 | ObjectFlow |  |
| 29 | 24 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1756(["1. Inicio (Inicio)"])
    n2347(["2. Merge"])
    n1757["3. Generar Codigo de Verificacion"]
    n1758["4. Enviar Codigo a Correo Electronico"]
    n2352["5. Mostrar formulario de verificación con opciones: Verificar, Reenviar código y Cancelar"]
    n2353(["6. Merge"])
    n1762["7. Ingresar Codigo de Verificacion"]
    n2354["8. Seleccionar opción"]
    n2355{{"9. ¿Opción seleccionada?"}}
    n2356["10. Validar código ingresado"]
    n2360{{"11. ¿Envíos realizados < 5?"}}
    n2364(["12. Merge"])
    n3241{{"13. ¿Intentos fallidos < 3?"}}
    n2361["14. Mostrar mensaje de límite de envíos alcanzado con opción Aceptar"]
    n2365["15. Cerrar ventana de verificación (correo no verificado)"]
    n1763{{"16. ¿Codigo valido?"}}
    n3242["17. Mostrar mensaje de intentos agotados con opción Aceptar"]
    n2362(["18. Merge"])
    n1765(["19. Final de actividad (Final)"])
    n1764["20. Registrar correo como verificado"]
    n1767["21. Mostrar mensaje de código inválido con opción Aceptar"]
    n2363["22. Seleccionar #quot;Aceptar#quot;"]
    n2359["23. Seleccionar #quot;Aceptar#quot;"]
    n2351["24. Mostrar mensaje de error de red con opción Aceptar"]
    n2349["25. correo"]
    n2357["26. correoVerificado"]
    n2346["27. correo"]
    n2358["28. correoVerificado"]
    n2350["29. Error de red al enviar el correo"]
    n2348["30. Region Interrumpible"]
    n1757 --> n1758
    n1763 -->|"Sí"| n1764
    n1763 -->|"No"| n1767
    n1756 --> n2347
    n2347 --> n1757
    n2346 -.-> n2349
    n2350 -.-> n2351
    n1758 --> n2352
    n2352 --> n2353
    n2353 --> n1762
    n1762 --> n2354
    n2354 --> n2355
    n2355 -->|"Verificar"| n2356
    n2357 -.-> n2358
    n1764 --> n1765
    n1767 --> n2359
    n2359 --> n2353
    n2355 -->|"Reenviar código"| n2360
    n2360 -->|"Sí"| n2347
    n2360 -->|"No"| n2361
    n2351 --> n2362
    n2361 --> n2362
    n2362 --> n2363
    n2363 --> n2364
    n2355 -->|"Cancelar"| n2364
    n2364 --> n2365
    n2365 --> n1765
    n2356 --> n3241
    n3241 -->|"Sí"| n1763
    n3241 -->|"No"| n3242
    n3242 --> n2362
```
