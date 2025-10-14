package reservas.flota.motor;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class MotorElectricoTest {

    @Test
    public void testGetTipoDevuelveElectrico() {
        // 1
        MotorElectrico motor = new MotorElectrico(500); // Autonomía de 500km

        // 2
        String tipo = motor.getTipo();

        // 3
        assertEquals("El tipo de motor debe ser 'Eléctrico'", "Eléctrico", tipo);
    }

    @Test
    public void testGetAutonomiaDevuelveValorCorrecto() {
        // 1
        MotorElectrico motor = new MotorElectrico(500);

        // 2
        int autonomia = motor.getAutonomia();

        // 3
        assertEquals("La autonomía debe ser la especificada en el constructor", 500, autonomia);
    }
}