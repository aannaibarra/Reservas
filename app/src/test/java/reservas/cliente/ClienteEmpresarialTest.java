package reservas.cliente;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ClienteEmpresarialTest {

    @Test
    public void testClienteEmpresarialCreacion() {
        ClienteEmpresarial empresa = new ClienteEmpresarial("30-12345678-9", "Tech", "S.A.", "contacto@tech.com", "11223344");

        assertEquals("30-12345678-9", empresa.getId(), "El CUIT debería coincidir");
        assertEquals("CUIT", empresa.getTipoId(), "El tipo de ID debería ser CUIT");
    }
}

