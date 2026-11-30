<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_29_11_2026_v15.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DA-ACC-001 Cargar Interfaz

- **ID estable:** `DA-ACC-001` · **ea_guid:** `{9A2E150B-9E8F-F571-BCDA-89C410601B90}`
- **Paquete:** Model / Diagrama de actividades / Acceso y Seguridad / ACC-001 Cargar Interfaz
- **Caso de uso:** CU-ACC-001 Cargar Interfaz

## Carriles

- **Actor:** nodos 1, 2
- **Sistema:** nodos 3, 4, 5, 6

## Nodos

| # | Tipo | Nombre | Carril |
|---|---|---|---|
| 1 | StateNode | Inicio (Inicio) | Actor |
| 2 | Action | Abre la aplicacion | Actor |
| 3 | Action | Carga interfaz de arranque | Sistema |
| 4 | Action | Cargar Datos Iniciales De Empresa | Sistema |
| 5 | Action | Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña | Sistema |
| 6 | StateNode | Final de actividad (FInal) | Sistema |

## Decisiones

_No hay decisiones._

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

## Diagrama

```mermaid
flowchart TD
    n1831(["1. Inicio (Inicio)"])
    n1835["2. Abre la aplicacion"]
    n1837["3. Carga interfaz de arranque"]
    n1839["4. Cargar Datos Iniciales De Empresa"]
    n1836["5. Mostrar opciones de acceso: Iniciar Sesión, Crear Perfil y Recuperar Contraseña"]
    n1834(["6. Final de actividad (FInal)"])
    n1831 --> n1835
    n1835 --> n1837
    n1836 --> n1834
    n1837 --> n1839
    n1839 --> n1836
```
