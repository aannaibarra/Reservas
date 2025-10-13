package reservas.flota;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import org.junit.Test;

public class VehiculoTest {

    @Test
    public void testVehiculosIgualesPorPatente() {
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");
        Vehiculo v2 = new Vehiculo("ABC123", "Toyota", "Corolla");

        assertEquals("Dos vehículos con misma patente deben ser iguales", v1, v2);
    }

    @Test
    public void testDisponibilidadVehiculo() {
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");

        v1.setDisponible(false);

        assertFalse("El vehículo no debería estar disponible", v1.isDisponible());
    }
}
