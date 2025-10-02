package reservas.flota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class ServiceTest {

    @Test
    public void testServiceCreation() {
        Vehiculo v = new Vehiculo("ABC123", "Toyota", "Corolla");
        Service s = new Service(v, "2025-10-01", "Cambio de aceite");

        assertEquals("2025-10-01", s.getFecha());
        assertEquals("Cambio de aceite", s.getDescripcion());
        assertEquals(v, s.getVehiculo());
    }
}
