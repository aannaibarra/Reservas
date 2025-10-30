package reservas.reserva.costo.promociones;
import java.math.BigDecimal;

import reservas.flota.Vehiculo;
import reservas.reserva.Reserva; 

public class PromoVehiculoElectrico implements Promocion {

    private final BigDecimal porcentajeDescuento; 

    // Constructor para definir el descuento (ej: 10% -> new BigDecimal("0.10"))
    public PromoVehiculoElectrico(BigDecimal porcentaje) {
        this.porcentajeDescuento = porcentaje;
    }

    @Override
    public String getNombre() {
        return "Descuento por Vehículo Eléctrico";
    }

    @Override
    public BigDecimal calcularDescuento(Reserva reserva) {
        if (reserva == null || reserva.getVehiculo() == null) {
            return BigDecimal.ZERO; // Seguridad por si acaso
        }

        Vehiculo vehiculo = reserva.getVehiculo();

        if (vehiculo.esElectrico()) {
            // Calcular descuento como porcentaje del costo base
            BigDecimal costoBase = reserva.getCostoBase();
            if (costoBase == null) {
                return BigDecimal.ZERO; // Si no hay costo base, no hay descuento
            }
            return costoBase.multiply(this.porcentajeDescuento);
            // Si fuera un monto fijo, simplemente devuelve ese monto.
        } else {
            // Si no es eléctrico, no aplica descuento
            return BigDecimal.ZERO;
        }
    }
}
