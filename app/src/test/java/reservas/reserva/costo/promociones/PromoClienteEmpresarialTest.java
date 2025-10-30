package reservas.reserva.costo.promociones;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteEmpresarial;
import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.Reserva;

public class PromoClienteEmpresarialTest {

    @Test
    public void calcularDescuento_ClienteEmpresarial_DeberiaAplicarDescuento() {
        BigDecimal descuento = new BigDecimal("0.15"); // 15%
        PromoClienteEmpresarial promo = new PromoClienteEmpresarial(descuento);

        ClienteEmpresarial cliente = new ClienteEmpresarial("20123456789", "TechCorp", "ventas@techcorp.com", "555-1111");
        Auto auto = new Auto("EMP001", "Toyota", "Hilux", 5, new MotorCombustion());
        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 12));
        reserva.setCostoBase(new BigDecimal("10000"));

        BigDecimal resultado = promo.calcularDescuento(reserva);

        assertEquals("Debe aplicar descuento del 15% al cliente empresarial", 0, resultado.compareTo(new BigDecimal("1500")));
    }

    @Test
    public void calcularDescuento_ClienteParticular_DeberiaDevolverCero() {
        BigDecimal descuento = new BigDecimal("0.15");
        PromoClienteEmpresarial promo = new PromoClienteEmpresarial(descuento);

        ClienteParticular cliente = new ClienteParticular("40123456", "Ana", "Pérez", "ana@mail.com", "555-2222");
        Auto auto = new Auto("PAR001", "Ford", "Focus", 5, new MotorCombustion());
        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 11, 10), LocalDate.of(2025, 11, 12));
        reserva.setCostoBase(new BigDecimal("10000"));

        BigDecimal resultado = promo.calcularDescuento(reserva);

        assertEquals("Clientes particulares no deben recibir descuento", 0, resultado.compareTo(BigDecimal.ZERO));
    }

    @Test
    public void calcularDescuento_ReservaNula_DeberiaDevolverCero() {
        BigDecimal descuento = new BigDecimal("0.15");
        PromoClienteEmpresarial promo = new PromoClienteEmpresarial(descuento);

        BigDecimal resultado = promo.calcularDescuento(null);

        assertEquals("Reserva nula no debe causar error", 0, resultado.compareTo(BigDecimal.ZERO));
    }
}
