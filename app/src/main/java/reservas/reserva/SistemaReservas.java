package reservas.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import reservas.cliente.Cliente;
import reservas.flota.EstadoVehiculo;
import reservas.flota.Flota;
import reservas.flota.Vehiculo;
import reservas.flota.mantenimiento.Mantenimiento;
import reservas.reserva.costo.ParametrosSistema;
import reservas.reserva.costo.promociones.Promocion;
import reservas.reserva.costo.tarifas.Tarifa;
import reservas.reserva.excepciones.FechasInvalidasException;
import reservas.reserva.excepciones.InicializacionSistemaException;
import reservas.reserva.excepciones.OperacionReservaInvalidaException;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;

public class SistemaReservas {

    private List<Reserva> reservas;
    private ParametrosSistema parametros;

    public SistemaReservas(Flota flota, ParametrosSistema parametros) throws InicializacionSistemaException {
        if (flota == null) {
            throw new InicializacionSistemaException("La flota no puede ser nula al iniciar el sistema.");
        }
        if (parametros == null) {
            throw new InicializacionSistemaException("Los parámetros del sistema no pueden ser nulos.");
        }

        this.parametros = parametros;
        this.reservas = new ArrayList<>();
    }

    public Reserva crearReserva(Vehiculo vehiculo, Cliente cliente,
                                LocalDate fechaInicio, LocalDate fechaFin)
            throws VehiculoNoDisponibleException, FechasInvalidasException {

        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new FechasInvalidasException("Las fechas proporcionadas son inválidas.");
        }

        if (!isDisponible(vehiculo, fechaInicio, fechaFin)) {
            throw new VehiculoNoDisponibleException(
                    "El vehículo " + vehiculo.getPatente() + " no está disponible para las fechas solicitadas.");
        }

        reservas.reserva.costo.tarifas.RepositorioTarifas repoTarifas =
                new reservas.reserva.costo.tarifas.RepositorioTarifas();

        Tarifa tarifa = repoTarifas.obtenerTarifaPara(vehiculo);

        Reserva nueva = new Reserva(vehiculo, cliente, fechaInicio, fechaFin);
        BigDecimal costoBase = tarifa.calcularCostoBase(nueva);
        nueva.setCostoBase(costoBase);

        reservas.reserva.costo.promociones.RepositorioPromociones repoPromos =
                new reservas.reserva.costo.promociones.RepositorioPromociones(parametros);

        for (Promocion promo : repoPromos.getPromociones()) {
            nueva.aplicarPromocion(promo);
        }

        this.reservas.add(nueva);
        return nueva;
    }

    public void confirmarReserva(Reserva reserva)
            throws VehiculoNoDisponibleException, OperacionReservaInvalidaException {

        if (reserva.getEstado() != EstadoReserva.PENDIENTE) {
            throw new OperacionReservaInvalidaException(
                    "Solo se pueden confirmar reservas en estado PENDIENTE. Estado actual: " + reserva.getEstado());
        }

        if (!isDisponible(reserva.getVehiculo(), reserva.getFechaInicio(), reserva.getFechaFin())) {
            throw new VehiculoNoDisponibleException("El vehículo ya no está disponible.");
        }

        reserva.confirmar();
    }

    public void cancelarReserva(Reserva reserva)
            throws OperacionReservaInvalidaException {

        LocalDate hoy = LocalDate.now();

        boolean esCancelable =
                reserva.getEstado() == EstadoReserva.PENDIENTE ||
                (reserva.getEstado() == EstadoReserva.CONFIRMADA &&
                 reserva.getFechaInicio().isAfter(hoy));

        if (!esCancelable) {
            throw new OperacionReservaInvalidaException("No se puede cancelar la reserva. Estado actual: "
                    + reserva.getEstado() + ", Fecha inicio: " + reserva.getFechaInicio());
        }

        reserva.cancelar();
    }

    public Mantenimiento finalizarReserva(Reserva reserva)
        throws OperacionReservaInvalidaException {

        if (reserva.getEstado() != EstadoReserva.CONFIRMADA) {
            throw new OperacionReservaInvalidaException(
                    "Solo se pueden finalizar reservas CONFIRMADAS.");
        }

        return reserva.finalizarYGenerarMantenimiento();
    }


    private boolean isDisponible(Vehiculo vehiculo, LocalDate nuevaFechaInicio, LocalDate nuevaFechaFin)
            throws VehiculoNoDisponibleException {

        if (vehiculo == null) {
            throw new VehiculoNoDisponibleException("El vehículo no puede ser nulo.");
        }

        if (vehiculo.getEstado() != EstadoVehiculo.DISPONIBLE) {
            throw new VehiculoNoDisponibleException(
                    "El vehículo " + vehiculo.getPatente() +
                    " no está disponible actualmente. Estado: " + vehiculo.getEstado());
        }

        for (Reserva existente : this.reservas) {
            if (!existente.getVehiculo().equals(vehiculo)) continue;
            if (existente.getEstado() != EstadoReserva.CONFIRMADA) continue;

            boolean inicioAntesDeFin = !existente.getFechaInicio().isAfter(nuevaFechaFin);
            boolean finDespuesDeInicio = !existente.getFechaFin().isBefore(nuevaFechaInicio);

            if (inicioAntesDeFin && finDespuesDeInicio) {
                throw new VehiculoNoDisponibleException(String.format(
                        "El vehículo %s ya tiene una reserva confirmada (%s a %s) que se solapa con las fechas solicitadas (%s a %s).",
                        vehiculo.getPatente(),
                        existente.getFechaInicio(),
                        existente.getFechaFin(),
                        nuevaFechaInicio,
                        nuevaFechaFin));
            }
        }

        return true;
    }

    public List<Reserva> getTodasLasReservas() {
        return new ArrayList<>(this.reservas);
    }
}
