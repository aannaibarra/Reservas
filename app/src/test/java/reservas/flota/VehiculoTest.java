package reservas.flota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class VehiculoTest {

    @Test
    public void testVehiculosIgualesPorPatente() {
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");
        Vehiculo v2 = new Vehiculo("ABC123", "Toyota", "Corolla");

        assertEquals(v1, v2, "Dos vehículos con misma patente deben ser iguales");
    }

    @Test
    public void testDisponibilidadVehiculo() {
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");

        v1.setDisponible(false);

        assertFalse(v1.isDisponible(), "El vehículo no debería estar disponible");
    }
}
