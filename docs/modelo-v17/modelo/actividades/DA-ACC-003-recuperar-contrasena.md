<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_05_12_2026_v17.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-003 Recuperar Contraseña

- **ID estable:** `DA-ACC-003` · **ea_guid:** `{ADA6D753-B5BE-06CC-B9CC-E4259E9809DB}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-003 Recuperar Contraseña
- **Caso de uso:** CU-ACC-003 Recuperar Contraseña

## Carriles

- **Actor:** nodos 1, 2, 4, 11, 12, 15, 17, 18, 19
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 13, 14, 16, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Recuperar Contraseña" | Actor |
| 3 | Action | Mostrar formulario de recuperación con opciones: Enviar y Cancelar | Sistema |
| 4 | Action | Ingresar correo o usuario registrado y seleccionar "Enviar" | Actor |
| 5 | Action | Buscar cuenta asociada | Sistema |
| 6 | Decision | ¿Cuenta encontrada? | Sistema |
| 7 | Action | Mostrar mensaje de cuenta no encontrada con opción Aceptar | Sistema |
| 8 | Action | Generar enlace de recuperación | Sistema |
| 9 | MergeNode | Merge | Sistema |
| 10 | Action | Enviar enlace al correo registrado | Sistema |
| 11 | Action | Seleccionar "Aceptar" | Actor |
| 12 | Action | Abrir el enlace de recuperación recibido | Actor |
| 13 | Action | Cerrar mensaje y mostrar pantalla de inicio | Sistema |
| 14 | MergeNode | Merge | Sistema |
| 15 | StateNode | Final de actividad (Fin) | Actor |
| 16 | Action | Mostrar formulario de nueva contraseña con opciones: Guardar y Cancelar | Sistema |
| 17 | Action | Ingresar nueva contraseña | Actor |
| 18 | Action | Confirmar nueva contraseña | Actor |
| 19 | Action | Seleccionar "Guardar" | Actor |
| 20 | Decision | ¿Confirmación coincide? | Sistema |
| 21 | Decision | ¿Contraseña segura? | Sistema |
| 22 | Action | Mostrar mensaje de confirmación distinta con opción Aceptar | Sistema |
| 23 | Action | Actualizar contraseña en el almacén Usuario | Sistema |
| 24 | Action | Mostrar mensaje de contraseña no segura con opción Aceptar | Sistema |
| 25 | Action | Reiniciar intentos y activar la cuenta bloqueada (Desbloquear cuenta) | Sistema |
| 26 | Action | Mostrar mensaje de cambio exitoso con opción Aceptar | Sistema |
| 27 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 28 | Action | Mostrar mensaje de error de red con opción Aceptar | Sistema |
| 29 | ActionPin | Usuario | Sistema |
| 30 | ActionPin | Usuario | Sistema |
| 31 | Event | Error al conectar a la base de datos | Sistema |
| 32 | Event | Error al conectar a la base de datos | Sistema |
| 33 | Event | Error de red al enviar el correo | Sistema |
| 34 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 35 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 36 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 37 | Object «datastore» | Usuario | Sistema |
| 38 | Object «datastore» | Usuario | Sistema |

## Decisiones

- **6. ¿Cuenta encontrada?**
  - [No] → 7. Mostrar mensaje de cuenta no encontrada con opción Aceptar
  - [Sí] → 8. Generar enlace de recuperación
- **20. ¿Confirmación coincide?**
  - [Sí] → 21. ¿Contraseña segura?
  - [No] → 22. Mostrar mensaje de confirmación distinta con opción Aceptar
- **21. ¿Contraseña segura?**
  - [Sí] → 23. Actualizar contraseña en el almacén Usuario
  - [No] → 24. Mostrar mensaje de contraseña no segura con opción Aceptar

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
| 6 | 7 | ControlFlow | No |
| 6 | 8 | ControlFlow | Sí |
| 7 | 9 | ControlFlow |  |
| 8 | 10 | ControlFlow |  |
| 9 | 11 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 11 | 13 | ControlFlow |  |
| 12 | 14 | ControlFlow |  |
| 13 | 15 | ControlFlow |  |
| 14 | 16 | ControlFlow |  |
| 16 | 17 | ControlFlow |  |
| 17 | 18 | ControlFlow |  |
| 18 | 19 | ControlFlow |  |
| 19 | 20 | ControlFlow |  |
| 20 | 21 | ControlFlow | Sí |
| 20 | 22 | ControlFlow | No |
| 21 | 23 | ControlFlow | Sí |
| 21 | 24 | ControlFlow | No |
| 22 | 14 | ControlFlow |  |
| 23 | 25 | ControlFlow |  |
| 24 | 14 | ControlFlow |  |
| 25 | 26 | ControlFlow |  |
| 26 | 9 | ControlFlow |  |
| 27 | 9 | ControlFlow |  |
| 28 | 9 | ControlFlow |  |
| 30 | 38 | ObjectFlow |  |
| 31 | 27 | InterruptFlow |  |
| 32 | 27 | InterruptFlow |  |
| 33 | 28 | InterruptFlow |  |
| 37 | 29 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1731(["1. Inicio (Inicio)"])
    n1732["2. Seleccionar #quot;Recuperar Contraseña#quot;"]
    n1733["3. Mostrar formulario de recuperación con opciones: Enviar y Cancelar"]
    n1734["4. Ingresar correo o usuario registrado y seleccionar #quot;Enviar#quot;"]
    n1735["5. Buscar cuenta asociada"]
    n1736{{"6. ¿Cuenta encontrada?"}}
    n1737["7. Mostrar mensaje de cuenta no encontrada con opción Aceptar"]
    n1738["8. Generar enlace de recuperación"]
    n2325(["9. Merge"])
    n1739["10. Enviar enlace al correo registrado"]
    n2326["11. Seleccionar #quot;Aceptar#quot;"]
    n1740["12. Abrir el enlace de recuperación recibido"]
    n2327["13. Cerrar mensaje y mostrar pantalla de inicio"]
    n3235(["14. Merge"])
    n1744(["15. Final de actividad (Fin)"])
    n2322["16. Mostrar formulario de nueva contraseña con opciones: Guardar y Cancelar"]
    n1741["17. Ingresar nueva contraseña"]
    n2323["18. Confirmar nueva contraseña"]
    n2324["19. Seleccionar #quot;Guardar#quot;"]
    n3236{{"20. ¿Confirmación coincide?"}}
    n3237{{"21. ¿Contraseña segura?"}}
    n3238["22. Mostrar mensaje de confirmación distinta con opción Aceptar"]
    n1742["23. Actualizar contraseña en el almacén Usuario"]
    n3239["24. Mostrar mensaje de contraseña no segura con opción Aceptar"]
    n3240["25. Reiniciar intentos y activar la cuenta bloqueada (Desbloquear cuenta)"]
    n1743["26. Mostrar mensaje de cambio exitoso con opción Aceptar"]
    n1748["27. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2321["28. Mostrar mensaje de error de red con opción Aceptar"]
    n1750["29. Usuario"]
    n1752["30. Usuario"]
    n1747["31. Error al conectar a la base de datos"]
    n1753["32. Error al conectar a la base de datos"]
    n2320["33. Error de red al enviar el correo"]
    n1746["34. Region Interrumpible"]
    n1749["35. Region Interrumpible"]
    n2319["36. Region Interrumpible"]
    n1745["37. Usuario"]
    n1751["38. Usuario"]
    n1731 --> n1732
    n1732 --> n1733
    n1733 --> n1734
    n1734 --> n1735
    n1735 --> n1736
    n1736 -->|"No"| n1737
    n1736 -->|"Sí"| n1738
    n1738 --> n1739
    n1739 --> n1740
    n1745 -.-> n1750
    n1747 -.-> n1748
    n1752 -.-> n1751
    n1753 -.-> n1748
    n2320 -.-> n2321
    n2322 --> n1741
    n1741 --> n2323
    n2323 --> n2324
    n1737 --> n2325
    n2321 --> n2325
    n1748 --> n2325
    n1743 --> n2325
    n2325 --> n2326
    n2326 --> n2327
    n2327 --> n1744
    n1740 --> n3235
    n3235 --> n2322
    n2324 --> n3236
    n3236 -->|"Sí"| n3237
    n3236 -->|"No"| n3238
    n3237 -->|"Sí"| n1742
    n3237 -->|"No"| n3239
    n3238 --> n3235
    n3239 --> n3235
    n1742 --> n3240
    n3240 --> n1743
```
