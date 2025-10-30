package reservas.reserva;

import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.cliente.Cliente;
import reservas.cliente.ClienteParticular;
import reservas.flota.Auto;
import reservas.flota.EstadoVehiculo;
import reservas.flota.Flota;
import reservas.flota.Vehiculo;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.costo.ParametrosSistema;
import reservas.reserva.excepciones.FechasInvalidasException;
import reservas.reserva.excepciones.InicializacionSistemaException;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;

public class SistemaReservasTest {

    private boolean vehiculoEstaEnLista(List<Vehiculo> lista, String patente) {
        if (lista == null || patente == null) return false;
        for (Vehiculo v : lista) {
            if (v.getPatente().equals(patente)) return true;
        }
        return false;
    }

    @Test
    public void crearReserva_ConDatosValidosVehiculoDisponible_DeberiaCrearReservaPendiente() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("40123456", "Anna", "Ibarra", "a@email.com", "555-1234");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin = LocalDate.of(2025, 11, 12);

        Reserva reserva = sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFin);

        assertNotNull(reserva);
        assertEquals(vehiculo, reserva.getVehiculo());
        assertEquals(cliente, reserva.getCliente());
        assertEquals(fechaInicio, reserva.getFechaInicio());
        assertEquals(fechaFin, reserva.getFechaFin());
        assertEquals(EstadoReserva.PENDIENTE, reserva.getEstado());
        assertTrue(sistema.getTodasLasReservas().contains(reserva));
    }

    @Test(expected = FechasInvalidasException.class)
    public void crearReserva_ConFechaFinAnteriorAInicio_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        Cliente cliente = new ClienteParticular("40123456", "Juan", "Perez", "j@email.com", "123");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFinInvalida = LocalDate.of(2025, 11, 9);

        sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFinInvalida);
    }

    @Test(expected = VehiculoNoDisponibleException.class)
    public void crearReserva_ConVehiculoInexistenteEnFlota_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("XYZ999", "Fiat", "Punto", 5, motor);
        Cliente cliente = new ClienteParticular("123", "Test", "User", "t@email.com", "456");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin = LocalDate.of(2025, 11, 12);

        sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFin);
    }

    @Test(expected = VehiculoNoDisponibleException.class)
    public void crearReserva_ConVehiculoEnMantenimiento_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        flota.cambiarEstadoVehiculo("ABC123", EstadoVehiculo.MANTENIMIENTO);
        Cliente cliente = new ClienteParticular("40123456", "Test", "User", "t@email.com", "456");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 12);

        sistema.crearReserva(vehiculo, cliente, inicio, fin);
    }

    @Test(expected = InicializacionSistemaException.class)
    public void constructor_SinParametros_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        new SistemaReservas(flota, null);
    }

    @Test
    public void confirmarReserva_ReservaPendienteVehiculoDisponible_DeberiaConfirmarYCambiarEstadoVehiculo() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 12);

        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin);
        sistema.confirmarReserva(reserva);

        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());
        assertTrue(vehiculoEstaEnLista(flota.listarVehiculosPorEstado(EstadoVehiculo.RENTADO), "ABC123"));
        assertFalse(vehiculoEstaEnLista(flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE), "ABC123"));
    }

    @Test
    public void finalizarReserva_ReservaConfirmada_DeberiaFinalizarYLiberarVehiculo() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().minusDays(5);
        LocalDate fin = LocalDate.now().minusDays(1);

        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin);
        sistema.confirmarReserva(reserva);
        sistema.finalizarReserva(reserva);

        assertEquals(EstadoReserva.FINALIZADA, reserva.getEstado());
        assertTrue(vehiculoEstaEnLista(flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE), "ABC123"));
        assertFalse(vehiculoEstaEnLista(flota.listarVehiculosPorEstado(EstadoVehiculo.RENTADO), "ABC123"));
    }

    @Test
    public void getTodasLasReservas_DeberiaDevolverCopiaDeLista() throws Exception {
        Flota flota = new Flota();
        ParametrosSistema parametros = new ParametrosSistema();
        SistemaReservas sistema = new SistemaReservas(flota, parametros);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo v1 = new Auto("V1", "M", "M", 5, motor);
        Vehiculo v2 = new Auto("V2", "M", "M", 5, motor);
        flota.agregarVehiculo(v1);
        flota.agregarVehiculo(v2);
        Cliente c1 = new ClienteParticular("1", "C", "U", "e", "t");

        Reserva r1 = sistema.crearReserva(v1, c1, LocalDate.now(), LocalDate.now().plusDays(1));
        Reserva r2 = sistema.crearReserva(v2, c1, LocalDate.now().plusDays(2), LocalDate.now().plusDays(3));

        List<Reserva> todas = sistema.getTodasLasReservas();

        assertEquals(2, todas.size());
        assertTrue(todas.contains(r1));
        assertTrue(todas.contains(r2));

        todas.clear(); 
        assertEquals(2, sistema.getTodasLasReservas().size());
    }
}
