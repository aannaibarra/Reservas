package reservas.flota;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.flota.motor.Motor;
import reservas.flota.motor.MotorElectrico;

public class BicicletaTest {

    @Test
    public void testCrearBicicletaVerificaEstadoInicial() {
        
        Motor motor = new MotorElectrico(80);
        Bicicleta bicicleta = new Bicicleta("BICI001", "Trek", "Rail 5", "29", motor);

        assertEquals("Trek", bicicleta.getMarca());
        assertEquals("29", bicicleta.getNumeroDeRodado());
        assertTrue("La bicicleta debe ser eléctrica", bicicleta.esElectrico());
    }
}