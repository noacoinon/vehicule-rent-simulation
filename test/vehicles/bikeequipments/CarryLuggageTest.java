package test.vehicles.bikeequipments;
import vehicles.bikeequipments.Bike;
import vehicles.bikeequipments.BikeDecorator;
import vehicles.bikeequipments.CarryLuggage;

public class CarryLuggageTest extends BikeDecoratorTest {
    
    @Override
    public BikeDecorator createDeco(Bike vehicle){
        return new CarryLuggage(vehicle);
    }

}