package reservas.cliente;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class ClienteTest {

    @Test
    public void testClienteCreation(){
        Cliente cliente1 = new Cliente("123456789", "Anna", "Ibarra", "anna@email.com", "3834361370");
        Cliente cliente2 = new Cliente("123456789", "Anna", "Ibarra", "anna@email.com", "3834361370");

        boolean areEqual = cliente1.equals(cliente2);
        
        assertTrue(areEqual);
    }   
}   
