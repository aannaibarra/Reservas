package reservas.reserva.costo;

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
        long dias = ChronoUnit.DAYS.between(reserva.getFechaInicio(), reserva.getFechaFin());
    
        long diasDeReserva = dias + 1; 
        
        return costoPorDia.multiply(BigDecimal.valueOf(diasDeReserva));
    }

    public BigDecimal getCostoPorDia() {
        return costoPorDia;
    }
}