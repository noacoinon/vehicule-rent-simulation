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

public class AvailableStateTest {

    private AvailableState availableState;
    private Vehicle vehicle;
    private User user;
    private Station station;

    @BeforeEach
    public void init() {
        this.vehicle = new ClassicBike();
        this.availableState = new AvailableState(this.vehicle);
        this.vehicle.setState(this.availableState);
        try { this.station = new Station(10); } catch (Exception e) {}
        this.station.addVehicle(this.vehicle);
        this.user = new User("John Doe", 100.0f);
    }

    @Test
    public void rentToUserWorksProperlyWhenUserCanRent() {
        try { this.vehicle.rentTo(this.user, this.station); } catch (Exception e) {}
        assertFalse(this.station.getSlots().contains(this.vehicle));
        assertEquals(this.user.getCurrentVehicle(), this.vehicle);
        assertTrue(this.vehicle.getState() instanceof vehicles.vehiclestates.RentedState);
    }

    @Test
    public void depositToStationWorksProperlyWhenVehicleAlreadyInStation() {
        assertThrows(VehicleAlreadyInStationException.class, () -> {this.vehicle.depositTo(this.user, this.station);});
    }

    @Test
    public void getStolenWorksProperlyWhenVehicleInStation() {
        try { this.vehicle.getStolen(this.station); } catch (Exception e) {}
        assertFalse(this.station.getSlots().contains(this.vehicle));
        assertTrue(this.vehicle.getState() instanceof vehicles.vehiclestates.StolenState);
    }

    @Test
    public void breaksWorksProperlyWhenVehicleInStation() {
        try { this.vehicle.breaks(); } catch (Exception e) {}
        assertTrue(this.vehicle.getState() instanceof vehicles.vehiclestates.BrokenState);
    }
}