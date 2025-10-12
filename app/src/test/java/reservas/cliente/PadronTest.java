
package reservas.cliente;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.fail;
import org.junit.Test;

import reservas.cliente.excepciones.ClienteExistenteException;
import reservas.cliente.excepciones.ClienteInexistenteException;

public class PadronTest {

    @Test
    public void testAgregarCliente() {
        Padron padron = new Padron();
        ClienteParticular cliente = new ClienteParticular("123456789", "Anna", "Ibarra", "anna@email.com", "3834361370");
        
        try {
            padron.agregarCliente(cliente);
        } catch (Exception e) {
            fail("No se esperaba que lanzara excepción: " + e.getMessage());
        }

        int cantidad = padron.cantidadClientes();
        assertEquals(1, cantidad);
    }

    @Test
    public void testAgregarClienteDuplicadoLanzaExcepcion() {
        Padron padron = new Padron();
        ClienteParticular cliente1 = new ClienteParticular("12345678", "Anna", "Ibarra", "anna@email.com", "111");
        ClienteParticular cliente2 = new ClienteParticular("12345678", "Camila", "Rodriguez", "camila@email.com", "222");

        try {
            padron.agregarCliente(cliente1);
        } catch (Exception e) {
            fail("No se esperaba que lanzara excepción al agregar cliente1: " + e.getMessage());
        }

        assertThrows(ClienteExistenteException.class, () -> padron.agregarCliente(cliente2));

        int cantidad = padron.cantidadClientes();
        assertEquals(1, cantidad);
    }

    @Test
    public void testBuscarClientePorIdExistente() {
        Padron padron = new Padron();
        ClienteParticular cliente = new ClienteParticular("123456789", "Anna", "Ibarra", "anna@email.com", "3834361370");
        
        try {
            padron.agregarCliente(cliente);
        } catch (Exception e) {
            fail("No se esperaba que lanzara excepción al agregar cliente: " + e.getMessage());
        }

        Cliente clienteEncontrado = null;
        try {
            clienteEncontrado = padron.buscarClientePorId("123456789");
        } catch (Exception e) {
            fail("No se esperaba que lanzara excepción al buscar cliente: " + e.getMessage());
        }

        assertNotNull(clienteEncontrado);
        assertEquals(cliente, clienteEncontrado);
    }

    @Test
    public void testBuscarClientePorIdInexistenteLanzaExcepcion() {
        Padron padron = new Padron();
        assertThrows(ClienteInexistenteException.class, () -> padron.buscarClientePorId("ID-QUE-NO-EXISTE"));
    }

    @Test
    public void testGetClientesDevuelveListaConClientesAgregados() {
        Padron padron = new Padron();
        ClienteParticular cliente = new ClienteParticular("111", "Ana", "Lopez", "ana@email.com", "123");

        try {
            padron.agregarCliente(cliente);
        } catch (Exception e) {
            fail("No se esperaba que lanzara excepción al agregar cliente: " + e.getMessage());
        }

        List<Cliente> listaClientes = padron.getClientes();
        assertEquals(1, listaClientes.size());
        assertEquals(cliente, listaClientes.get(0));
    }

    @Test
    public void testCantidadClientes() {
        Padron padron = new Padron();

        ClienteParticular cliente1 = new ClienteParticular("1", "Ana", "Perez", "ana@email.com", "111");
        ClienteParticular cliente2 = new ClienteParticular("2", "Luis", "Gomez", "luis@email.com", "222");

        try {
            padron.agregarCliente(cliente1);
            padron.agregarCliente(cliente2);
        } catch (Exception e) {
            fail("No se esperaba que lanzara excepción al agregar clientes: " + e.getMessage());
        }

        int cantidad = padron.cantidadClientes();
        assertEquals(2, cantidad);
    }
}
