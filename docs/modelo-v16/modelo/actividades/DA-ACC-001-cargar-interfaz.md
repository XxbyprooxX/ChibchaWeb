<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-001 Cargar Interfaz

- **ID estable:** `DA-ACC-001` · **ea_guid:** `{9A2E150B-9E8F-F571-BCDA-89C410601B90}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-001 Cargar Interfaz
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4, 5, 6, 7, 8, 9, 10, 11, 12

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Abre la aplicacion | Actor |
| 3 | Action | Carga interfaz de arranque | Sistema |
| 4 | Action | Cargar Datos Iniciales De Empresa | Sistema |
| 5 | Decision | ¿Datos iniciales completos? | Sistema |
| 6 | Action | Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña | Sistema |
| 7 | Action | Mostrar mensaje de datos iniciales incompletos y cerrar la aplicación | Sistema |
| 8 | StateNode | Final de actividad (FInal) | Sistema |
| 9 | StateNode | Final de actividad (Final de actividad (cierre)) | Sistema |
| 10 | Action | Mostrar mensaje de error de base de datos y cerrar la aplicación | Sistema |
| 11 | Event | Error al conectar a la base de datos | Sistema |
| 12 | InterruptibleActivityRegion | Region Interrumpible | Sistema |

## Decisiones

- **5. ¿Datos iniciales completos?**
  - [Sí] → 6. Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña
  - [No] → 7. Mostrar mensaje de datos iniciales incompletos y cerrar la aplicación

## Fork / Join

_No hay nodos fork/join._

## Flujos

| Desde | Hacia | Tipo | Guarda / etiqueta |
|---|---|---|---|
| 1 | 2 | ControlFlow |  |
| 2 | 3 | ControlFlow |  |
| 3 | 4 | ControlFlow |  |
| 4 | 5 | ControlFlow |  |
| 5 | 6 | ControlFlow | Sí |
| 5 | 7 | ControlFlow | No |
| 6 | 8 | ControlFlow |  |
| 7 | 9 | ControlFlow |  |
| 10 | 9 | ControlFlow |  |
| 11 | 10 | InterruptFlow |  |

## Diagrama

```mermaid
flowchart TD
    n1831(["1. Inicio (Inicio)"])
    n1835["2. Abre la aplicacion"]
    n1837["3. Carga interfaz de arranque"]
    n1839["4. Cargar Datos Iniciales De Empresa"]
    n3229{{"5. ¿Datos iniciales completos?"}}
    n1836["6. Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña"]
    n3230["7. Mostrar mensaje de datos iniciales incompletos y cerrar la aplicación"]
    n1834(["8. Final de actividad (FInal)"])
    n3234(["9. Final de actividad (Final de actividad (cierre))"])
    n3233["10. Mostrar mensaje de error de base de datos y cerrar la aplicación"]
    n3232["11. Error al conectar a la base de datos"]
    n3231["12. Region Interrumpible"]
    n1831 --> n1835
    n1835 --> n1837
    n1836 --> n1834
    n1837 --> n1839
    n1839 --> n3229
    n3229 -->|"Sí"| n1836
    n3229 -->|"No"| n3230
    n3232 -.-> n3233
    n3230 --> n3234
    n3233 --> n3234
```
