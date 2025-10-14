package reservas.flota;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import org.junit.Test;

import reservas.flota.motor.Motor;
import reservas.flota.motor.MotorCombustion;

public class CamionetaTest {

    @Test
    public void testCrearCamionetaVerificaEstadoInicial() {
      
        Motor motor = new MotorCombustion();
        Camioneta camioneta = new Camioneta("C1M101", "Ford", "Ranger", 1000.5, motor);

        assertEquals("Ford", camioneta.getMarca());
        assertEquals(1000.5, camioneta.getCapacidadDeCargaKg(), 0.01);
        assertFalse("La camioneta no debería ser eléctrica", camioneta.esElectrico());
    }
}
