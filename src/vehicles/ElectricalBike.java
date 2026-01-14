package vehicles;
import vehicles.bikeequipments.Bike;
import vehicles.vehiclestates.AvailableState;

public class ElectricalBike extends Vehicle implements Bike {

    static {
        VehicleRegistry.register(() -> new ElectricalBike());
    }

    /**
     * Constructor of ElectricalBike
     */
    public ElectricalBike() {
        this.state = new AvailableState(this);
        this.cost = 100.0f;
        this.description = "Electrical Bike";
        this.depositCount = 0;
    }

}