package reservas.padron;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import reservas.cliente.Cliente;

public class Padron {
    private List<Cliente> clientes;

    public Padron() {
        this.clientes = new ArrayList<>();
    }

    // Devuelve lista inmutable para proteger encapsulamiento
    public List<Cliente> getClientes() {
        return Collections.unmodifiableList(clientes);
    }

    // Agrega cliente evitando duplicados
    public boolean agregarCliente(Cliente cliente) {
        if (buscarClienteId(cliente.getId()).isPresent()) {
            return false; // ya existe
        }
        this.clientes.add(cliente);
        return true;
    }

    // Buscar por id (DNI o CUIT)
    public Optional<Cliente> buscarClienteId(String id) {
        return clientes.stream()
                       .filter(c -> c.getId().equals(id))
                       .findFirst();
    }

    // Cantidad de clientes
    public int cantidadClientes() {
        return this.clientes.size();
    }
}
