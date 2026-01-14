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

public class RentedStateTest {

    private RentedState rentedState;
    private Vehicle vehicle;
    private User user;
    private Station station;

    @BeforeEach
    public void init() {
        this.vehicle = new ClassicBike();
        this.rentedState = new RentedState(this.vehicle);
        this.vehicle.setState(this.rentedState);
        try { this.station = new Station(10); } catch (Exception e) {}
        this.station.addVehicle(this.vehicle);
        this.user = new User("John Doe", 100.0f);
        try { this.rentedState.rentTo(this.user, this.station); } catch (Exception e) {}
    }

    @Test
    public void rentToUserWorksProperlyWhenAlreadyRented() {
        assertThrows(VehicleAlreadyRentedException.class, () -> {this.vehicle.rentTo(this.user, this.station);});
    }

    @Test
    public void depositToStationWorksProperlyWhenVehicleIsRentedAndStationHasEmptySpot() {
        try { this.vehicle.depositTo(this.user, this.station); } catch (Exception e) {}
        assertTrue(this.station.getSlots().contains(this.vehicle));
        assertTrue(this.user.getCurrentVehicle() == null);
        assertTrue(this.vehicle.getState() instanceof vehicles.vehiclestates.AvailableState || this.vehicle.getState() instanceof vehicles.vehiclestates.BrokenState);
    }

    @Test
    public void getStolenWorksProperlyWhenVehicleIsRented() {
        assertThrows(VehicleCannotBeStolenException.class, () -> {this.vehicle.getStolen(this.station);});
    }

    @Test
    public void breaksWorksProperlyWhenVehicleIsRented() {
        assertThrows(VehicleCannotBreakNowException.class, () -> {this.vehicle.breaks();});
    }
}