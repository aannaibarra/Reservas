package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.Reserva;

public class TarifaDiariaTest {

    @Test
    public void calcularCostoBase_ReservaDeUnDia_DeberiaCobrarUnDia() {
        TarifaDiaria tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Auto auto = new Auto("ABC123", "Toyota", "Corolla", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("1", "Ana", "Perez", "a@mail.com", "111");

        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 10));

        BigDecimal resultado = tarifa.calcularCostoBase(reserva);

        assertEquals("Debería cobrar un solo día (1000)", new BigDecimal("1000"), resultado);
    }

    @Test
    public void calcularCostoBase_ReservaDeTresDias_DeberiaCobrarTresDias() {
        TarifaDiaria tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Auto auto = new Auto("DEF456", "Ford", "Focus", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("2", "Luis", "Gomez", "l@mail.com", "222");

        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 12));

        BigDecimal resultado = tarifa.calcularCostoBase(reserva);

        assertEquals("Debería cobrar 3 días (3000)", new BigDecimal("3000"), resultado);
    }

    @Test
    public void calcularCostoBase_FechaFinAntesDeInicio_DeberiaDevolverCero() {
        TarifaDiaria tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Auto auto = new Auto("XYZ999", "Peugeot", "208", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("3", "Camila", "Diaz", "c@mail.com", "333");

        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 11, 15), LocalDate.of(2025, 11, 10));

        BigDecimal resultado = tarifa.calcularCostoBase(reserva);

        assertEquals("Si la fecha final es anterior, no debe cobrar nada", BigDecimal.ZERO, resultado);
    }
}
