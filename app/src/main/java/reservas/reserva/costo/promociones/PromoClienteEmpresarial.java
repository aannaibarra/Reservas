package reservas.reserva.costo.promociones;

import java.math.BigDecimal;

import reservas.cliente.ClienteEmpresarial;
import reservas.reserva.Reserva;

public class PromoClienteEmpresarial implements Promocion {

    private BigDecimal descuento;

    public PromoClienteEmpresarial(BigDecimal descuento) {
        this.descuento = descuento;
    }

    @Override
    public BigDecimal calcularDescuento(Reserva reserva) {
        if (reserva == null || reserva.getCliente() == null) {
            return BigDecimal.ZERO;
        }

        if (reserva.getCliente() instanceof ClienteEmpresarial) {
            return reserva.getCostoBase().multiply(descuento);
        }
        return BigDecimal.ZERO;
    }


    @Override
    public String getNombre() {
        return "Promoción Cliente Empresarial";
    }
}
