package reservas.cliente;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class ClienteParticularTest {

    @Test
    public void testConstructorYGetters() {
        ClienteParticular cliente = new ClienteParticular("12345678", "Anna", "Ibarra", "anna@email.com", "3834");

        String dni = cliente.getDni();
        String nombre = cliente.getNombre();
        String apellido = cliente.getApellido();
        String email = cliente.getEmail();
        String telefono = cliente.getTelefono();

        assertEquals("12345678", dni);
        assertEquals("Anna", nombre);
        assertEquals("Ibarra", apellido);
        assertEquals("anna@email.com", email);
        assertEquals("3834", telefono);
    }

    @Test
    public void testSetters() {
        ClienteParticular cliente = new ClienteParticular("1", "A", "B", "a@email.com", "111");

        cliente.setDni("2");
        cliente.setNombre("Carla");
        cliente.setApellido("Lopez");

        assertEquals("2", cliente.getDni());
        assertEquals("Carla", cliente.getNombre());
        assertEquals("Lopez", cliente.getApellido());
    }

    @Test
    public void testGetIdentificadorDevuelveDni() {
        ClienteParticular cliente = new ClienteParticular("555", "Luis", "Martinez", "luis@email.com", "999");

        String identificador = cliente.getIdentificador();

        assertEquals("555", identificador);
    }

    @Test
    public void testEqualsConMismoDni() {
        ClienteParticular cliente1 = new ClienteParticular("999", "Ana", "Perez", "a@email.com", "111");
        ClienteParticular cliente2 = new ClienteParticular("999", "Maria", "Gomez", "m@email.com", "222");

        boolean sonIguales = cliente1.equals(cliente2);

        assertTrue("Dos clientes con el mismo DNI deben considerarse iguales", sonIguales);
    }

    @Test
    public void testEqualsConDniDiferente() {
        ClienteParticular cliente1 = new ClienteParticular("1", "Ana", "Perez", "a@email.com", "111");
        ClienteParticular cliente2 = new ClienteParticular("2", "Ana", "Perez", "a@email.com", "111");

        boolean sonIguales = cliente1.equals(cliente2);

        assertFalse("Dos clientes con distinto DNI no deben ser iguales", sonIguales);
    }

    @Test
    public void testHashCodeIgualParaMismoDni() {
        ClienteParticular cliente1 = new ClienteParticular("888", "Ana", "Perez", "a@email.com", "111");
        ClienteParticular cliente2 = new ClienteParticular("888", "Maria", "Lopez", "m@email.com", "222");

        int hash1 = cliente1.hashCode();
        int hash2 = cliente2.hashCode();

        assertEquals("Clientes con el mismo DNI deben tener el mismo hashCode", hash1, hash2);
    }
}
