package vehicles;
import vehicles.bikeequipments.Bike;
import vehicles.vehiclestates.AvailableState;

public class ClassicBike extends Vehicle implements Bike {

    static {
        VehicleRegistry.register(() -> new ClassicBike());
    }

    /**
     * Constructor of ClassicBike
     */
    public ClassicBike() {
        this.state = new AvailableState(this);
        this.cost = 75.0f;
        this.description = "Classic Bike";
        this.depositCount = 0;
    }

}