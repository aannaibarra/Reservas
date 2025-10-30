package reservas.reserva.costo.promociones;

import java.math.BigDecimal;
import java.time.Month;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.reserva.costo.ParametrosSistema;

public class RepositorioPromocionesTest {

    @Test
    public void getPromociones_DeberiaRetornarTresPromocionesConfiguradas() {
        // Configurar parámetros del sistema con valores conocidos
        ParametrosSistema parametros = new ParametrosSistema();
        parametros.setDescuentoVehiculoElectrico(new BigDecimal("0.10"));
        parametros.setDescuentoClienteEmpresarial(new BigDecimal("0.15"));
        parametros.setDescuentoTemporadaBaja(new BigDecimal("0.20"));
        parametros.agregarMesTemporadaBaja(Month.JUNE);
        parametros.agregarMesTemporadaBaja(Month.JULY);

        RepositorioPromociones repo = new RepositorioPromociones(parametros);

        List<Promocion> promos = repo.getPromociones();

        // Debe haber exactamente 3 promociones
        assertEquals("Debe contener 3 promociones activas", 3, promos.size());

        // Verificar tipos de promociones
        boolean tieneElectrico = promos.stream().anyMatch(p -> p instanceof PromoVehiculoElectrico);
        boolean tieneEmpresarial = promos.stream().anyMatch(p -> p instanceof PromoClienteEmpresarial);
        boolean tieneTemporada = promos.stream().anyMatch(p -> p instanceof PromoTemporadaBaja);

        assertTrue("Debe incluir promoción de vehículo eléctrico", tieneElectrico);
        assertTrue("Debe incluir promoción de cliente empresarial", tieneEmpresarial);
        assertTrue("Debe incluir promoción de temporada baja", tieneTemporada);
    }

    @Test
    public void getPromociones_SinParametros_DeberiaDevolverListaNoNula() {
        ParametrosSistema parametros = new ParametrosSistema();
        RepositorioPromociones repo = new RepositorioPromociones(parametros);

        List<Promocion> promos = repo.getPromociones();

        assertNotNull("El repositorio debe devolver una lista, incluso sin parámetros configurados", promos);
        assertEquals("Debe devolver siempre 3 promociones", 3, promos.size());
    }
}
