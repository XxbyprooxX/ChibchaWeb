<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CLI-003 Eliminar Perfil Cliente

- **ID estable:** `DA-CLI-003` · **ea_guid:** `{8AC02147-6D0B-C0CF-B44A-E721936AA206}`
- **Paquete:** Model / Diagrama de actividades / Clientes / CLI-003 Eliminar Perfil Cliente
- **Caso de uso:** CU-CLI-003 Eliminar Perfil Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 6, 7, 12
- **Sistema:** nodos 3, 5, 8, 9, 10, 11, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Solicitudes de Eliminacion" | Actor |
| 3 | Action | Mostrar lista de solicitudes de eliminación con opción Seleccionar | Sistema |
| 4 | Action | Seleccionar Solicitud de Eliminacion | Actor |
| 5 | Action | Mostrar detalles de la solicitud y datos del cliente con opciones: Eliminar y Cancelar | Sistema |
| 6 | Action | Seleccionar opción | Actor |
| 7 | Decision | ¿Opción seleccionada? | Actor |
| 8 | Action | Eliminar Registro del Cliente | Sistema |
| 9 | Action | Mostrar mensaje de operación cancelada con opción Aceptar | Sistema |
| 10 | Action | Mostrar mensaje de eliminación exitosa con opción Aceptar | Sistema |
| 11 | MergeNode | Merge | Sistema |
| 12 | Action | Seleccionar "Aceptar" | Actor |
| 13 | Action | Cerrar mensaje y mostrar menú de gestión del cliente | Sistema |
| 14 | StateNode | Final de actividad (Final) | Sistema |
| 15 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 16 | ActionPin | Cliente | Sistema |
| 17 | ActionPin | Cliente | Sistema |
| 18 | ActionPin | Solicitud de Eliminación | Sistema |
| 19 | ActionPin | Solicitud de Eliminación | Sistema |
| 20 | Event | Error al conectar a la base de datos | Sistema |
| 21 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 22 | Object «datastore» | Cliente | Sistema |
| 23 | Object «datastore» | Solicitud de Eliminación | Sistema |

## Decisiones

- **7. ¿Opción seleccionada?**
  - [Eliminar] → 8. Eliminar Registro del Cliente
  - [Cancelar] → 9. Mostrar mensaje de operación cancelada con opción Aceptar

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
| 7 | 8 | ControlFlow | Eliminar |
| 7 | 9 | ControlFlow | Cancelar |
| 8 | 10 | ControlFlow |  |
| 9 | 11 | ControlFlow |  |
| 10 | 11 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 13 | 14 | ControlFlow |  |
| 15 | 11 | ControlFlow |  |
| 17 | 22 | ObjectFlow |  |
| 20 | 15 | InterruptFlow |  |
| 22 | 16 | ObjectFlow |  |
| 23 | 18 | ObjectFlow |  |
| 23 | 19 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1894(["1. Inicio (Inicio)"])
    n1882["2. Seleccionar #quot;Solicitudes de Eliminacion#quot;"]
    n1899["3. Mostrar lista de solicitudes de eliminación con opción Seleccionar"]
    n1902["4. Seleccionar Solicitud de Eliminacion"]
    n1883["5. Mostrar detalles de la solicitud y datos del cliente con opciones: Eliminar y Cancelar"]
    n1884["6. Seleccionar opción"]
    n1885{{"7. ¿Opción seleccionada?"}}
    n1887["8. Eliminar Registro del Cliente"]
    n1886["9. Mostrar mensaje de operación cancelada con opción Aceptar"]
    n1889["10. Mostrar mensaje de eliminación exitosa con opción Aceptar"]
    n2374(["11. Merge"])
    n2375["12. Seleccionar #quot;Aceptar#quot;"]
    n2376["13. Cerrar mensaje y mostrar menú de gestión del cliente"]
    n1895(["14. Final de actividad (Final)"])
    n1890["15. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1896["16. Cliente"]
    n1898["17. Cliente"]
    n1901["18. Solicitud de Eliminación"]
    n1903["19. Solicitud de Eliminación"]
    n1897["20. Error al conectar a la base de datos"]
    n1891["21. Region Interrumpible"]
    n1888["22. Cliente"]
    n1900["23. Solicitud de Eliminación"]
    n1882 --> n1899
    n1883 --> n1884
    n1884 --> n1885
    n1885 -->|"Eliminar"| n1887
    n1885 -->|"Cancelar"| n1886
    n1887 --> n1889
    n1888 -.-> n1896
    n1894 --> n1882
    n1897 -.-> n1890
    n1898 -.-> n1888
    n1899 --> n1902
    n1900 -.-> n1901
    n1900 -.-> n1903
    n1902 --> n1883
    n1889 --> n2374
    n1886 --> n2374
    n1890 --> n2374
    n2374 --> n2375
    n2375 --> n2376
    n2376 --> n1895
```
