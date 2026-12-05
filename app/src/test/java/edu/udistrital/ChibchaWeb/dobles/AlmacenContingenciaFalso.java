package edu.udistrital.ChibchaWeb.dobles;

import edu.udistrital.ChibchaWeb.modelo.dominio.entities.Cliente;
import edu.udistrital.ChibchaWeb.modelo.dominio.repositories.IAlmacenContingencia;

import java.util.ArrayList;
import java.util.List;

/** Almacén de contingencia en memoria: guarda los clientes que ACC-004 le entrega cuando la base de datos no responde. */
public class AlmacenContingenciaFalso implements IAlmacenContingencia {
    private final List<Cliente> pendientes = new ArrayList<>();
    private String algoritmo = "AES_GCM";

    @Override
    public void guardarCliente(Cliente cliente) {
        pendientes.add(cliente);
    }

    @Override
    public List<Cliente> leerPendientes() {
        return List.copyOf(pendientes);
    }

    @Override
    public void seleccionarAlgoritmo(String codigo) {
        algoritmo = codigo;
    }

    public String algoritmo() {
        return algoritmo;
    }
}
