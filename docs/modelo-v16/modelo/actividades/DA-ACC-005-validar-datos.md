<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-005 Validar Datos

- **ID estable:** `DA-ACC-005` · **ea_guid:** `{B0420BF9-94B7-C87B-A290-C01B9EE24D53}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-005 Validar Datos
- **Caso de uso:** CU-ACC-005 Validar Datos

## Carriles

- **Sistema:** nodos 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Sistema |
| 2 | Action | Verificar estructura de los datos según el rol | Sistema |
| 3 | Decision | ¿Estructura de Datos Valida? | Sistema |
| 4 | Action | Asignar resultado: estructura no válida | Sistema |
| 5 | Action | Verificar que los datos registrados por el usuario no estén en la base de datos | Sistema |
| 6 | MergeNode | Merge | Sistema |
| 7 | Decision | ¿Datos ya estan registrados? | Sistema |
| 8 | Action | Retornar resultado de la validación | Sistema |
| 9 | Action | Asignar resultado: datos ya registrados | Sistema |
| 10 | Action | Verificar si el usurio es Cliente | Sistema |
| 11 | StateNode | Final de actividad (Final) | Sistema |
| 12 | Decision | ¿Es Cliente? | Sistema |
| 13 | Action | Verificar datos de la Tarjeta de Credito | Sistema |
| 14 | MergeNode | Merge | Sistema |
| 15 | Decision | ¿Tarjeta válida? | Sistema |
| 16 | Action | Asignar resultado: datos válidos | Sistema |
| 17 | Action | Asignar resultado: tarjeta no válida | Sistema |
| 18 | Action | Asignar resultado: error de conexión a la base de datos | Sistema |
| 19 | ActionPin | datosValidos | Sistema |
| 20 | ActionPin | Usuario | Sistema |
| 21 | ActionPin | Empleado | Sistema |
| 22 | ActionPin | Cliente | Sistema |
| 23 | ActionPin | Distribuidor | Sistema |
| 24 | ActionPin | datosRegistro | Sistema |
| 25 | ActivityParameter | datosValidos | Sistema |
| 26 | ActivityParameter | datosRegistro | Sistema |
| 27 | Event | Error al conectar a la base de datos | Sistema |
| 28 | InterruptibleActivityRegion | Region Interrumpible | Sistema |
| 29 | Object «datastore» | Usuario | Sistema |
| 30 | Object «datastore» | Cliente | Sistema |
| 31 | Object «datastore» | Empleado | Sistema |
| 32 | Object «datastore» | Distribuidor | Sistema |

## Decisiones

- **3. ¿Estructura de Datos Valida?**
  - [No] → 4. Asignar resultado: estructura no válida
  - [Sí] → 5. Verificar que los datos registrados por el usuario no estén en la base de datos
- **7. ¿Datos ya estan registrados?**
  - [Sí] → 9. Asignar resultado: datos ya registrados
  - [No] → 10. Verificar si el usurio es Cliente
- **12. ¿Es Cliente?**
  - [Sí] → 13. Verificar datos de la Tarjeta de Credito
  - [No] → 14. Merge
- **15. ¿Tarjeta válida?**
  - [No] → 17. Asignar resultado: tarjeta no válida
  - [Sí] → 14. Merge

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow | No |
| 3 | 5 | ControlFlow | Sí |
| 4 | 6 | ControlFlow |  |
| 5 | 7 | ControlFlow |  |
| 6 | 8 | ControlFlow |  |
| 7 | 9 | ControlFlow | Sí |
| 7 | 10 | ControlFlow | No |
| 8 | 11 | ControlFlow |  |
| 9 | 6 | ControlFlow |  |
| 10 | 12 | ControlFlow |  |
| 12 | 13 | ControlFlow | Sí |
| 12 | 14 | ControlFlow | No |
| 13 | 15 | ControlFlow |  |
| 14 | 16 | ControlFlow |  |
| 15 | 17 | ControlFlow | No |
| 15 | 14 | ControlFlow | Sí |
| 16 | 6 | ControlFlow |  |
| 17 | 6 | ControlFlow |  |
| 18 | 6 | ControlFlow |  |
| 19 | 25 | ObjectFlow |  |
| 26 | 24 | ObjectFlow |  |
| 27 | 18 | InterruptFlow |  |
| 29 | 20 | ObjectFlow |  |
| 30 | 22 | ObjectFlow |  |
| 31 | 21 | ObjectFlow |  |
| 32 | 23 | ObjectFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1774(["1. Inicio (Inicio)"])
    n1769["2. Verificar estructura de los datos según el rol"]
    n1770{{"3. ¿Estructura de Datos Valida?"}}
    n1771["4. Asignar resultado: estructura no válida"]
    n1777["5. Verificar que los datos registrados por el usuario no estén en la base de datos"]
    n2345(["6. Merge"])
    n1783{{"7. ¿Datos ya estan registrados?"}}
    n1773["8. Retornar resultado de la validación"]
    n1785["9. Asignar resultado: datos ya registrados"]
    n1795["10. Verificar si el usurio es Cliente"]
    n1786(["11. Final de actividad (Final)"])
    n1796{{"12. ¿Es Cliente?"}}
    n1794["13. Verificar datos de la Tarjeta de Credito"]
    n1797(["14. Merge"])
    n2342{{"15. ¿Tarjeta válida?"}}
    n2344["16. Asignar resultado: datos válidos"]
    n2343["17. Asignar resultado: tarjeta no válida"]
    n1784["18. Asignar resultado: error de conexión a la base de datos"]
    n1775["19. datosValidos"]
    n1779["20. Usuario"]
    n1787["21. Empleado"]
    n1788["22. Cliente"]
    n1789["23. Distribuidor"]
    n2341["24. datosRegistro"]
    n1776["25. datosValidos"]
    n2340["26. datosRegistro"]
    n1782["27. Error al conectar a la base de datos"]
    n1781["28. Region Interrumpible"]
    n1778["29. Usuario"]
    n1790["30. Cliente"]
    n1791["31. Empleado"]
    n1792["32. Distribuidor"]
    n1769 --> n1770
    n1770 -->|"No"| n1771
    n1770 -->|"Sí"| n1777
    n1774 --> n1769
    n1777 --> n1783
    n1778 -.-> n1779
    n1782 -.-> n1784
    n1783 -->|"Sí"| n1785
    n1783 -->|"No"| n1795
    n1790 -.-> n1788
    n1791 -.-> n1787
    n1792 -.-> n1789
    n1795 --> n1796
    n1796 -->|"Sí"| n1794
    n1796 -->|"No"| n1797
    n2340 -.-> n2341
    n1794 --> n2342
    n2342 -->|"No"| n2343
    n2342 -->|"Sí"| n1797
    n1797 --> n2344
    n1771 --> n2345
    n1785 --> n2345
    n2343 --> n2345
    n2344 --> n2345
    n1784 --> n2345
    n2345 --> n1773
    n1773 --> n1786
    n1775 -.-> n1776
```
