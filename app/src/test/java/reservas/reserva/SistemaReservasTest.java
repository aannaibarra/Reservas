package reservas.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse; // Necesario importar List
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
import reservas.reserva.costo.Tarifa;
import reservas.reserva.costo.TarifaDiaria;
import reservas.reserva.excepciones.FechasInvalidasException;
import reservas.reserva.excepciones.OperacionReservaInvalidaException;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;

public class SistemaReservasTest {

    // Método auxiliar necesario para las aserciones
    private boolean vehiculoEstaEnLista(List<Vehiculo> lista, String patente) {
        if (lista == null || patente == null) return false;
        for (Vehiculo v : lista) {
            if (v.getPatente().equals(patente)) {
                return true;
            }
        }
        return false;
    }

    @Test
    public void crearReserva_ConDatosValidosVehiculoDisponible_DeberiaCrearReservaPendiente() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("40123456", "Anna", "Ibarra", "a@email.com", "555-1234");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin = LocalDate.of(2025, 11, 12); // Son 3 días: 10, 11, 12
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));

        Reserva reserva = sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFin, tarifa);

        assertNotNull(reserva);
        assertEquals(vehiculo, reserva.getVehiculo());
        assertEquals(cliente, reserva.getCliente());
        assertEquals(fechaInicio, reserva.getFechaInicio());
        assertEquals(fechaFin, reserva.getFechaFin());
        assertEquals(EstadoReserva.PENDIENTE, reserva.getEstado());
        // Ajuste cálculo tarifa diaria: between es exclusivo del final, +1 día en TarifaDiaria
        assertEquals(0, new BigDecimal("3000").compareTo(reserva.getCostoBase()));
        assertEquals(0, new BigDecimal("3000").compareTo(reserva.getCostoTotal()));
        assertTrue(sistema.getTodasLasReservas().contains(reserva));
    }

    @Test(expected = FechasInvalidasException.class)
    public void crearReserva_ConFechaFinAnteriorAInicio_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        Cliente cliente = new ClienteParticular("40123456", "Juan", "Perez", "j@email.com", "123");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFinInvalida = LocalDate.of(2025, 11, 9);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));

        sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFinInvalida, tarifa);
    }

     @Test(expected = VehiculoNoDisponibleException.class)
    public void crearReserva_ConVehiculoInexistenteEnFlota_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        Cliente cliente = new ClienteParticular("40123456", "Test", "User", "t@email.com", "456");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin = LocalDate.of(2025, 11, 12);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));

        sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFin, tarifa);
    }

    @Test(expected = VehiculoNoDisponibleException.class)
    public void crearReserva_ConVehiculoEnMantenimiento_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        flota.cambiarEstadoVehiculo("ABC123", EstadoVehiculo.MANTENIMIENTO);

        Cliente cliente = new ClienteParticular("40123456", "Test", "User", "t@email.com", "456");
        LocalDate fechaInicio = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin = LocalDate.of(2025, 11, 12);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));

        sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFin, tarifa);
    }


    @Test(expected = VehiculoNoDisponibleException.class)
    public void crearReserva_ConSolapeConReservaConfirmada_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente1 = new ClienteParticular("111", "Cliente", "Uno", "c1@email.com", "1");
        Cliente cliente2 = new ClienteParticular("222", "Cliente", "Dos", "c2@email.com", "2");
        LocalDate fechaInicio1 = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin1 = LocalDate.of(2025, 11, 15);
        LocalDate fechaInicio2 = LocalDate.of(2025, 11, 14); // Solapa
        LocalDate fechaFin2 = LocalDate.of(2025, 11, 18);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));

        Reserva reserva1 = sistema.crearReserva(vehiculo, cliente1, fechaInicio1, fechaFin1, tarifa);
        sistema.confirmarReserva(reserva1);
        flota.cambiarEstadoVehiculo("ABC123", EstadoVehiculo.DISPONIBLE); // Forzar disponible para probar solape

        sistema.crearReserva(vehiculo, cliente2, fechaInicio2, fechaFin2, tarifa);
    }

     @Test
    public void crearReserva_SinSolapeConReservaConfirmada_DeberiaCrearReserva() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente1 = new ClienteParticular("111", "Cliente", "Uno", "c1@email.com", "1");
        Cliente cliente2 = new ClienteParticular("222", "Cliente", "Dos", "c2@email.com", "2");
        LocalDate fechaInicio1 = LocalDate.of(2025, 11, 10);
        LocalDate fechaFin1 = LocalDate.of(2025, 11, 15);
        LocalDate fechaInicio2 = LocalDate.of(2025, 11, 16); // No solapa
        LocalDate fechaFin2 = LocalDate.of(2025, 11, 18);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));

        Reserva reserva1 = sistema.crearReserva(vehiculo, cliente1, fechaInicio1, fechaFin1, tarifa);
        sistema.confirmarReserva(reserva1);
        flota.cambiarEstadoVehiculo("ABC123", EstadoVehiculo.DISPONIBLE);

        Reserva reserva2 = sistema.crearReserva(vehiculo, cliente2, fechaInicio2, fechaFin2, tarifa);

        assertNotNull(reserva2);
        assertEquals(EstadoReserva.PENDIENTE, reserva2.getEstado());
    }

    @Test
    public void confirmarReserva_ReservaPendienteVehiculoDisponible_DeberiaConfirmarYCambiarEstadoVehiculo() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 12);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);

        sistema.confirmarReserva(reserva);

        assertEquals(EstadoReserva.CONFIRMADA, reserva.getEstado());
        List<Vehiculo> rentados = flota.listarVehiculosPorEstado(EstadoVehiculo.RENTADO);
        assertTrue(vehiculoEstaEnLista(rentados, "ABC123"));
        List<Vehiculo> disponibles = flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
        assertFalse(vehiculoEstaEnLista(disponibles, "ABC123"));
    }

    @Test(expected = OperacionReservaInvalidaException.class)
    public void confirmarReserva_ReservaYaConfirmada_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 12);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);
        sistema.confirmarReserva(reserva);

        sistema.confirmarReserva(reserva);
    }

    @Test(expected = VehiculoNoDisponibleException.class)
    public void confirmarReserva_VehiculoYaNoDisponiblePorEstado_DeberiaLanzarExcepcion() throws Exception {
         Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 12);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);

        flota.cambiarEstadoVehiculo("ABC123", EstadoVehiculo.MANTENIMIENTO);

        sistema.confirmarReserva(reserva);
    }

    @Test
    public void cancelarReserva_ReservaPendiente_DeberiaCancelar() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.of(2025, 11, 10);
        LocalDate fin = LocalDate.of(2025, 11, 12);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);

        sistema.cancelarReserva(reserva);

        assertEquals(EstadoReserva.CANCELADA, reserva.getEstado());
        List<Vehiculo> disponibles = flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
        assertTrue(vehiculoEstaEnLista(disponibles, "ABC123"));
    }

    @Test
    public void cancelarReserva_ReservaConfirmadaAntesDeInicio_DeberiaCancelarYLiberarVehiculo() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().plusDays(10);
        LocalDate fin = LocalDate.now().plusDays(15);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);
        sistema.confirmarReserva(reserva);

        sistema.cancelarReserva(reserva);

        assertEquals(EstadoReserva.CANCELADA, reserva.getEstado());
        List<Vehiculo> disponibles = flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
        assertTrue(vehiculoEstaEnLista(disponibles, "ABC123"));
        List<Vehiculo> rentados = flota.listarVehiculosPorEstado(EstadoVehiculo.RENTADO);
        assertFalse(vehiculoEstaEnLista(rentados, "ABC123"));
    }

    @Test(expected = OperacionReservaInvalidaException.class)
    public void cancelarReserva_ReservaConfirmadaYaIniciada_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().minusDays(2);
        LocalDate fin = LocalDate.now().plusDays(2);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);
        sistema.confirmarReserva(reserva);

        sistema.cancelarReserva(reserva);
    }

    @Test(expected = OperacionReservaInvalidaException.class)
    public void cancelarReserva_ReservaYaCancelada_DeberiaLanzarExcepcion() throws Exception {
         Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().plusDays(10);
        LocalDate fin = LocalDate.now().plusDays(15);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);
        sistema.cancelarReserva(reserva);

        sistema.cancelarReserva(reserva);
    }

     @Test
    public void finalizarReserva_ReservaConfirmada_DeberiaFinalizarYLiberarVehiculo() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().minusDays(5);
        LocalDate fin = LocalDate.now().minusDays(1);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);
        sistema.confirmarReserva(reserva);

        sistema.finalizarReserva(reserva);

        assertEquals(EstadoReserva.FINALIZADA, reserva.getEstado());
        List<Vehiculo> disponibles = flota.listarVehiculosPorEstado(EstadoVehiculo.DISPONIBLE);
        assertTrue(vehiculoEstaEnLista(disponibles, "ABC123"));
        List<Vehiculo> rentados = flota.listarVehiculosPorEstado(EstadoVehiculo.RENTADO);
        assertFalse(vehiculoEstaEnLista(rentados, "ABC123"));
    }

     @Test(expected = OperacionReservaInvalidaException.class)
    public void finalizarReserva_ReservaPendiente_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().plusDays(1);
        LocalDate fin = LocalDate.now().plusDays(3);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);

        sistema.finalizarReserva(reserva);
    }

     @Test(expected = OperacionReservaInvalidaException.class)
    public void finalizarReserva_ReservaYaFinalizada_DeberiaLanzarExcepcion() throws Exception {
        Flota flota = new Flota();
        SistemaReservas sistema = new SistemaReservas(flota);
        MotorCombustion motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Ford", "Focus", 5, motor);
        flota.agregarVehiculo(vehiculo);
        Cliente cliente = new ClienteParticular("111", "Test", "Test", "t@e.com", "1");
        LocalDate inicio = LocalDate.now().minusDays(5);
        LocalDate fin = LocalDate.now().minusDays(1);
        Tarifa tarifa = new TarifaDiaria(new BigDecimal("1000"));
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, inicio, fin, tarifa);
        sistema.confirmarReserva(reserva);
        sistema.finalizarReserva(reserva);

        sistema.finalizarReserva(reserva);
    }

     @Test
     public void getTodasLasReservas_DeberiaDevolverCopiaDeLista() throws Exception {
         Flota flota = new Flota();
         SistemaReservas sistema = new SistemaReservas(flota);
         MotorCombustion motor = new MotorCombustion();
         Vehiculo v1 = new Auto("V1", "M", "M", 5, motor);
         Vehiculo v2 = new Auto("V2", "M", "M", 5, motor);
         flota.agregarVehiculo(v1);
         flota.agregarVehiculo(v2);
         Cliente c1 = new ClienteParticular("1", "C", "U", "e", "t");
         Tarifa t = new TarifaDiaria(BigDecimal.ONE);
         Reserva r1 = sistema.crearReserva(v1, c1, LocalDate.now(), LocalDate.now().plusDays(1), t);
         Reserva r2 = sistema.crearReserva(v2, c1, LocalDate.now().plusDays(2), LocalDate.now().plusDays(3), t);

         List<Reserva> todas = sistema.getTodasLasReservas();

         assertEquals(2, todas.size());
         assertTrue(todas.contains(r1));
         assertTrue(todas.contains(r2));

         try {
             todas.clear();
         } catch(UnsupportedOperationException e) {
            // OK
         }
         assertEquals(2, sistema.getTodasLasReservas().size());
     }
}