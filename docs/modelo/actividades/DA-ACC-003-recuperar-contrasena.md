<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-003 Recuperar Contraseña

- **ID estable:** `DA-ACC-003` · **ea_guid:** `{ADA6D753-B5BE-06CC-B9CC-E4259E9809DB}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-003 Recuperar Contraseña
- **Caso de uso:** CU-ACC-003 Recuperar Contraseña

## Carriles

- **Actor:** nodos 1, 2, 4, 11, 12, 15, 16, 17, 18
- **Sistema:** nodos 3, 5, 6, 7, 8, 9, 10, 13, 14, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32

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
| 14 | Action | Mostrar formulario de nueva contraseña con opciones: Guardar y Cancelar | Sistema |
| 15 | StateNode | Final de actividad (Fin) | Actor |
| 16 | Action | Ingresar nueva contraseña | Actor |
| 17 | Action | Confirmar nueva contraseña | Actor |
| 18 | Action | Seleccionar "Guardar" | Actor |
| 19 | Action | Actualizar contraseña en el almacén Usuario | Sistema |
| 20 | Action | Mostrar mensaje de cambio exitoso con opción Aceptar | Sistema |
| 21 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 22 | Action | Mostrar mensaje de error de red con opción Aceptar | Sistema |
| 23 | ActionPin | Usuario | Sistema |
| 24 | ActionPin | Usuario | Sistema |
| 25 | Event | Error al conectar a la base de datos | Sistema |
| 26 | Event | Error al conectar a la base de datos | Sistema |
| 27 | Event | Error de red al enviar el correo | Sistema |
| 28 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 29 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 30 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 31 | Object «datastore» | Usuario | Sistema |
| 32 | Object «datastore» | Usuario | Sistema |

## Decisiones

- **6. ¿Cuenta encontrada?**
  - [No] → 7. Mostrar mensaje de cuenta no encontrada con opción Aceptar
  - [Sí] → 8. Generar enlace de recuperación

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
| 20 | 9 | ControlFlow |  |
| 21 | 9 | ControlFlow |  |
| 22 | 9 | ControlFlow |  |
| 24 | 32 | ObjectFlow |  |
| 25 | 21 | InterruptFlow |  |
| 26 | 21 | InterruptFlow |  |
| 27 | 22 | InterruptFlow |  |
| 31 | 23 | ObjectFlow |  |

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
    n2322["14. Mostrar formulario de nueva contraseña con opciones: Guardar y Cancelar"]
    n1744(["15. Final de actividad (Fin)"])
    n1741["16. Ingresar nueva contraseña"]
    n2323["17. Confirmar nueva contraseña"]
    n2324["18. Seleccionar #quot;Guardar#quot;"]
    n1742["19. Actualizar contraseña en el almacén Usuario"]
    n1743["20. Mostrar mensaje de cambio exitoso con opción Aceptar"]
    n1748["21. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2321["22. Mostrar mensaje de error de red con opción Aceptar"]
    n1750["23. Usuario"]
    n1752["24. Usuario"]
    n1747["25. Error al conectar a la base de datos"]
    n1753["26. Error al conectar a la base de datos"]
    n2320["27. Error de red al enviar el correo"]
    n1746["28. Region Interrumpible"]
    n1749["29. Region Interrumpible"]
    n2319["30. Region Interrumpible"]
    n1745["31. Usuario"]
    n1751["32. Usuario"]
    n1731 --> n1732
    n1732 --> n1733
    n1733 --> n1734
    n1734 --> n1735
    n1735 --> n1736
    n1736 -->|"No"| n1737
    n1736 -->|"Sí"| n1738
    n1738 --> n1739
    n1739 --> n1740
    n1742 --> n1743
    n1745 -.-> n1750
    n1747 -.-> n1748
    n1752 -.-> n1751
    n1753 -.-> n1748
    n2320 -.-> n2321
    n1740 --> n2322
    n2322 --> n1741
    n1741 --> n2323
    n2323 --> n2324
    n2324 --> n1742
    n1737 --> n2325
    n2321 --> n2325
    n1748 --> n2325
    n1743 --> n2325
    n2325 --> n2326
    n2326 --> n2327
    n2327 --> n1744
```
