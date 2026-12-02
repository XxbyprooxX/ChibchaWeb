<!-- Generado por scripts/ea_export.py desde Nuevo_Modelado_and-CL_01_12_2026_v16.qea. NO EDITAR A MANO: se regenera desde el modelo. -->


# DS-ACC-005.2 Verificar tarjeta

- **ID estable:** `DS-ACC-005.2` · **ea_guid:** `{7F4D46B9-634F-4023-89C2-9C05D33C5E75}`
- **Caso de uso:** CU-ACC-005 Validar Datos

VerificarTarjeta.ejecutar(tarjeta, codigoSeguridad) (VerificarTarjeta.java, TarjetaCredito.java).

## Lifelines

| # | Lifeline | Tipo | Estereotipo | Clasificador | Nota |
|---|---|---|---|---|---|
| 1 | verificarTarjeta | Sequence |  | VerificarTarjeta | VerificarTarjeta verificarTarjeta = new VerificarTarjeta(franquicia, reloj). |
| 2 | nueva | Sequence |  | TarjetaCredito | Tarjeta nueva (tarjetaNueva(d)). |
| 3 |  | Sequence |  | FranquiciaTarjeta | Lo devuelve el Repository de franquicias (tarjeta.franquicia()); no tiene «create» en este diagrama porque lo ejemplifica el Repository. |
| 4 | reloj | Sequence |  | RelojDelSistema | RelojDelSistema reloj = new RelojDelSistema(). |
| 5 | franquicia | Sequence |  | PasarelaPagoSimulada | PasarelaPagoSimulada franquicia = new PasarelaPagoSimulada(). |
| 6 | r | Sequence |  | ResultadoValidacion | ResultadoValidacion de la Capa de Servicios; cada «create» está en una rama excluyente. |

## Fragmentos combinados

- **break** [!tarjeta.numeroSoloDigitos()]  FE-3 — 
- **break** [!tarjeta.verificarNumeroDigitos()]  FE-3 — 
- **break** [!tarjeta.verificarFranquicia()]  FE-3 — 
- **break** [!tarjeta.verificarDigitoControl()]  FE-3 — 
- **break** [!tarjeta.tieneTitular()]  FE-3 — 
- **break** [!tarjeta.tieneMesVencimientoValido()]  FE-3 — 
- **break** [!tarjeta.verificarVigencia(reloj.hoy())]  FE-3 — 
- **opt** [codigoSeguridad != null] — 
- **break** [!tarjeta.verificarCodigoSeguridad(codigoSeguridad)]  FE-3 — 
- **break** [!pasarela.validarTarjeta(tarjeta)]  FE-3 — La pasarela es la franquicia simulada (Adapter).

## Mensajes

| # | Desde | Hacia | Mensaje | Tipo | Fragmento(s) |
|---|---|---|---|---|---|
| 1 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | ejecutar(tarjeta, codigoSeguridad) | Synchronous |  |
| 2 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | franquicia() | Synchronous |  |
| 3 | verificarTarjeta : VerificarTarjeta | : FranquiciaTarjeta | nombre() | Synchronous |  |
| 4 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | numeroSoloDigitos() | Synchronous |  |
| 5 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("El número de tarjeta solo debe contener dígitos.") | Synchronous | break [!tarjeta.numeroSoloDigitos()] FE-3 |
| 6 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.numeroSoloDigitos()] FE-3 |
| 7 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | verificarNumeroDigitos() | Synchronous |  |
| 8 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("La longitud del número no corresponde a " + nombre + ".") | Synchronous | break [!tarjeta.verificarNumeroDigitos()] FE-3 |
| 9 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.verificarNumeroDigitos()] FE-3 |
| 10 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | verificarFranquicia() | Synchronous |  |
| 11 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("El número no corresponde a una tarjeta " + nombre + ".") | Synchronous | break [!tarjeta.verificarFranquicia()] FE-3 |
| 12 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.verificarFranquicia()] FE-3 |
| 13 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | verificarDigitoControl() | Synchronous |  |
| 14 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("El número de tarjeta no supera la verificación de dígito de control.") | Synchronous | break [!tarjeta.verificarDigitoControl()] FE-3 |
| 15 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.verificarDigitoControl()] FE-3 |
| 16 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | tieneTitular() | Synchronous |  |
| 17 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("Ingrese el nombre del titular de la tarjeta.") | Synchronous | break [!tarjeta.tieneTitular()] FE-3 |
| 18 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.tieneTitular()] FE-3 |
| 19 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | tieneMesVencimientoValido() | Synchronous |  |
| 20 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("Mes de vencimiento inválido.") | Synchronous | break [!tarjeta.tieneMesVencimientoValido()] FE-3 |
| 21 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.tieneMesVencimientoValido()] FE-3 |
| 22 | verificarTarjeta : VerificarTarjeta | reloj : RelojDelSistema | hoy() | Synchronous |  |
| 23 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | verificarVigencia(reloj.hoy()) | Synchronous |  |
| 24 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("La tarjeta está vencida.") | Synchronous | break [!tarjeta.verificarVigencia(reloj.hoy())] FE-3 |
| 25 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!tarjeta.verificarVigencia(reloj.hoy())] FE-3 |
| 26 | verificarTarjeta : VerificarTarjeta | nueva : TarjetaCredito | verificarCodigoSeguridad(codigoSeguridad) | Synchronous | opt [codigoSeguridad != null] |
| 27 | verificarTarjeta : VerificarTarjeta | : FranquiciaTarjeta | longitudCodigoSeguridad() | Synchronous | opt [codigoSeguridad != null] › break [!tarjeta.verificarCodigoSeguridad(codigoSeguridad)] FE-3 |
| 28 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo("El código de seguridad debe tener " + … + " dígitos.") | Synchronous | opt [codigoSeguridad != null] › break [!tarjeta.verificarCodigoSeguridad(codigoSeguridad)] FE-3 |
| 29 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | opt [codigoSeguridad != null] › break [!tarjeta.verificarCodigoSeguridad(codigoSeguridad)] FE-3 |
| 30 | verificarTarjeta : VerificarTarjeta | franquicia : PasarelaPagoSimulada | validarTarjeta(tarjeta) | Synchronous |  |
| 31 | franquicia : PasarelaPagoSimulada | verificarTarjeta : VerificarTarjeta | boolean | retorno |  |
| 32 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | rechazo(MENSAJE_RECHAZO) | Synchronous | break [!pasarela.validarTarjeta(tarjeta)] FE-3 |
| 33 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion(CodigoResultadoValidacion.TARJETA_NO_VALIDA, mensaje) | Synchronous · new | break [!pasarela.validarTarjeta(tarjeta)] FE-3 |
| 34 | verificarTarjeta : VerificarTarjeta | r : ResultadoValidacion | «create» ResultadoValidacion.datosValidos() | Synchronous · new |  |
| 35 | verificarTarjeta : VerificarTarjeta | verificarTarjeta : VerificarTarjeta | r: ResultadoValidacion | retorno |  |
