package reservas.cliente;
import static org.junit.Assert.assertEquals;
import org.junit.Test;


public class PadronTest {
    @Test
    public void testAgregarCliente(){
        Padron padron = new Padron();
        Cliente cliente = new Cliente("123456789","Anna","Ibarra","anna@email.com","3834361370");
        padron.agregarCliente(cliente);
        int cantidadClientes = padron.cantidadDeClientes();
        assertEquals(1, cantidadClientes);
    }
    public void testBuscarCliente(){
        Padron padron = new Padron();
        Cliente cliente = new Cliente("123456789","Anna","Ibarra","anna@email.com","3834361370");
        padron.agregarCliente(cliente);
        Cliente clienteBuscado = padron.buscarClientePorDni("123456789");
        assertEquals("123456789", clienteBuscado.getDni());
    }
}
