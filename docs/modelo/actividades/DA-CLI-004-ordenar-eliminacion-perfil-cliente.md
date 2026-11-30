<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-CLI-004 Ordenar Eliminacion Perfil Cliente

- **ID estable:** `DA-CLI-004` · **ea_guid:** `{AA7839C5-C921-0E00-B8D6-2CB55FED7C98}`
- **Paquete:** Model / Diagrama de actividades / Clientes / CLI-004 Ordenar Eliminacion Perfil Cliente
- **Caso de uso:** CU-CLI-004 Ordenar Eliminacion Perfil Cliente

## Carriles

- **Actor:** nodos 1, 2, 4, 5, 11
- **Sistema:** nodos 3, 6, 7, 8, 9, 10, 12, 13, 14, 15, 16, 17, 18

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Seleccionar "Ordenar Eliminación de Perfil" | Actor |
| 3 | Action | Mostrar confirmación de solicitud con opciones: Confirmar y Cancelar | Sistema |
| 4 | Action | Seleccionar opción | Actor |
| 5 | Decision | ¿Opción seleccionada? | Actor |
| 6 | Action | Registrar Solicitud de Eliminación | Sistema |
| 7 | Action | Mostrar mensaje de solicitud cancelada con opción Aceptar | Sistema |
| 8 | Action | Enviar notificación de la solicitud al Administrador | Sistema |
| 9 | MergeNode | Merge | Sistema |
| 10 | Action | Mostrar mensaje de solicitud registrada con opción Aceptar | Sistema |
| 11 | Action | Seleccionar "Aceptar" | Actor |
| 12 | Action | Cerrar mensaje y mostrar menú de gestión del cliente | Sistema |
| 13 | StateNode | Final de actividad (Final) | Sistema |
| 14 | Action | Mostrar mensaje de error de base de datos con opción Aceptar | Sistema |
| 15 | ActionPin | Solicitud de Eliminación | Sistema |
| 16 | Event | Error al conectar a la base de datos | Sistema |
| 17 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 18 | Object «datastore» | Solicitud de Eliminación | Sistema |

## Decisiones

- **5. ¿Opción seleccionada?**
  - [Confirmar] → 6. Registrar Solicitud de Eliminación
  - [Cancelar] → 7. Mostrar mensaje de solicitud cancelada con opción Aceptar

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow | Confirmar |
| 5 | 7 | ControlFlow | Cancelar |
| 6 | 8 | ControlFlow |  |
| 7 | 9 | ControlFlow |  |
| 8 | 10 | ControlFlow |  |
| 9 | 11 | ControlFlow |  |
| 10 | 9 | ControlFlow |  |
| 11 | 12 | ControlFlow |  |
| 12 | 13 | ControlFlow |  |
| 14 | 9 | ControlFlow |  |
| 15 | 18 | ObjectFlow |  |
| 16 | 14 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1876(["1. Inicio (Inicio)"])
    n1865["2. Seleccionar #quot;Ordenar Eliminación de Perfil#quot;"]
    n1866["3. Mostrar confirmación de solicitud con opciones: Confirmar y Cancelar"]
    n1867["4. Seleccionar opción"]
    n1868{{"5. ¿Opción seleccionada?"}}
    n1870["6. Registrar Solicitud de Eliminación"]
    n1869["7. Mostrar mensaje de solicitud cancelada con opción Aceptar"]
    n1872["8. Enviar notificación de la solicitud al Administrador"]
    n2377(["9. Merge"])
    n1873["10. Mostrar mensaje de solicitud registrada con opción Aceptar"]
    n2378["11. Seleccionar #quot;Aceptar#quot;"]
    n2379["12. Cerrar mensaje y mostrar menú de gestión del cliente"]
    n1877(["13. Final de actividad (Final)"])
    n1880["14. Mostrar mensaje de error de base de datos con opción Aceptar"]
    n1881["15. Solicitud de Eliminación"]
    n1879["16. Error al conectar a la base de datos"]
    n1878["17. Region Interrumpible"]
    n1871["18. Solicitud de Eliminación"]
    n1865 --> n1866
    n1866 --> n1867
    n1867 --> n1868
    n1868 -->|"Confirmar"| n1870
    n1868 -->|"Cancelar"| n1869
    n1870 --> n1872
    n1872 --> n1873
    n1876 --> n1865
    n1879 -.-> n1880
    n1881 -.-> n1871
    n1869 --> n2377
    n1873 --> n2377
    n1880 --> n2377
    n2377 --> n2378
    n2378 --> n2379
    n2379 --> n1877
```
