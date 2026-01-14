package test.vehicles;

import vehicles.ElectricalBike;
import vehicles.Vehicle;

public class ElectricalBikeTest extends VehicleTest {

    @Override
    public Vehicle createVehicle() {
        return new ElectricalBike();
    }

}
