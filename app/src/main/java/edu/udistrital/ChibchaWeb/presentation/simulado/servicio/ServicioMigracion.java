package edu.udistrital.ChibchaWeb.presentation.simulado.servicio;

import edu.udistrital.ChibchaWeb.presentation.puertos.*;

import edu.udistrital.ChibchaWeb.presentation.simulado.modelo.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiConsumer;

/** MIG-002 Migrar datos del sistema anterior y MIG-003 Verificar datos insertados.
 * <p>Fuera de alcance (contrato_casos_de_uso.pdf, cláusula segunda: MIG-001, MIG-002, MIG-003). Se conserva sin cambios con su servicio simulado (ADR-003).
 */
public class ServicioMigracion implements PuertoMigracion {
    public static final String[] ENTIDADES = {"Clientes", "Distribuidores", "Empleados", "Sitios Web / Hosting"};
    public static final String[] SISTEMAS = {"ChibchaWeb Legado v1 (Access)", "ChibchaWeb Legado v2 (MySQL 5)",
            "Archivo plano exportado (CSV)"};

    private final AlmacenDatos almacen = AlmacenDatos.get();

    /** Lee registros del AdaptadorSistemaLegado simulado. */
    public List<String[]> leerLegado(String entidad, int cantidad) {
        List<String[]> filas = new ArrayList<>();
        String prefijo = entidad.substring(0, 3).toUpperCase();
        for (int i = 1; i <= cantidad; i++) {
            String contenido = entidad + "|registro-" + i + "|" + (i % 9 == 0 ? "" : "correo" + i + "@legado.co");
            filas.add(new String[]{prefijo + "-" + String.format("%04d", i), entidad, contenido,
                    Seguridad.hash(contenido).substring(0, 16)});
        }
        return filas;
    }

    /**
     * Ejecuta la migración. El callback recibe (porcentaje, mensaje de bitácora).
     * Se ejecuta en un hilo de trabajo (SwingWorker) desde la vista.
     */
    public LoteMigracion migrar(String sistema, List<String> entidades, BiConsumer<Integer, String> progreso)
            throws ExcepcionBaseDatos, InterruptedException {
        almacen.verificarConexion();
        LoteMigracion lote = new LoteMigracion(almacen.siguienteId(), LocalDateTime.now(), sistema);
        List<String[]> todos = new ArrayList<>();
        for (String e : entidades) {
            int cantidad = 20 + (int) (Seguridad.aleatorio() * 25);
            progreso.accept(0, "Leyendo " + cantidad + " registros de " + e + " desde " + sistema + "...");
            todos.addAll(leerLegado(e, cantidad));
        }
        lote.setTotalLeidos(todos.size());
        int n = 0;
        for (String[] r : todos) {
            n++;
            boolean valido = !r[2].endsWith("|");
            RegistroMigrado reg = new RegistroMigrado(r[0], r[1], valido ? almacen.siguienteId() : 0, r[3], valido,
                    valido ? "Insertado correctamente" : "Rechazado: correo electrónico vacío en el origen");
            lote.getRegistros().add(reg);
            if (valido) {
                lote.setTotalMigrados(lote.getTotalMigrados() + 1);
            } else {
                lote.setTotalRechazados(lote.getTotalRechazados() + 1);
                progreso.accept(n * 100 / todos.size(), "  ⚠ " + r[0] + " rechazado (correo vacío)");
            }
            if (n % 10 == 0 || n == todos.size()) {
                progreso.accept(n * 100 / todos.size(), "Procesados " + n + " de " + todos.size() + " registros");
            }
            Thread.sleep(25);
        }
        lote.setEstado(lote.getTotalRechazados() == 0 ? EstadoMigracion.COMPLETADA : EstadoMigracion.CON_ERRORES);
        almacen.lotesMigracion.add(0, lote);
        return lote;
    }

    /** MIG-003: vuelve a calcular el hash de origen y confirma que el registro destino exista. */
    public int[] verificar(LoteMigracion lote) throws ExcepcionBaseDatos {
        almacen.verificarConexion();
        int correctos = 0;
        int inconsistentes = 0;
        for (RegistroMigrado r : lote.getRegistros()) {
            r.setVerificado(true);
            if (!r.isValido()) {
                inconsistentes++;
                continue;
            }
            boolean integro = Seguridad.aleatorio() > 0.03;
            if (integro) {
                correctos++;
                r.setObservacion("Verificado: hash de origen coincide");
            } else {
                inconsistentes++;
                r.setValido(false);
                r.setObservacion("Inconsistencia: el hash del destino no coincide con el origen");
            }
        }
        if (inconsistentes > 0) {
            lote.setEstado(EstadoMigracion.CON_ERRORES);
        }
        return new int[]{correctos, inconsistentes};
    }

    public List<LoteMigracion> lotes() {
        return almacen.lotesMigracion;
    }
}
