package reservas.reserva.costo.tarifas;
import java.math.BigDecimal;
import java.time.LocalDate;

import reservas.reserva.Reserva;

public class TarifaTemporada extends Tarifa {
    private LocalDate fechaInicioTemporada;
    private LocalDate fechaFinTemporada;
    private BigDecimal costoPorTemporada;

    public TarifaTemporada(LocalDate fechaInicioTemporada,LocalDate fechaFinTemporada,BigDecimal costoPorTemporada) {
        super("Tarifa por Temporada Alta");
        this.fechaInicioTemporada = fechaInicioTemporada;
        this.fechaFinTemporada = fechaFinTemporada;
        this.costoPorTemporada = costoPorTemporada;
    }

    @Override
    public BigDecimal calcularCostoBase(Reserva reserva) {
        if (reserva == null || reserva.getFechaInicio() == null || reserva.getFechaFin() == null) {
            return BigDecimal.ZERO;
        }

        LocalDate iniRes = reserva.getFechaInicio();
        LocalDate finRes = reserva.getFechaFin();

        if (finRes.isBefore(fechaInicioTemporada) || iniRes.isAfter(fechaFinTemporada)) {
            return BigDecimal.ZERO;
        }

        return costoPorTemporada;
    }

}