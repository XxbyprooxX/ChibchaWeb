package edu.udistrital.ChibchaWeb.presentation.puertos;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionBaseDatos;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionNegocio;
import edu.udistrital.ChibchaWeb.presentation.simulado.servicio.ExcepcionRed;
import java.util.List;
import java.util.function.BiConsumer;

/**
 * Puerto de la interfaz gráfica: Migración de datos. Fuera de alcance (contrato, cláusula segunda).
 *
 * @trace CU-MIG-001 CU-MIG-002 CU-MIG-003 (fuera de alcance)
 */
public interface PuertoMigracion {
    LoteMigracion migrar(String sistema, List<String> entidades, BiConsumer<Integer, String> progreso) throws ExcepcionBaseDatos, InterruptedException;
    int[] verificar(LoteMigracion lote) throws ExcepcionBaseDatos;
    List<LoteMigracion> lotes();
}
