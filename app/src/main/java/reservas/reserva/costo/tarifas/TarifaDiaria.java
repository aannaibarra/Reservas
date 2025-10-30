package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;

import reservas.reserva.Reserva;

public class TarifaDiaria extends Tarifa {
    private BigDecimal costoPorDia;

    public TarifaDiaria(BigDecimal costoPorDia) {
        super("Tarifa Diaria");
        this.costoPorDia = costoPorDia;
    }

    @Override
    public BigDecimal calcularCostoBase(Reserva reserva) {
        if (reserva == null || reserva.getFechaInicio() == null || reserva.getFechaFin() == null) {
            return BigDecimal.ZERO;
        }

        // Si la fecha final es anterior, se devuelve cero
        if (reserva.getFechaFin().isBefore(reserva.getFechaInicio())) {
            return BigDecimal.ZERO;
        }

        long dias = ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin()) + 1;

        return costoPorDia.multiply(BigDecimal.valueOf(dias));
    }

    public BigDecimal getCostoPorDia() {
        return costoPorDia;
    }
}
