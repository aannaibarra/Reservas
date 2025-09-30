package reservas.cliente;
import java.util.ArrayList;

public class Padron {
    private ArrayList<Cliente> clientes;
    
    public Padron(){
        this.clientes = new ArrayList<Cliente>();
    }
    public void agregarCliente(Cliente cliente){
        this.clientes.add(cliente);
    }
   
    public Cliente buscarClientePorDni(String dni){
        for (Cliente cliente : clientes){
            if (cliente.getDni().equals(dni)){
                return cliente;
            }
        } 
        return null;
    }
    
    public int cantidadDeClientes(){
        return this.clientes.size();
    }
}   
