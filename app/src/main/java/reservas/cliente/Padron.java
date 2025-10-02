package reservas.cliente;
import java.util.ArrayList;

public class Padron { //esta debilmente acoplada a la clase abstracta cliente
    private ArrayList<Cliente> clientes;
    
    public Padron(){
        this.clientes = new ArrayList<Cliente>();
    }
    public void agregarCliente(Cliente cliente){
        this.clientes.add(cliente);
    }
   
    public Cliente buscarCliente(Cliente clienteABuscar){ //se modifico para contribuir al bajo acoplamiento
        for (Cliente cliente : clientes){
            if (cliente.equals(clienteABuscar)){
                return cliente;
            }
        } 
        return null; //esto no deberia existir
    }
    
    public int cantidadDeClientes(){
        return this.clientes.size();
    }
}   
