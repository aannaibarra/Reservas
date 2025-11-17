package reservas.flota.mantenimiento;

import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.flota.Auto;
import reservas.flota.Vehiculo;
import reservas.flota.motor.MotorCombustion;

public class MantenimientoTest {

    @Test
    public void mantenimiento_CreacionYFlujoBasico_DeberiaFuncionarCorrectamente() {
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Toyota", "Corolla", 5, motor);

        Mantenimiento m = new Mantenimiento(vehiculo, LocalDate.of(2025, 10, 1));

        assertEquals(vehiculo, m.getVehiculo());
        assertEquals(LocalDate.of(2025, 10, 1), m.getFechaInicio());
        assertTrue(m.estaAbierto());
        assertNull(m.getFechaFin());
        assertTrue(m.getServicios().isEmpty());

        Service service = new Service(vehiculo, "2025-10-01", "Cambio de aceite");
        m.agregarService(service);

        assertEquals(1, m.getServicios().size());
        assertTrue(m.getServicios().contains(service));

        m.cerrar(LocalDate.of(2025, 10, 5));

        assertFalse(m.estaAbierto());
        assertEquals(LocalDate.of(2025, 10, 5), m.getFechaFin());
    }
}
