package reservas.reserva.costo;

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
        // costo fijo mensual si la reserva cae dentro de un mes de suscripción activa
        // ... (Implementación más compleja que verifica el cliente/suscripción)
        return this.costoFijoMensual; 
    }
}