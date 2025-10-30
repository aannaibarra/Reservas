package reservas.reserva.costo.promociones;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Month;
import java.util.HashSet;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.Reserva;

public class PromoTemporadaBajaTest {

    @Test
    public void calcularDescuento_MesEnTemporadaBaja_DeberiaAplicarDescuento() {
        // Configurar descuento del 20% en los meses de junio y julio
        Set<Month> mesesBaja = new HashSet<>();
        mesesBaja.add(Month.JUNE);
        mesesBaja.add(Month.JULY);

        PromoTemporadaBaja promo = new PromoTemporadaBaja(new BigDecimal("0.20"), mesesBaja);

        // Crear reserva en junio
        Auto auto = new Auto("ABC123", "Ford", "Focus", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("1", "Ana", "Perez", "a@mail.com", "111");
        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 6, 10), LocalDate.of(2025, 6, 12));
        reserva.setCostoBase(new BigDecimal("10000"));

        BigDecimal descuento = promo.calcularDescuento(reserva);

        assertEquals("Debe aplicar descuento de temporada baja", 0, descuento.compareTo(new BigDecimal("2000")));
    }

    @Test
    public void calcularDescuento_MesFueraDeTemporadaBaja_DeberiaDevolverCero() {
        Set<Month> mesesBaja = new HashSet<>();
        mesesBaja.add(Month.JUNE);
        mesesBaja.add(Month.JULY);

        PromoTemporadaBaja promo = new PromoTemporadaBaja(new BigDecimal("0.20"), mesesBaja);

        Auto auto = new Auto("DEF456", "Toyota", "Corolla", 5, new MotorCombustion());
        ClienteParticular cliente = new ClienteParticular("2", "Luis", "Gomez", "l@mail.com", "222");
        Reserva reserva = new Reserva(auto, cliente, LocalDate.of(2025, 9, 10), LocalDate.of(2025, 9, 12));
        reserva.setCostoBase(new BigDecimal("10000"));

        BigDecimal descuento = promo.calcularDescuento(reserva);

        assertEquals("Fuera de temporada baja no debe aplicar descuento", 0, descuento.compareTo(BigDecimal.ZERO));
    }

    @Test
    public void calcularDescuento_ReservaNula_DeberiaDevolverCero() {
        Set<Month> mesesBaja = new HashSet<>();
        mesesBaja.add(Month.JUNE);

        PromoTemporadaBaja promo = new PromoTemporadaBaja(new BigDecimal("0.20"), mesesBaja);

        BigDecimal descuento = promo.calcularDescuento(null);

        assertEquals("Reserva nula no debe causar error", 0, descuento.compareTo(BigDecimal.ZERO));
    }
}
