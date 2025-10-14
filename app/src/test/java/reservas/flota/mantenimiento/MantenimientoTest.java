package reservas.flota.mantenimiento;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

import reservas.flota.Auto; 
import reservas.flota.Vehiculo;
import reservas.flota.motor.Motor; 
import reservas.flota.motor.MotorCombustion; 

public class MantenimientoTest {

    @Test
    public void testAgregarService() {
        // 1. Crear objetos
        Mantenimiento mantenimiento = new Mantenimiento();
        Motor motor = new MotorCombustion();
        Vehiculo vehiculo = new Auto("ABC123", "Toyota", "Corolla", 5, motor);
        Service service = new Service(vehiculo, "2025-10-01", "Cambio de aceite");

        // 2. Ejecutar método
        mantenimiento.agregarService(service);

        // 3. Guardar resultado y assert
        List<Service> servicios = mantenimiento.getServicios();
        assertEquals("Debería haber 1 servicio registrado", 1, servicios.size());
        assertEquals("El servicio registrado debería coincidir con el agregado", service, servicios.get(0));
    }

    @Test
    public void testGetServiciosPorVehiculo() {
        // 1. Crear objetos
        Mantenimiento mantenimiento = new Mantenimiento();

        Motor motor = new MotorCombustion();
        Vehiculo v1 = new Auto("ABC123", "Toyota", "Corolla", 5, motor);
        Vehiculo v2 = new Auto("DEF456", "Ford", "Fiesta", 3, motor);

        Service s1 = new Service(v1, "2025-10-01", "Cambio de aceite");
        Service s2 = new Service(v2, "2025-10-02", "Revisión frenos");
        Service s3 = new Service(v1, "2025-10-03", "Alineación");

        // 2. Ejecutar métodos
        mantenimiento.agregarService(s1);
        mantenimiento.agregarService(s2);
        mantenimiento.agregarService(s3);

        // 3. Guardar resultado y assert
        List<Service> serviciosV1 = mantenimiento.getServiciosPorVehiculo(v1);
        assertEquals("Vehículo v1 debería tener 2 servicios", 2, serviciosV1.size());
        assertTrue("Debe contener s1", serviciosV1.contains(s1));
        assertTrue("Debe contener s3", serviciosV1.contains(s3));

        List<Service> serviciosV2 = mantenimiento.getServiciosPorVehiculo(v2);
        assertEquals("Vehículo v2 debería tener 1 servicio", 1, serviciosV2.size());
        assertTrue("Debe contener s2", serviciosV2.contains(s2));
    }
}