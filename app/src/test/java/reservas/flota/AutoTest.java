package reservas.flota;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.flota.motor.Motor;
import reservas.flota.motor.MotorCombustion;
import reservas.flota.motor.MotorElectrico;

public class AutoTest {

    @Test
    public void testCrearAutoVerificaEstadoInicial() {
       
        Motor motorCombustion = new MotorCombustion();
        Auto auto = new Auto("AC123BD", "Ford", "Focus", 5, motorCombustion);

        assertEquals("Ford", auto.getMarca());
        assertEquals(5, auto.getCantidadDePuertas());
        assertFalse("El auto no debería ser eléctrico", auto.esElectrico());
    }

    @Test
    public void testCrearAutoElectricoVerificaEstado() {
      
        Motor motorElectrico = new MotorElectrico(450);
        Auto autoElectrico = new Auto("AE456FG", "Tesla", "Model 3", 5, motorElectrico);
        
   
        assertTrue("El auto debería ser eléctrico", autoElectrico.esElectrico());
    }
}