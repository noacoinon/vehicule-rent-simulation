package test.vehicles.bikeequipments;
import vehicles.bikeequipments.Bike;
import vehicles.bikeequipments.BikeDecorator;
import vehicles.ClassicBike;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public abstract class BikeDecoratorTest {

    protected BikeDecorator decoratedVehicle;
    protected Bike vehicle;

    public abstract BikeDecorator createDeco(Bike vehicle);

    @BeforeEach
    public void init(){
        this.vehicle = new ClassicBike();
        this.decoratedVehicle = createDeco(this.vehicle);
    }

    @Test
    public void getPriceWorksProperly() {
        assertEquals(this.decoratedVehicle.getPrice(), this.vehicle.getPrice() + this.decoratedVehicle.getDecoratorPrice());
    }

    @Test
    public void getDescriptionWorksProperly() {
        assertEquals(this.decoratedVehicle.getDescription(), this.vehicle.getDescription() + ", " + this.decoratedVehicle.getDecoratorDescription());
    }
    
}
