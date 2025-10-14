package reservas.flota.motor;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class MotorCombustionTest {

    @Test
    public void testGetTipoDevuelveCombustion() {
        // 1
        Motor motor = new MotorCombustion();

        // 2
        String tipo = motor.getTipo();

        // 3
        assertEquals("El tipo de motor debe ser 'Combustion'", "Combustion", tipo);
    }
}