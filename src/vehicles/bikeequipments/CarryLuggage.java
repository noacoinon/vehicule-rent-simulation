package vehicles.bikeequipments;

import vehicles.DecoratorRegistry;

/**
 * Class of a bikeEquipement called CarryLuggage
 */
public class CarryLuggage extends BikeDecorator {
    
    static {
        DecoratorRegistry.register(Bike.class, v -> new CarryLuggage((Bike) v));
    }

    /**
     * Constructor of the CarryLuggage's class. 
     * @param vehicle the vehicle we want to modify
     */
    public CarryLuggage(Bike vehicle) {
        super(vehicle);
        this.price = 10.0f;
        this.description = "Carry Luggage";
    }

}
