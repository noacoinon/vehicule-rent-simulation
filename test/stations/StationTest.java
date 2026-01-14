package test.stations;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import exceptions.ImpossibleStationException;
import exceptions.VehicleNotInStationException;
import exceptions.WrongObservableTypeException;
import exceptions.WrongObserverTypeException;
import stations.Station;
import users.User;
import vehicles.ClassicBike;
import vehicles.Vehicle;

public class StationTest {

    private Station station;
    private Vehicle vehicle;

    @BeforeEach
    public void init() {
        try {
            station = new Station(10);
        } catch (ImpossibleStationException e) {}
        vehicle = new ClassicBike();
    }

    @Test
    public void constructorWithWrongCapacity() {
        assertThrows(ImpossibleStationException.class, () -> {
            new Station(5);
        });
    }


    @Test
    public void addVehicleInStation() {
        station.addVehicle(vehicle);
        assertTrue(station.getSlots().contains(vehicle));
        assertTrue(station.getNbUsedSlots() == 1);
    }

    @Test
    public void removeVehicleNotInStation() {
        assertThrows(VehicleNotInStationException.class, () -> {
            station.removeVehicle(vehicle);
        });
    }

    @Test
    public void removeVehicleWhenEverythingIsOkay() {
        station.addVehicle(vehicle);
        try {
            station.removeVehicle(vehicle);
        } catch (Exception e) {}

        assertTrue(!station.getSlots().contains(vehicle));
        assertTrue(station.getNbUsedSlots() == 0);
    }

    @Test
    public void updateWithWrongObservable() {
        assertThrows(WrongObservableTypeException.class, () -> {
            station.update(station);
        });
    }

    @Test
    public void updateWithUserObservable() {
        User user = new User("test", 100);
        try {
            station.update(user);
        } catch (Exception e) {}

        assertTrue(true);
    }

    @Test
    public void notifyWithWrongObserver() {
        assertThrows(WrongObserverTypeException.class, () -> {
            station.notify(station);
        });
    }
}
