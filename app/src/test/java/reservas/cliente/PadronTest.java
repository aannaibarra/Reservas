package reservas.cliente;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class PadronTest {

    @Test
    public void testAgregarCliente() {
        Padron padron = new Padron();
        ClienteParticular cliente = new ClienteParticular("123456789", "Anna", "Ibarra", "anna@email.com", "3834361370");

        boolean agregado = padron.agregarCliente(cliente);

        assertTrue(agregado, "El cliente debería agregarse correctamente");
        assertEquals(1, padron.cantidadClientes(), "El padrón debería tener 1 cliente");
    }

    @Test
    public void testBuscarCliente() {
        Padron padron = new Padron();
        ClienteParticular cliente = new ClienteParticular("123456789", "Anna", "Ibarra", "anna@email.com", "3834361370");
        padron.agregarCliente(cliente);

        assertTrue(padron.buscarClienteId("123456789").isPresent(), "El cliente debería estar en el padrón");
        assertEquals("Anna", padron.buscarClienteId("123456789").get().getNombre(), 
                     "El nombre debería coincidir con el registrado");
    }
}
