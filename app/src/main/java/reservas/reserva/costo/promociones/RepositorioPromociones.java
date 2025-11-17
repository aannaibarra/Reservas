package reservas.reserva.costo.promociones;

import java.util.ArrayList;
import java.util.List;

import reservas.reserva.costo.ParametrosSistema;

public class RepositorioPromociones {

    private ParametrosSistema parametros;

    public RepositorioPromociones(ParametrosSistema parametros) {
        this.parametros = parametros;
    }

    public List<Promocion> getPromociones() {
        List<Promocion> promociones = new ArrayList<>();

        promociones.add(new PromoVehiculoElectrico(parametros.getDescuentoVehiculoElectrico()));
        promociones.add(new PromoClienteEmpresarial(parametros.getDescuentoClienteEmpresarial()));
        promociones.add(new PromoTemporadaBaja(parametros.getDescuentoTemporadaBaja(), parametros.getMesesTemporadaBaja()));

        return promociones;
    }
}
