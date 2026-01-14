package test.vehicles.vehiclestates;
import vehicles.vehiclestates.*;
import vehicles.*;
import users.User;
import stations.Station;
import exceptions.*;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BrokenStateTest {

    private BrokenState brokenState;
    private Vehicle vehicle;
    private Station station;
    private User user;

    @BeforeEach
    public void init() {
        this.vehicle = new ClassicBike();
        this.brokenState = new BrokenState(this.vehicle);
        this.vehicle.setState(this.brokenState);
        try { this.station = new Station(10); } catch (Exception e) {}
        this.station.addVehicle(this.vehicle);
        this.user = new User("John Doe", 100.0f);
    }

    @Test
    public void rentToUserWorksProperlyWhenUserCanRent() {
        assertThrows(VehicleCannotBeRentedException.class, () -> {this.vehicle.rentTo(this.user, this.station);});
    }

    @Test
    public void depositToStationWorksProperlyWhenVehicleIsBroken() {
        assertThrows(VehicleAlreadyInStationException.class, () -> {this.vehicle.depositTo(this.user, this.station);});
    }

    @Test
    public void getStolenWorksProperlyWhenVehicleInStation() {
        try { this.vehicle.getStolen(this.station); } catch (Exception e) {}
        assertTrue(this.vehicle.getState() instanceof vehicles.vehiclestates.StolenState);
    }

    @Test
    public void breaksWorksProperlyWhenVehicleAlreadyBroken() {
        assertThrows(VehicleAlreadyBrokenException.class, () -> {this.vehicle.breaks();});
    }
}