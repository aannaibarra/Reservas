package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.Reserva;

public class TarifaTemporadaTest {

    @Test
    public void calcularCostoBase_ReservaDentroDeTemporada_DeberiaCobrarTemporadaCompleta() {
        LocalDate inicioTemp = LocalDate.of(2025, 12, 1);
        LocalDate finTemp = LocalDate.of(2025, 12, 31);
        BigDecimal costoTemporada = new BigDecimal("10000");
        TarifaTemporada tarifa = new TarifaTemporada(inicioTemp, finTemp, costoTemporada);

        Auto auto = new Auto("ABC123", "Toyota", "Corolla", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("123", "Ana", "Perez", "a@mail.com", "111");
        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 12, 10), LocalDate.of(2025, 12, 15));

        BigDecimal resultado = tarifa.calcularCostoBase(reserva);

        assertEquals("Debería cobrarse la temporada completa", costoTemporada, resultado);
    }

    @Test
    public void calcularCostoBase_ReservaFueraDeTemporada_DeberiaDevolverCero() {
        LocalDate inicioTemp = LocalDate.of(2025, 12, 1);
        LocalDate finTemp = LocalDate.of(2025, 12, 31);
        BigDecimal costoTemporada = new BigDecimal("10000");
        TarifaTemporada tarifa = new TarifaTemporada(inicioTemp, finTemp, costoTemporada);

        Auto auto = new Auto("ABC123", "Toyota", "Corolla", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("123", "Ana", "Perez", "a@mail.com", "111");
        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 15));

        BigDecimal resultado = tarifa.calcularCostoBase(reserva);

        assertEquals("Fuera de temporada no debe cobrarse nada", BigDecimal.ZERO, resultado);
    }
}
