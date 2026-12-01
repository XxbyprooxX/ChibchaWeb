<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CLI-002 Modificar Perfil Cliente

- **ID estable:** `DA-CLI-002` · **ea_guid:** `{909B4E96-3865-877C-AEA6-2D384E705F1F}`
- **Paquete:** Model / Diagrama de actividades / Clientes / CLI-002 Modificar Perfil Cliente
- **Caso de uso:** CU-CLI-002 Modificar Perfil Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 6, 13, 14
- **Sistema:** nodos 3, 7, 8, 9, 10, 11, 12, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Modificar Perfil" | Actor |
| 3 | Action | Mostrar formulario con datos actuales y opciones: Guardar y Cancelar | Sistema |
| 4 | MergeNode | Merge | Actor |
| 5 | Action | Editar Datos Personales y Modo de Pago | Actor |
| 6 | Action | Seleccionar "Guardar" | Actor |
| 7 | Action | Capturar datos modificados | Sistema |
| 8 | Action | ACC-005 Validar Datos | Sistema |
| 9 | Action | Guardar Datos del Cliente en la Base de Datos | Sistema |
| 10 | Action | Mostrar mensaje de error en los datos con opción Aceptar | Sistema |
| 11 | Action | Mostrar mensaje de cambios guardados con opción Aceptar | Sistema |
| 12 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 13 | Action | Seleccionar "Aceptar" | Actor |
| 14 | Action | Seleccionar "Aceptar" | Actor |
| 15 | Action | Cerrar mensaje y mostrar menú de gestión del cliente | Sistema |
| 16 | ActionPin | Cliente | Sistema |
| 17 | ActionPin | Cliente | Sistema |
| 18 | ActionPin | datosCliente | Sistema |
| 19 | ActionPin | datosCliente | Sistema |
| 20 | ActionPin | datosValidos | Sistema |
| 21 | Decision | ¿Datos Válidos? | Sistema |
| 22 | Event | Error al conectar a la base de datos | Sistema |
| 23 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 24 | MergeNode | Merge | Sistema |
| 25 | Object «datastore» | Cliente | Sistema |
| 26 | StateNode | Final de actividad (Fin) | Sistema |

## Decisiones

- **21. ¿Datos Válidos?**
  - [Sí] → 9. Guardar Datos del Cliente en la Base de Datos
  - [No] → 10. Mostrar mensaje de error en los datos con opción Aceptar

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
| 9 | 11 | ControlFlow |  |
| 10 | 13 | ControlFlow |  |
| 11 | 24 | ControlFlow |  |
| 12 | 24 | ControlFlow |  |
| 13 | 4 | ControlFlow |  |
| 14 | 15 | ControlFlow |  |
| 15 | 26 | ControlFlow |  |
| 17 | 25 | ObjectFlow |  |
| 18 | 19 | ObjectFlow |  |
| 20 | 21 | ObjectFlow |  |
| 21 | 9 | ControlFlow | Sí |
| 21 | 10 | ControlFlow | No |
| 22 | 12 | InterruptFlow |  |
| 24 | 14 | ControlFlow |  |
| 25 | 16 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1916(["1. Inicio (Inicio)"])
    n1907["2. Seleccionar #quot;Modificar Perfil#quot;"]
    n1908["3. Mostrar formulario con datos actuales y opciones: Guardar y Cancelar"]
    n2467(["4. Merge"])
    n1910["5. Editar Datos Personales y Modo de Pago"]
    n1911["6. Seleccionar #quot;Guardar#quot;"]
    n2366["7. Capturar datos modificados"]
    n1926["8. ACC-005 Validar Datos"]
    n1905["9. Guardar Datos del Cliente en la Base de Datos"]
    n1906["10. Mostrar mensaje de error en los datos con opción Aceptar"]
    n1913["11. Mostrar mensaje de cambios guardados con opción Aceptar"]
    n1920["12. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n2370["13. Seleccionar #quot;Aceptar#quot;"]
    n2372["14. Seleccionar #quot;Aceptar#quot;"]
    n2373["15. Cerrar mensaje y mostrar menú de gestión del cliente"]
    n1918["16. Cliente"]
    n1924["17. Cliente"]
    n2367["18. datosCliente"]
    n2368["19. datosCliente"]
    n2369["20. datosValidos"]
    n1904{{"21. ¿Datos Válidos?"}}
    n1919["22. Error al conectar a la base de datos"]
    n1917["23. Region Interrumpible"]
    n2371(["24. Merge"])
    n1909["25. Cliente"]
    n1921(["26. Final de actividad (Fin)"])
    n1904 -->|"Sí"| n1905
    n1904 -->|"No"| n1906
    n1905 --> n1913
    n1907 --> n1908
    n1908 --> n2467
    n1909 -.-> n1918
    n1910 --> n1911
    n1916 --> n1907
    n1919 -.-> n1920
    n1924 -.-> n1909
    n1911 --> n2366
    n2366 --> n1926
    n2367 -.-> n2368
    n2369 -.-> n1904
    n1906 --> n2370
    n2370 --> n2467
    n1913 --> n2371
    n1920 --> n2371
    n2371 --> n2372
    n2372 --> n2373
    n2373 --> n1921
    n2467 --> n1910
```
