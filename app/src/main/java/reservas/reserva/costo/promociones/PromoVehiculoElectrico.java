package reservas.reserva.costo.promociones;
import java.math.BigDecimal;

import reservas.flota.Vehiculo;
import reservas.reserva.Reserva; 

public class PromoVehiculoElectrico implements Promocion {

    private final BigDecimal porcentajeDescuento; 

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
            return BigDecimal.ZERO; 
        }

        Vehiculo vehiculo = reserva.getVehiculo();

        if (vehiculo.esElectrico()) {
            BigDecimal costoBase = reserva.getCostoBase();
            if (costoBase == null) {
                return BigDecimal.ZERO; 
            }
            return costoBase.multiply(this.porcentajeDescuento);
        } else {
            return BigDecimal.ZERO;
        }
    }
}
