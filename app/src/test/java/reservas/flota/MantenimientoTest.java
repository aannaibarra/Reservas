package reservas.flota;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class MantenimientoTest {

    @Test
    public void testAgregarService() {
        // 1. Crear objetos
        Mantenimiento mantenimiento = new Mantenimiento();
        Vehiculo vehiculo = new Vehiculo("ABC123", "Toyota", "Corolla");
        Service service = new Service(vehiculo, "2025-10-01", "Cambio de aceite");

        // 2. Ejecutar método
        mantenimiento.agregarService(service);

        // 3. Guardar resultado y assert
        List<Service> servicios = mantenimiento.getServicios();
        assertEquals(1, servicios.size(), "Debería haber 1 servicio registrado");
        assertEquals(service, servicios.get(0), "El servicio registrado debería coincidir con el agregado");
    }

    @Test
    public void testGetServiciosPorVehiculo() {
        // 1. Crear objetos
        Mantenimiento mantenimiento = new Mantenimiento();
        Vehiculo v1 = new Vehiculo("ABC123", "Toyota", "Corolla");
        Vehiculo v2 = new Vehiculo("DEF456", "Ford", "Fiesta");

        Service s1 = new Service(v1, "2025-10-01", "Cambio de aceite");
        Service s2 = new Service(v2, "2025-10-02", "Revisión frenos");
        Service s3 = new Service(v1, "2025-10-03", "Alineación");

        // 2. Ejecutar métodos
        mantenimiento.agregarService(s1);
        mantenimiento.agregarService(s2);
        mantenimiento.agregarService(s3);

        // 3. Guardar resultado y assert
        List<Service> serviciosV1 = mantenimiento.getServiciosPorVehiculo(v1);
        assertEquals(2, serviciosV1.size(), "Vehículo v1 debería tener 2 servicios");
        assertTrue(serviciosV1.contains(s1), "Debe contener s1");
        assertTrue(serviciosV1.contains(s3), "Debe contener s3");

        List<Service> serviciosV2 = mantenimiento.getServiciosPorVehiculo(v2);
        assertEquals(1, serviciosV2.size(), "Vehículo v2 debería tener 1 servicio");
        assertTrue(serviciosV2.contains(s2), "Debe contener s2");
    }
}
