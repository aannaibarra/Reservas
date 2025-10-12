
package reservas.cliente;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class ClienteEmpresarialTest {

    @Test
    public void testConstructorYGetters() {
        ClienteEmpresarial cliente = new ClienteEmpresarial("30-12345678-9", "TechCorp", "contacto@tech.com", "11223344");

        String cuit = cliente.getCuit();
        String razonSocial = cliente.getRazonSocial();
        String email = cliente.getEmail();
        String telefono = cliente.getTelefono();

        assertEquals("30-12345678-9", cuit);
        assertEquals("TechCorp", razonSocial);
        assertEquals("contacto@tech.com", email);
        assertEquals("11223344", telefono);
    }

    @Test
    public void testSetters() {
        ClienteEmpresarial cliente = new ClienteEmpresarial("1", "Empresa A", "a@email.com", "111");

        cliente.setCuit("2");
        cliente.setRazonSocial("Empresa B");

        assertEquals("2", cliente.getCuit());
        assertEquals("Empresa B", cliente.getRazonSocial());
    }

    @Test
    public void testGetIdentificadorDevuelveCuit() {
        ClienteEmpresarial cliente = new ClienteEmpresarial("30-11111111-2", "Innova SA", "info@innova.com", "555");

        String identificador = cliente.getIdentificador();

        assertEquals("30-11111111-2", identificador);
    }

    @Test
    public void testEqualsConMismoCuit() {
        ClienteEmpresarial cliente1 = new ClienteEmpresarial("20-55555555-1", "Alpha", "a@email.com", "111");
        ClienteEmpresarial cliente2 = new ClienteEmpresarial("20-55555555-1", "Beta", "b@email.com", "222");

        boolean sonIguales = cliente1.equals(cliente2);

        assertTrue("Dos clientes con el mismo CUIT deben ser iguales", sonIguales);
    }

    @Test
    public void testEqualsConCuitDiferente() {
        ClienteEmpresarial cliente1 = new ClienteEmpresarial("20-12345678-1", "Alpha", "a@email.com", "111");
        ClienteEmpresarial cliente2 = new ClienteEmpresarial("20-87654321-2", "Alpha", "a@email.com", "111");

        boolean sonIguales = cliente1.equals(cliente2);

        assertFalse("Dos clientes con distinto CUIT no deben ser iguales", sonIguales);
    }

    @Test
    public void testHashCodeIgualParaMismoCuit() {
        ClienteEmpresarial cliente1 = new ClienteEmpresarial("27-22222222-3", "Empresa A", "a@email.com", "111");
        ClienteEmpresarial cliente2 = new ClienteEmpresarial("27-22222222-3", "Empresa B", "b@email.com", "222");

        int hash1 = cliente1.hashCode();
        int hash2 = cliente2.hashCode();

        assertEquals("Clientes con el mismo CUIT deben tener el mismo hashCode", hash1, hash2);
    }
}
