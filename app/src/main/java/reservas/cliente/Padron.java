package reservas.cliente;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Padron {
    private List<Cliente> clientes;
    public Padron() {
        this.clientes = new ArrayList<>();
    }

    public List<Cliente> getClientes() {
        return Collections.unmodifiableList(clientes);
    }

    // agrega clientes evitando que esten duplicados
    public boolean agregarCliente(Cliente cliente) {
        if (buscarClienteId(cliente.getId()).isPresent()) {
            return false; // ya existe
        }
        this.clientes.add(cliente);
        return true;
    }

    // busca por id (DNI o CUIT)
    public Optional<Cliente> buscarClienteId(String id) {
        return clientes.stream()
                       .filter(c -> c.getId().equals(id))
                       .findFirst();
    }

    public int cantidadClientes() {
        return this.clientes.size();
    }
}
