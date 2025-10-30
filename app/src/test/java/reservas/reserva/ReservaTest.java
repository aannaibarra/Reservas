package reservas.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.costo.ServicioExtra;
import reservas.reserva.costo.promociones.Promocion;

public class ReservaTest {

    @Test
    public void constructor_DeberiaInicializarConValoresPorDefecto() {
        var cliente = new ClienteParticular("123", "Ana", "Ibarra", "a@a.com", "123");
        var vehiculo = new Auto("ABC123", "Ford", "Fiesta", 5, new MotorCombustion());
        var fechaInicio = LocalDate.of(2025, 11, 10);
        var fechaFin = LocalDate.of(2025, 11, 12);

        Reserva reserva = new Reserva(vehiculo, cliente, fechaInicio, fechaFin);

        assertEquals(EstadoReserva.PENDIENTE, reserva.getEstado());
        assertEquals(BigDecimal.ZERO, reserva.getCostoBase());
        assertEquals(BigDecimal.ZERO, reserva.getCostoTotal());
        assertTrue(reserva.getExtras().isEmpty());
        assertTrue(reserva.getPromociones().isEmpty());
    }

    @Test
    public void agregarServicioExtra_DeberiaSumarCosto() {
        var cliente = new ClienteParticular("1", "A", "B", "e@e.com", "1");
        var vehiculo = new Auto("AAA111", "VW", "Golf", 5, new MotorCombustion());
        var reserva = new Reserva(vehiculo, cliente, LocalDate.now(), LocalDate.now().plusDays(1));

        reserva.setCostoBase(new BigDecimal("1000"));
        reserva.agregarServicioExtra(new ServicioExtra("GPS", new BigDecimal("200")));
        reserva.agregarServicioExtra(new ServicioExtra("Silla bebé", new BigDecimal("300")));

        assertEquals(0, new BigDecimal("1500").compareTo(reserva.getCostoTotal()));
    }

    @Test
    public void aplicarPromocion_DeberiaRestarDescuento() {
        var cliente = new ClienteParticular("1", "A", "B", "e@e.com", "1");
        var vehiculo = new Auto("AAA111", "VW", "Golf", 5, new MotorCombustion());
        var reserva = new Reserva(vehiculo, cliente, LocalDate.now(), LocalDate.now().plusDays(1));

        reserva.setCostoBase(new BigDecimal("1000"));

        Promocion promo = new Promocion() {
            @Override
            public BigDecimal calcularDescuento(Reserva r) {
                return new BigDecimal("100");
            }

            @Override
            public String getNombre() {
                return "Descuento fijo test";
            }
        };

        reserva.aplicarPromocion(promo);

        assertEquals(0, new BigDecimal("900").compareTo(reserva.getCostoTotal()));
    }


    @Test
    public void aplicarPromocion_QueSuperaCosto_DeberiaDejarEnCero() {
        var cliente = new ClienteParticular("1", "A", "B", "e@e.com", "1");
        var vehiculo = new Auto("AAA111", "VW", "Golf", 5, new MotorCombustion());
        var reserva = new Reserva(vehiculo, cliente, LocalDate.now(), LocalDate.now().plusDays(1));

        reserva.setCostoBase(new BigDecimal("100"));

        Promocion promo = new Promocion() {
            @Override
            public BigDecimal calcularDescuento(Reserva r) {
                return new BigDecimal("200");
            }

            @Override
            public String getNombre() {
                return "Descuento mayor que el costo base";
            }
        };

        reserva.aplicarPromocion(promo);

        // Como el descuento supera el costo, el total no debe ser negativo
        assertEquals(BigDecimal.ZERO, reserva.getCostoTotal());
    }


    @Test
    public void cambiarEstado_DeberiaActualizarCorrectamente() {
        var cliente = new ClienteParticular("1", "A", "B", "e@e.com", "1");
        var vehiculo = new Auto("AAA111", "VW", "Golf", 5, new MotorCombustion());
        var reserva = new Reserva(vehiculo, cliente, LocalDate.now(), LocalDate.now().plusDays(1));

        reserva.confirmar();
        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());

        reserva.cancelar();
        assertEquals(EstadoReserva.CANCELADA, reserva.getEstado());

        reserva.finalizar();
        assertEquals(EstadoReserva.FINALIZADA, reserva.getEstado());
    }

    @Test
    public void equals_ConMismosDatos_DeberiaSerIgual() {
        var cliente = new ClienteParticular("1", "A", "B", "e@e.com", "1");
        var vehiculo = new Auto("AAA111", "VW", "Golf", 5, new MotorCombustion());
        var f1 = LocalDate.of(2025, 11, 10);
        var f2 = LocalDate.of(2025, 11, 12);

        var r1 = new Reserva(vehiculo, cliente, f1, f2);
        var r2 = new Reserva(vehiculo, cliente, f1, f2);

        assertEquals(r1, r2);
        assertEquals(r1.hashCode(), r2.hashCode());
    }
}
