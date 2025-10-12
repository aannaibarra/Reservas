package reservas.flota;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class FlotaTest {

    @Test
    public void testAgregarVehiculo() {
        Flota flota = new Flota();
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");

        boolean agregado = flota.agregarVehiculo(v1);

        assertTrue("El vehículo debería agregarse correctamente", agregado);
        assertEquals("La flota debería tener 1 vehículo", 1, flota.cantidadDeVehiculos());
    }

    @Test
    public void testNoPermitePatentesDuplicadas() {
        Flota flota = new Flota();
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");
        Vehiculo v2 = new Vehiculo("ABC123", "Ford", "Fiesta");

        flota.agregarVehiculo(v1);
        boolean agregado = flota.agregarVehiculo(v2);

        assertFalse("No debería permitir patentes duplicadas", agregado);
        assertEquals(1, flota.cantidadDeVehiculos());
    }
}
