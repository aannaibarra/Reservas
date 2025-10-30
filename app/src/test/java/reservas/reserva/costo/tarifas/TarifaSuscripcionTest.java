package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.Reserva;

public class TarifaSuscripcionTest {

    @Test
    public void calcularCostoBase_DeberiaCobrarMontoMensualCompleto() {
        // 1.
        BigDecimal costoMensual = new BigDecimal("50000");
        TarifaSuscripcion tarifa = new TarifaSuscripcion(costoMensual);

        // 2.
        Auto auto = new Auto("ABC123", "Toyota", "Corolla", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("123", "Ana", "Perez", "a@mail.com", "111");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 15);
        Reserva reserva = new Reserva(auto, cliente, inicio, fin);

        // 3
        BigDecimal resultado = tarifa.calcularCostoBase(reserva);

        // 4
        assertEquals("Debería cobrar el costo mensual completo sin importar los días", costoMensual, resultado);
    }

    @Test
    public void calcularCostoBase_ReservaNula_DeberiaDevolverCero() {
        TarifaSuscripcion tarifa = new TarifaSuscripcion(new BigDecimal("50000"));

        BigDecimal resultado = tarifa.calcularCostoBase(null);

        assertEquals("Si la reserva es nula, debe devolver 0", BigDecimal.ZERO, resultado);
    }
}

