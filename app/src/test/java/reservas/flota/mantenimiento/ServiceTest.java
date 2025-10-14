package reservas.flota.mantenimiento;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.flota.Auto; 
import reservas.flota.Vehiculo;
import reservas.flota.motor.Motor; 
import reservas.flota.motor.MotorCombustion; 

public class ServiceTest {

    @Test
    public void testServiceCreation() {
  
        Motor motor = new MotorCombustion();

        Vehiculo v = new Auto("ABC123", "Toyota", "Corolla", 5, motor);
        
        Service s = new Service(v, "2025-10-01", "Cambio de aceite");

        assertEquals("La fecha debe ser la asignada", "2025-10-01", s.getFecha());
        assertEquals("La descripción debe ser la asignada", "Cambio de aceite", s.getDescripcion());
        assertEquals("El vehículo debe ser el asignado", v, s.getVehiculo());
    }
}