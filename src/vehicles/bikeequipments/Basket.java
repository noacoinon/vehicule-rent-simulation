package vehicles.bikeequipments;

import vehicles.DecoratorRegistry;

/**
 * Class of a Basket for a bike
 */
public class Basket extends BikeDecorator {
    
    static {
        DecoratorRegistry.register(Bike.class, v -> new Basket((Bike) v));
    }

    /**
     * Constructor of the Basket's class. 
     * @param vehicle the vehicle we want to modify
     */
    public Basket(Bike vehicle) {
        super(vehicle);
        this.price = 5.0f;
        this.description = "Basket";
    }

}
