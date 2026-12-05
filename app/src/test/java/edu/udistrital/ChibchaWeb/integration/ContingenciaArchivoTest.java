package edu.udistrital.ChibchaWeb.integration;

import edu.udistrital.ChibchaWeb.dobles.RepositoriosEnMemoria;
import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia.AlmacenContingenciaArchivo;
import edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia.CifradoAesGcm;
import edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia.CifradoBlowfish;
import edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia.CifradoChaCha20Poly1305;
import edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia.CifradoTripleDes;
import edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia.IAlgoritmoCifrado;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Persistencia de contingencia de ACC-004 (Strategy, plan v16 punto 4.2) sobre el sistema de archivos: las cuatro
 * estrategias del JDK cifran y descifran, y el Context guarda el archivo plano sin datos legibles.
 *
 * @trace CU-ACC-004/FE-4 DA-ACC-004
 */
class ContingenciaArchivoTest {
    private static final String CLAVE = Base64.getEncoder().encodeToString(new byte[32]);

    static List<IAlgoritmoCifrado> algoritmos() {
        return List.of(new CifradoAesGcm(), new CifradoChaCha20Poly1305(), new CifradoBlowfish(), new CifradoTripleDes());
    }

    private static Cliente cliente() {
        return RepositoriosEnMemoria.conCatalogos().registrarCliente(10L, "CC", "1012345678", "ana@correo.co", "anap");
    }

    @ParameterizedTest
    @MethodSource("algoritmos")
    void cadaEstrategiaDescifraLoQueCifra(IAlgoritmoCifrado algoritmo) {
        String cifrado = algoritmo.cifrar("correo=ana@correo.co", CLAVE);

        assertFalse(cifrado.contains("ana@correo.co"));
        assertEquals("correo=ana@correo.co", algoritmo.descifrar(cifrado, CLAVE));
    }

    @Test
    void losCodigosSonLosDelModelo() {
        assertEquals(List.of("AES_GCM", "CHACHA20_POLY1305", "BLOWFISH", "TRIPLE_DES"),
                algoritmos().stream().map(IAlgoritmoCifrado::obtenerCodigo).toList());
    }

    @Test
    void cuAcc004_fe4_elArchivoGuardaElClienteCifradoYSeLeeComoPendiente(@TempDir Path carpeta) throws IOException {
        Path archivo = carpeta.resolve("contingencia.dat");
        AlmacenContingenciaArchivo almacen = new AlmacenContingenciaArchivo(archivo.toString());

        almacen.guardarCliente(cliente());

        String contenido = Files.readString(archivo);
        assertTrue(contenido.startsWith(CifradoAesGcm.CODIGO + ":"), "AES_GCM es el algoritmo inicial");
        assertFalse(contenido.contains("4111111111111111"), "la tarjeta queda cifrada");
        assertFalse(contenido.contains("ana@correo.co"));
        Cliente pendiente = almacen.leerPendientes().getFirst();
        assertEquals("1012345678", pendiente.identificacion());
        assertEquals("ana@correo.co", pendiente.correo());
        assertEquals("anap", pendiente.cuenta().nombreUsuario());
        assertEquals("4111111111111111", pendiente.tarjetas().getFirst().numero());
        assertEquals("CC", pendiente.tipoIdentificacion().codigo());
        assertEquals(1, pendiente.sitiosWeb().size());
    }

    @Test
    void cuAcc004_fe4_seleccionarAlgoritmoCambiaLaEstrategiaYConservaLoAnterior(@TempDir Path carpeta)
            throws IOException {
        Path archivo = carpeta.resolve("contingencia.dat");
        AlmacenContingenciaArchivo almacen = new AlmacenContingenciaArchivo(archivo.toString());
        almacen.guardarCliente(cliente());

        almacen.seleccionarAlgoritmo("triple_des");
        almacen.guardarCliente(cliente());

        List<String> lineas = Files.readAllLines(archivo);
        assertTrue(lineas.get(1).startsWith(CifradoTripleDes.CODIGO + ":"));
        assertEquals(2, almacen.leerPendientes().size());
    }

    @Test
    void unCodigoDesconocidoSeRechaza(@TempDir Path carpeta) {
        AlmacenContingenciaArchivo almacen = new AlmacenContingenciaArchivo(carpeta.resolve("c.dat").toString());
        assertThrows(IllegalArgumentException.class, () -> almacen.seleccionarAlgoritmo("ROT13"));
    }

    @Test
    void cuAcc004_fe4_siNoSePuedeEscribirNoInterrumpeElCasoDeUso(@TempDir Path carpeta) throws IOException {
        Path noEsCarpeta = Files.createFile(carpeta.resolve("no-es-carpeta"));
        AlmacenContingenciaArchivo almacen = new AlmacenContingenciaArchivo(noEsCarpeta.resolve("c.dat").toString());

        almacen.guardarCliente(cliente());

        assertTrue(almacen.leerPendientes().isEmpty());
    }

    @Test
    void unaClaveCortaSeRechaza() {
        String corta = Base64.getEncoder().encodeToString(new byte[8]);
        assertThrows(IllegalArgumentException.class, () -> new CifradoAesGcm().cifrar("x", corta));
    }
}
