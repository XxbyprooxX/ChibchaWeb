package edu.udistrital.ChibchaWeb.modelo.persistencia.contingencia;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.exceptions.ErrorAccesoDatos;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IAlmacenContingencia;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.nio.file.attribute.PosixFilePermissions;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 * Patrón Strategy (Gamma et al.; Kuchana): <b>Context</b>. Implementación de {@link IAlmacenContingencia} sobre un
 * archivo plano (java.nio; modelo v16, paquete «Persistencia de Contingencia»). Guarda una línea por cliente con el
 * formato {@code CODIGO:texto cifrado}, cifrada con {@link #algoritmoActivo}; el algoritmo se elige en tiempo de
 * ejecución entre los cuatro {@link #algoritmosDisponibles} (composición [4]) con {@link #seleccionarAlgoritmo}.
 *
 * <p>La clave maestra se crea al primer uso en el archivo {@code rutaArchivo + ".clave"}; quien sincronice los
 * registros necesita esa clave. Como el código del algoritmo encabeza cada línea, {@link #leerPendientes()} descifra
 * también los registros guardados antes de un cambio de algoritmo.
 *
 * @trace CU-ACC-004/FE-4 DA-ACC-004
 */
public class AlmacenContingenciaArchivo implements IAlmacenContingencia {
    static final String EXTENSION_CLAVE = ".clave";
    private static final String SEPARADOR = ":";
    private static final int BYTES_CLAVE = 32;
    private static final Logger LOG = Logger.getLogger(AlmacenContingenciaArchivo.class.getName());

    private final String rutaArchivo;
    private final List<IAlgoritmoCifrado> algoritmosDisponibles = List.of(new CifradoAesGcm(),
            new CifradoChaCha20Poly1305(), new CifradoBlowfish(), new CifradoTripleDes());
    private IAlgoritmoCifrado algoritmoActivo = algoritmosDisponibles.getFirst();

    /** Empieza con AES_GCM activo; {@link #seleccionarAlgoritmo} lo cambia. */
    public AlmacenContingenciaArchivo(String rutaArchivo) {
        this.rutaArchivo = Objects.requireNonNull(rutaArchivo, "rutaArchivo");
    }

    /** Serializa el cliente, lo cifra con el algoritmo activo y agrega la línea al archivo. */
    @Override
    public synchronized void guardarCliente(Cliente cliente) {
        try {
            String cifrado = algoritmoActivo.cifrar(RegistroContingencia.escribir(cliente), clave());
            Path archivo = Path.of(rutaArchivo);
            crearCarpeta(archivo);
            Files.writeString(archivo, algoritmoActivo.obtenerCodigo() + SEPARADOR + cifrado + System.lineSeparator(),
                    StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException | UncheckedIOException | IllegalStateException e) {
            // La contingencia no debe tapar el error original de ACC-004: se registra y el CU sigue a su mensaje.
            LOG.log(Level.WARNING, "No se pudo escribir el archivo de contingencia " + rutaArchivo, e);
        }
    }

    /** Lee el archivo, descifra cada línea con el algoritmo que la encabeza y retorna los clientes pendientes. */
    @Override
    public synchronized List<Cliente> leerPendientes() {
        Path archivo = Path.of(rutaArchivo);
        List<Cliente> pendientes = new ArrayList<>();
        if (!Files.exists(archivo)) {
            return pendientes;
        }
        try {
            String clave = clave();
            for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
                int separador = linea.indexOf(SEPARADOR);
                IAlgoritmoCifrado usado = buscar(linea.substring(0, separador));
                pendientes.add(RegistroContingencia.leer(usado.descifrar(linea.substring(separador + 1), clave)));
            }
            return pendientes;
        } catch (IOException e) {
            throw new ErrorAccesoDatos("No fue posible leer el archivo de contingencia.", e);
        }
    }

    /** Busca en {@link #algoritmosDisponibles} el que tiene ese código y lo deja como {@link #algoritmoActivo}. */
    @Override
    public synchronized void seleccionarAlgoritmo(String codigo) {
        algoritmoActivo = buscar(codigo);
    }

    private IAlgoritmoCifrado buscar(String codigo) {
        return algoritmosDisponibles.stream().filter(a -> a.obtenerCodigo().equalsIgnoreCase(String.valueOf(codigo).trim()))
                .findFirst().orElseThrow(() -> new IllegalArgumentException("Algoritmo de contingencia desconocido: "
                        + codigo + ". Use AES_GCM, CHACHA20_POLY1305, BLOWFISH o TRIPLE_DES."));
    }

    /** Lee la clave maestra (Base64) o la crea, con permisos solo para el dueño donde el sistema lo permite. */
    private String clave() throws IOException {
        Path archivoClave = Path.of(rutaArchivo + EXTENSION_CLAVE);
        if (Files.exists(archivoClave)) {
            return Files.readString(archivoClave, StandardCharsets.US_ASCII).trim();
        }
        crearCarpeta(archivoClave);
        byte[] material = new byte[BYTES_CLAVE];
        new SecureRandom().nextBytes(material);
        String clave = Base64.getEncoder().encodeToString(material);
        Files.writeString(archivoClave, clave, StandardCharsets.US_ASCII, StandardOpenOption.CREATE_NEW);
        if (Files.getFileStore(archivoClave).supportsFileAttributeView("posix")) {
            Files.setPosixFilePermissions(archivoClave, PosixFilePermissions.fromString("rw-------"));
        }
        return clave;
    }

    private static void crearCarpeta(Path archivo) throws IOException {
        Path carpeta = archivo.toAbsolutePath().getParent();
        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }
    }
}
