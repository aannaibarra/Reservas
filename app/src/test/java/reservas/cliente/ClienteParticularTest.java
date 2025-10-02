package reservas.cliente;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class ClienteParticularTest {

    @Test
    public void testClientesIguales() {
        ClienteParticular c1 = new ClienteParticular("123", "Anna", "Ibarra", "anna@email.com", "3834361370");
        ClienteParticular c2 = new ClienteParticular("123", "Anna", "Ibarra", "anna@email.com", "3834361370");

        boolean iguales = c1.equals(c2);

        assertTrue(iguales, "Dos clientes con mismo DNI deberían ser iguales");
    }

    @Test
    public void testClientesDistintos() {
        ClienteParticular c1 = new ClienteParticular("123", "Anna", "Ibarra", "anna@email.com", "3834361370");
        ClienteParticular c2 = new ClienteParticular("456", "Pepe", "Gómez", "pepe@email.com", "111111111");

        boolean iguales = c1.equals(c2);

        assertFalse(iguales, "Clientes con distinto DNI no deberían ser iguales");
    }
}

