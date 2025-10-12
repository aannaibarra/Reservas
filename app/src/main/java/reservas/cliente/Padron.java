package reservas.cliente;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import reservas.cliente.excepciones.ClienteExistenteException;
import reservas.cliente.excepciones.ClienteInexistenteException;


public class Padron {
    private List<Cliente> clientes;

    public Padron() {
        this.clientes = new ArrayList<>();
    }

    public void agregarCliente(Cliente cliente) throws ClienteExistenteException{
        if(this.clientes.contains(cliente)){
            throw new ClienteExistenteException("El cliente ya existe");  
        }
        this.clientes.add(cliente);
    }

    public Cliente buscarClientePorId(String id) throws ClienteInexistenteException{
        for(Cliente cliente : this.clientes){
            if(cliente.getIdentificador().equals(id)){
                return cliente;
            }
        }
        throw new ClienteInexistenteException("No se encontro ningun cliente con dicho identificador");
    }

    public List<Cliente> getClientes(){
        return Collections.unmodifiableList(clientes);
    }

    public int cantidadClientes(){
        return this.clientes.size();
    }

}
