package edu.udistrital.ChibchaWeb.modelo.dominio.repositories;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;

import java.util.List;

/**
 * Puerto de persistencia de contingencia (modelo v16, paquete Repositories; RNF-08, requerimiento técnico 4). Lo usa la
 * Capa de Servicios cuando la base de datos no está disponible: graba los datos del cliente en un archivo plano cifrado
 * y permite leerlos para sincronizarlos cuando la base de datos vuelva. Lo implementa {@code AlmacenContingenciaArchivo}
 * (Strategy: Context).
 *
 * @trace CU-ACC-004/FE-4 DA-ACC-004
 */
public interface IAlmacenContingencia {
    /**
     * Cifra los datos del cliente con el algoritmo activo y los agrega al archivo de contingencia. Si el archivo no se
     * puede escribir, la falla se registra y no interrumpe el caso de uso, que sigue a su mensaje de error.
     */
    void guardarCliente(Cliente cliente);

    /** Descifra y retorna los clientes grabados en contingencia que aún no se han sincronizado [0..*]. */
    List<Cliente> leerPendientes();

    /** Cambia en tiempo de ejecución el algoritmo activo (AES_GCM, CHACHA20_POLY1305, BLOWFISH o TRIPLE_DES). */
    void seleccionarAlgoritmo(String codigo);
}
