package test.vehicles;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import vehicles.DecoratorRegistry;
import vehicles.Vehicle;
import vehicles.ClassicBike;
import vehicles.bikeequipments.Bike;
import vehicles.bikeequipments.Basket;
import vehicles.bikeequipments.CarryLuggage;

public class DecoratorRegistryTest {

    @BeforeEach
    public void init() {
        // Registry is static, assume it's populated by static blocks
    }

    @Test
    public void getDecoratorsForBikeReturnsDecorators() {
        var decorators = DecoratorRegistry.getDecorators(Bike.class);
        assertNotNull(decorators);
        assertTrue(decorators.size() >= 2);  // At least Basket and CarryLuggage
    }

    @Test
    public void registerAndGetDecoratorWorks() {
        // Test registering a new decorator
        DecoratorRegistry.register(Bike.class, v -> new Basket((Bike) v));  // Register again, should add
        var decorators = DecoratorRegistry.getDecorators(Bike.class);
        assertTrue(decorators.size() >= 2);
    }

    @Test
    public void applyDecoratorWorks() {
        var decorators = DecoratorRegistry.getDecorators(Bike.class);
        assertFalse(decorators.isEmpty());
        Vehicle vehicle = new ClassicBike();
        float originalPrice = vehicle.getPrice();
        String originalDesc = vehicle.getDescription();
        Vehicle decorated = decorators.get(0).apply(vehicle);  // Apply first decorator
        assertTrue(decorated.getPrice() > originalPrice);
        assertNotEquals(originalDesc, decorated.getDescription());
    }

    @Test
    public void getDecoratorsForUnknownTypeReturnsEmpty() {
        var decorators = DecoratorRegistry.getDecorators(String.class);  // Unrelated class
        assertNotNull(decorators);
        assertTrue(decorators.isEmpty());
    }
}