package reservas.reserva.costo;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.Reserva;

public class ServicioExtraTest {

    @Test
    public void calcularCosto_DeberiaDevolverCostoFijo() {
        ServicioExtra gps = new ServicioExtra("GPS", new BigDecimal("500"));

        Auto auto = new Auto("ABC123", "Toyota", "Corolla", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("123", "Ana", "Perez", "a@mail.com", "111");
        Reserva reserva = new Reserva(auto, cliente, LocalDate.now(), LocalDate.now().plusDays(3));

        BigDecimal resultado = gps.calcularCosto(reserva);

        assertEquals("El costo del extra debe ser el valor fijo", new BigDecimal("500"), resultado);
    }
}
