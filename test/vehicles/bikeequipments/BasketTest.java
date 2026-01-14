package test.vehicles.bikeequipments;
import vehicles.bikeequipments.Basket;
import vehicles.bikeequipments.BikeDecorator;
import vehicles.bikeequipments.Bike;

public class BasketTest extends BikeDecoratorTest {
    
    @Override
    public BikeDecorator createDeco(Bike vehicle){
        return new Basket(vehicle);
    }

}