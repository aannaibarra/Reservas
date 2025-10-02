package reservas.flota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class FlotaTest {

    @Test
    public void testAgregarVehiculo() {
        Flota flota = new Flota();
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");

        boolean agregado = flota.agregarVehiculo(v1);

        assertTrue(agregado, "El vehículo debería agregarse correctamente");
        assertEquals(1, flota.cantidadDeVehiculos(), "La flota debería tener 1 vehículo");
    }

    @Test
    public void testNoPermitePatentesDuplicadas() {
        Flota flota = new Flota();
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");
        Vehiculo v2 = new Vehiculo("ABC123", "Ford", "Fiesta");

        flota.agregarVehiculo(v1);
        boolean agregado = flota.agregarVehiculo(v2);

        assertFalse(agregado, "No debería permitir patentes duplicadas");
        assertEquals(1, flota.cantidadDeVehiculos());
    }
}
