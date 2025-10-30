package reservas.reserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import reservas.cliente.Cliente;
import reservas.flota.EstadoVehiculo;
import reservas.flota.Flota;
import reservas.flota.Vehiculo;
import reservas.flota.excepciones.VehiculoInexistenteException;
import reservas.reserva.costo.ParametrosSistema;
import reservas.reserva.costo.promociones.Promocion;
import reservas.reserva.costo.tarifas.Tarifa;
import reservas.reserva.excepciones.ErrorInternoOperacionException;
import reservas.reserva.excepciones.FechasInvalidasException;
import reservas.reserva.excepciones.InconsistenciaSistemaException;
import reservas.reserva.excepciones.InicializacionSistemaException;
import reservas.reserva.excepciones.OperacionReservaInvalidaException;
import reservas.reserva.excepciones.VehiculoNoDisponibleException;

public class SistemaReservas {
    private List<Reserva> reservas;
    private Flota flota;
    private ParametrosSistema parametros;

    public SistemaReservas(Flota flota, ParametrosSistema parametros) throws InicializacionSistemaException {
        if (flota == null) {
            throw new InicializacionSistemaException("La flota no puede ser nula al iniciar el sistema.");
        }
        if (parametros == null) {
            throw new InicializacionSistemaException("Los parámetros del sistema no pueden ser nulos.");
        }

        this.flota = flota;
        this.parametros = parametros;
        this.reservas = new ArrayList<>();
    }

    public Reserva crearReserva(Vehiculo vehiculo, Cliente cliente, LocalDate fechaInicio, LocalDate fechaFin)
            throws VehiculoNoDisponibleException, FechasInvalidasException {

        if (fechaInicio == null || fechaFin == null || fechaFin.isBefore(fechaInicio)) {
            throw new FechasInvalidasException("Las fechas proporcionadas son inválidas...");
        }

        if (!isDisponible(vehiculo, fechaInicio, fechaFin)) {
            throw new VehiculoNoDisponibleException(
                    "El vehículo " + vehiculo.getPatente() + " no está disponible para las fechas solicitadas.");
        }

        reservas.reserva.costo.tarifas.RepositorioTarifas repoTarifas =
                new reservas.reserva.costo.tarifas.RepositorioTarifas();

        Tarifa tarifaAplicable = repoTarifas.obtenerTarifaPara(vehiculo);

        Reserva nuevaReserva = new Reserva(vehiculo, cliente, fechaInicio, fechaFin);
        BigDecimal costoBase = tarifaAplicable.calcularCostoBase(nuevaReserva);
        nuevaReserva.setCostoBase(costoBase);

        // Aplicar todas las promociones activas del sistema
        reservas.reserva.costo.promociones.RepositorioPromociones repoPromos =
                new reservas.reserva.costo.promociones.RepositorioPromociones(parametros);

        for (Promocion promo : repoPromos.getPromociones()) {
            nuevaReserva.aplicarPromocion(promo);
        }

        this.reservas.add(nuevaReserva);
        return nuevaReserva;
    }

    public void confirmarReserva(Reserva reserva)
            throws VehiculoNoDisponibleException, OperacionReservaInvalidaException,
                   InconsistenciaSistemaException, ErrorInternoOperacionException {

        if (reserva.getEstado() != EstadoReserva.PENDIENTE) {
            throw new OperacionReservaInvalidaException(
                    "Solo se pueden confirmar reservas en estado PENDIENTE. Estado actual: " + reserva.getEstado());
        }

        isDisponible(reserva.getVehiculo(), reserva.getFechaInicio(), reserva.getFechaFin());

        try {
            flota.cambiarEstadoVehiculo(reserva.getVehiculo().getPatente(), EstadoVehiculo.RENTADO);
        } catch (VehiculoInexistenteException e) {
            throw new InconsistenciaSistemaException("Vehículo no encontrado al confirmar.", e);
        } catch (Exception e) {
            throw new ErrorInternoOperacionException("Error interno al confirmar.", e);
        }

        reserva.confirmar();
    }

    public void cancelarReserva(Reserva reserva)
            throws OperacionReservaInvalidaException, InconsistenciaSistemaException, ErrorInternoOperacionException {

        LocalDate hoy = LocalDate.now();
        boolean esCancelable = reserva.getEstado() == EstadoReserva.PENDIENTE ||
                (reserva.getEstado() == EstadoReserva.CONFIRMADA && reserva.getFechaInicio().isAfter(hoy));

        if (!esCancelable) {
            throw new OperacionReservaInvalidaException("No se puede cancelar la reserva. Estado actual: "
                    + reserva.getEstado() + ", Fecha inicio: " + reserva.getFechaInicio());
        }

        if (reserva.getEstado() == EstadoReserva.CONFIRMADA) {
            try {
                flota.cambiarEstadoVehiculo(reserva.getVehiculo().getPatente(), EstadoVehiculo.DISPONIBLE);
            } catch (VehiculoInexistenteException e) {
                throw new InconsistenciaSistemaException("Vehículo no encontrado al cancelar.", e);
            } catch (Exception e) {
                throw new ErrorInternoOperacionException("Error interno al cancelar.", e);
            }
        }

        reserva.cancelar();
    }

    public void finalizarReserva(Reserva reserva)
            throws OperacionReservaInvalidaException, InconsistenciaSistemaException, ErrorInternoOperacionException {

        if (reserva.getEstado() != EstadoReserva.CONFIRMADA) {
            throw new OperacionReservaInvalidaException(
                    "Solo se pueden finalizar reservas CONFIRMADAS. Estado actual: " + reserva.getEstado());
        }

        try {
            EstadoVehiculo estadoFinalVehiculo = EstadoVehiculo.DISPONIBLE;
            flota.cambiarEstadoVehiculo(reserva.getVehiculo().getPatente(), estadoFinalVehiculo);
        } catch (VehiculoInexistenteException e) {
            throw new InconsistenciaSistemaException("Vehículo no encontrado al finalizar.", e);
        } catch (Exception e) {
            throw new ErrorInternoOperacionException("Error interno al finalizar.", e);
        }

        reserva.finalizar();
    }

    private boolean isDisponible(Vehiculo vehiculo, LocalDate nuevaFechaInicio, LocalDate nuevaFechaFin)
            throws VehiculoNoDisponibleException {
        try {
            Vehiculo vehiculoEnFlota = null;
            List<Vehiculo> todos = flota.getTodosLosVehiculos();
            for (Vehiculo v : todos) {
                if (v.equals(vehiculo)) {
                    vehiculoEnFlota = v;
                    break;
                }
            }

            if (vehiculoEnFlota == null) {
                throw new VehiculoNoDisponibleException(
                        "El vehículo con patente " + vehiculo.getPatente() + " no existe en la flota.");
            }

            if (vehiculoEnFlota.getEstado() != EstadoVehiculo.DISPONIBLE) {
                throw new VehiculoNoDisponibleException(
                        "El vehículo " + vehiculo.getPatente() + " no está disponible actualmente. Estado: "
                                + vehiculoEnFlota.getEstado());
            }

        } catch (Exception e) {
            throw new VehiculoNoDisponibleException(
                    "No se pudo verificar el estado actual del vehículo " + vehiculo.getPatente());
        }

        for (Reserva existente : this.reservas) {
            if (existente.getVehiculo().equals(vehiculo) && existente.getEstado() == EstadoReserva.CONFIRMADA) {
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
        }
        return true;
    }

    // CONSULTAS
    public List<Reserva> getTodasLasReservas() {
        return new ArrayList<>(this.reservas);
    }
}
