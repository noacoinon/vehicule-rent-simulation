package test.vehicles;

import vehicles.ClassicBike;
import vehicles.Vehicle;

public class ClassicBikeTest extends VehicleTest {

    @Override
    public Vehicle createVehicle() {
        return new ClassicBike();
    }
}
