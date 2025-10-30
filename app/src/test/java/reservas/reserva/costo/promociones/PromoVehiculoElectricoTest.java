package reservas.reserva.costo.promociones;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorElectrico;
import reservas.reserva.Reserva;

public class PromoVehiculoElectricoTest {

    @Test
    public void calcularDescuento_VehiculoElectrico_DeberiaAplicarDescuento() {
        BigDecimal descuento = new BigDecimal("0.10");
        PromoVehiculoElectrico promo = new PromoVehiculoElectrico(descuento);

        Auto autoElectrico = new Auto("ELEC01", "Tesla", "Model 3", 5, new MotorElectrico(400));
        ClienteParticular cliente = new ClienteParticular("123", "Ana", "Perez", "a@mail.com", "111");
        Reserva reserva = new Reserva(autoElectrico, cliente, LocalDate.now(), LocalDate.now().plusDays(2));
        reserva.setCostoBase(new BigDecimal("10000"));

        BigDecimal resultado = promo.calcularDescuento(reserva);
        
        assertEquals("El descuento debe ser del 10%", 0, resultado.compareTo(new BigDecimal("1000")));
    }

    @Test
    public void calcularDescuento_VehiculoNoElectrico_DeberiaDevolverCero() {
        BigDecimal descuento = new BigDecimal("0.10");
        PromoVehiculoElectrico promo = new PromoVehiculoElectrico(descuento);

        Auto auto = new Auto("COMB01", "Ford", "Focus", 5, new reservas.flota.motor.MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("123", "Ana", "Perez", "a@mail.com", "111");
        Reserva reserva = new Reserva(auto, cliente, LocalDate.now(), LocalDate.now().plusDays(2));
        reserva.setCostoBase(new BigDecimal("10000"));

        BigDecimal resultado = promo.calcularDescuento(reserva);

        assertEquals("Sin vehículo eléctrico no hay descuento", BigDecimal.ZERO, resultado);
    }
}
