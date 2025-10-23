package reservas.reserva.costo;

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
        // Lógica: Si la reserva cae en temporada alta, aplica el costo fijo de la temporada
        // ... (Implementación que verifica si las fechas de reserva coinciden con la temporada)
        return BigDecimal.ZERO; 
    }
}