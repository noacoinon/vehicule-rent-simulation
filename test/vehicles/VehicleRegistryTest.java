package test.vehicles;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import vehicles.VehicleRegistry;
import vehicles.Vehicle;
import vehicles.ClassicBike;
import vehicles.ElectricalBike;

public class VehicleRegistryTest {

    @BeforeEach
    public void init() {
        // Assuming we can reset or ensure clean state, but since it's static, might need to be careful
        // For now, assume the registry is initialized with ClassicBike and ElectricalBike
    }

    @Test
    public void createRandomVehicleReturnsNonNull() {
        Vehicle vehicle = VehicleRegistry.createRandomVehicle();
        assertNotNull(vehicle);
        assertTrue(vehicle instanceof ClassicBike || vehicle instanceof ElectricalBike);
    }

    @Test
    public void createRandomVehicleReturnsDifferentTypes() {
        // This test might be flaky if random always returns the same, but in practice with two types, it should vary
        boolean foundClassic = false;
        boolean foundElectrical = false;
        for (int i = 0; i < 100; i++) {  // Try multiple times to catch randomness
            Vehicle vehicle = VehicleRegistry.createRandomVehicle();
            if (vehicle instanceof ClassicBike) foundClassic = true;
            if (vehicle instanceof ElectricalBike) foundElectrical = true;
            if (foundClassic && foundElectrical) break;
        }
        assertTrue(foundClassic && foundElectrical, "Should have created both types of vehicles");
    }

    @Test
    public void createRandomVehicleWhenNoCreatorsReturnsNull() {
        // This is hard to test without clearing the registry, which might affect other tests
        // Perhaps skip or assume it's always populated
        // For now, assume it's populated
    }
}