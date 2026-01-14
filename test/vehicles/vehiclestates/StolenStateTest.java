package test.vehicles.vehiclestates;
import vehicles.*;
import vehicles.vehiclestates.StolenState;
import users.User;
import stations.Station;
import exceptions.*;

import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class StolenStateTest {

    private StolenState stolenState;
    private Vehicle vehicle;
    private Station station;
    private User user;

    @BeforeEach
    public void init() {
        this.vehicle = new ClassicBike();
        this.stolenState = new StolenState();
        this.vehicle.setState(this.stolenState);
        this.user = new User("timoleon", 100.0f);
        try { this.station = new Station(10); } catch (Exception e) {}
    }

    @Test
    public void rentToUserWorksProperlyWhenVehicleIsStolen() {
        assertThrows(VehicleCannotBeRentedException.class, () -> {this.vehicle.rentTo(this.user, this.station);});
    }

    @Test
    public void depositToStationWorksProperlyWhenVehicleAlreadyInStation() {
        assertThrows(VehicleIsNotRentedException.class, () -> {this.vehicle.depositTo(this.user, this.station);});
    }

    @Test
    public void getStolenWorksProperlyWhenVehicleInStation() {
        assertThrows(VehicleAlreadyStolenException.class, () -> {this.vehicle.getStolen(this.station);});
    }

    @Test
    public void breaksWorksProperlyWhenVehicleInStation() {
        assertThrows(VehicleCannotBreakNowException.class, () -> {this.vehicle.breaks();});
    }
}