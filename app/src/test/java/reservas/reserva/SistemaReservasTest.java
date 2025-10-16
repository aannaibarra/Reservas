package reservas.reserva;

import static org.junit.Assert.*;
import org.junit.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import reservas.cliente.Cliente;
import reservas.cliente.ClienteParticular;
import reservas.flota.Vehiculo;
import reservas.flota.Auto;
import reservas.flota.motor.MotorCombustion;
import reservas.reserva.excepciones.FechasInvalidasException;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;

public class SistemaReservasTest {

   @Test
    public void crearReserva_ConDatosValidos_DeberiaCrearReservaExitosa() throws Exception {
        // Arrange
        SistemaReservas sistema = new SistemaReservas();
        Vehiculo vehiculo = new Auto("AC123BD", "Ford", "Focus", 5, new MotorCombustion());
        Cliente cliente = new ClienteParticular("40123456", "Anna", "Ibarra", "a@email.com", "555-1234");
        LocalDate fechaInicio = LocalDate.of(2025, 10, 20);
        LocalDate fechaFin = LocalDate.of(2025, 10, 23);

        BigDecimal tarifaDiariaDelMomento = new BigDecimal("15000");
        
        Reserva reserva = sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFin, tarifaDiariaDelMomento);

        assertNotNull("La reserva no debería ser nula.", reserva);
        assertEquals("El vehículo no coincide.", vehiculo, reserva.getVehiculo());
        assertEquals("El estado inicial debe ser PENDIENTE.", EstadoReserva.PENDIENTE, reserva.getEstado());
        assertEquals("El costo total es incorrecto.", new BigDecimal("45000"), reserva.getCostoTotal());
    }

    @Test(expected = FechasInvalidasException.class)
    public void crearReserva_ConFechaFinAnteriorAInicio_DeberiaLanzarExcepcion() throws Exception {
        SistemaReservas sistema = new SistemaReservas();
        Vehiculo vehiculo = new Auto("AC123BD", "Ford", "Focus", 5, new MotorCombustion());
        Cliente cliente = new ClienteParticular("40123456", "Juan", "Ibarra", "a@email.com", "555-1234");
        LocalDate fechaInicio = LocalDate.of(2025, 10, 20);
        LocalDate fechaFinInvalida = LocalDate.of(2025, 10, 19); 

        sistema.crearReserva(vehiculo, cliente, fechaInicio, fechaFinInvalida, new BigDecimal("10000"));
    }

    @Test(expected = VehiculoNoDisponibleException.class)
    public void crearReserva_ConVehiculoYaReservado_DeberiaLanzarExcepcion() throws Exception {
        SistemaReservas sistema = new SistemaReservas();
        Vehiculo vehiculo = new Auto("AC123BD", "Ford", "Focus", 5, new MotorCombustion());
       Cliente cliente = new ClienteParticular("40123456", "Anna", "Ibarra", "a@email.com", "555-1234");

        Reserva reservaExistente = sistema.crearReserva(vehiculo, cliente, LocalDate.of(2025, 10, 20), LocalDate.of(2025, 10, 23), new BigDecimal("10000"));
        sistema.confirmarReserva(reservaExistente);

        LocalDate nuevaFechaInicio = LocalDate.of(2025, 10, 22);
        LocalDate nuevaFechaFin = LocalDate.of(2025, 10, 25);
        
        sistema.crearReserva(vehiculo, cliente, nuevaFechaInicio, nuevaFechaFin, new BigDecimal("12000"));
    }
}