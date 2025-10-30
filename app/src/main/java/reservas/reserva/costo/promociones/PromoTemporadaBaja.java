package reservas.reserva.costo.promociones;
import java.math.BigDecimal;
import java.time.Month;
import java.util.Set;

import reservas.reserva.Reserva;
public class PromoTemporadaBaja implements Promocion{
    private BigDecimal descuento;
    private Set<Month> mesesTemporadaBaja;

    public PromoTemporadaBaja(BigDecimal descuento, Set<Month> mesesTemporadaBaja) {
        this.descuento = descuento;
        this.mesesTemporadaBaja = mesesTemporadaBaja;
    }

    @Override
    public BigDecimal calcularDescuento(Reserva reserva) {
        if (reserva == null || reserva.getFechaInicio() == null) {
            return BigDecimal.ZERO;
        }

        Month mesInicio = reserva.getFechaInicio().getMonth();

        // Si el mes está dentro de los meses de temporada baja configurados
        if (mesesTemporadaBaja != null && mesesTemporadaBaja.contains(mesInicio)) {
            return reserva.getCostoBase().multiply(descuento);
        }

        return BigDecimal.ZERO;
    }

    @Override
    public String getNombre() {
        return "Promoción Temporada Baja";
    }
}
