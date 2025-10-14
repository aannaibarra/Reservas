package reservas.flota;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import org.junit.Test;

import reservas.flota.motor.Motor;
import reservas.flota.motor.MotorCombustion;

public class SUVTest {

    @Test
    public void testCrearSUVVerificaEstadoInicial() {
        // 1. Preparación y Actuación
        Motor motor = new MotorCombustion();
        SUV suv = new SUV("SUV4X4", "Jeep", "Wrangler", "4x4", motor);

        // 3. Verificación
        assertEquals("Jeep", suv.getMarca());
        assertEquals("4x4", suv.getTipoDeTraccion());
        assertFalse("El SUV no debería ser eléctrico", suv.esElectrico());
    }
}