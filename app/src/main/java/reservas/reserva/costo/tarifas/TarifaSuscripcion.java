package reservas.reserva.costo.tarifas;

import java.math.BigDecimal;

import reservas.reserva.Reserva;

public class TarifaSuscripcion extends Tarifa {
    private BigDecimal costoFijoMensual;

    public TarifaSuscripcion(BigDecimal costoFijoMensual) {
        super("Tarifa por Suscripción");
        this.costoFijoMensual = costoFijoMensual;
    }

    @Override
    public BigDecimal calcularCostoBase(Reserva reserva) {
        if (reserva == null || reserva.getFechaInicio() == null || reserva.getFechaFin() == null) {
            return BigDecimal.ZERO;
        }
        return costoFijoMensual;
    }
}
