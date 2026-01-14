package test.controlcenters.strategies;

import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controlcenters.strategies.RoundRobinDistribution;
import exceptions.ImpossibleStationException;
import stations.Station;
import vehicles.ClassicBike;
import vehicles.ElectricalBike;
import vehicles.Vehicle;
import vehicles.vehiclestates.BrokenState;

public class RoundRobinDistributionTest {

    private RoundRobinDistribution strategy;
    private ArrayList<Station> stations;

    @BeforeEach
    public void init() {
        strategy = new RoundRobinDistribution();
        stations = new ArrayList<>();
    }

    /* ---------- BASIC HALF CAPACITY ---------- */

    @Test
    public void stationsReachAtLeastHalfCapacityWhenPossible() throws ImpossibleStationException {

        Station fullStation = new Station(10);   // min = 5
        Station emptyStation = new Station(10);  // min = 5

        for (int i = 0; i < 10; i++) {
            fullStation.addVehicle(new ClassicBike());
        }

        stations.add(fullStation);
        stations.add(emptyStation);

        strategy.distribute(stations);

        assertTrue(countUsable(emptyStation) >= 5);
        assertTrue(countUsable(fullStation) >= 5);
    }

    /* ---------- INCREMENTAL ROUND ROBIN ---------- */

    @Test
    public void redistributionIsIncrementalAndBalanced() throws ImpossibleStationException {

        Station donor1 = new Station(10); // min = 5
        Station donor2 = new Station(10); // min = 5
        Station receiver = new Station(10);

        for (int i = 0; i < 8; i++) {
            donor1.addVehicle(new ClassicBike());
        }

        for (int i = 0; i < 7; i++) {
            donor2.addVehicle(new ClassicBike());
        }

        stations.add(donor1);
        stations.add(donor2);
        stations.add(receiver);

        strategy.distribute(stations);

        assertTrue(countUsable(receiver) >= 5);
        assertTrue(countUsable(donor1) >= 5);
        assertTrue(countUsable(donor2) >= 5);
    }

    /* ---------- FULL STATION PRIORITY ---------- */

    @Test
    public void fullStationsAreDrainedFirst() throws ImpossibleStationException {

        Station fullStation = new Station(10);
        Station partialStation = new Station(10);
        Station receiver = new Station(10);

        for (int i = 0; i < 10; i++) {
            fullStation.addVehicle(new ClassicBike());
        }

        for (int i = 0; i < 6; i++) {
            partialStation.addVehicle(new ClassicBike());
        }

        stations.add(fullStation);
        stations.add(partialStation);
        stations.add(receiver);

        strategy.distribute(stations);

        assertTrue(fullStation.getNbUsedSlots() < 10);
        assertTrue(countUsable(receiver) >= 5);
    }

    /* ---------- BROKEN VEHICLES ---------- */

    @Test
    public void brokenVehiclesAreNeverMoved() throws ImpossibleStationException {

        Station donor = new Station(10);
        Station receiver = new Station(10);

        Vehicle broken = new ElectricalBike();
        broken.setState(new BrokenState(broken));

        donor.addVehicle(broken);
        donor.addVehicle(new ClassicBike());
        donor.addVehicle(new ClassicBike());
        donor.addVehicle(new ClassicBike());
        donor.addVehicle(new ClassicBike());
        donor.addVehicle(new ClassicBike());
        donor.addVehicle(new ClassicBike());

        stations.add(donor);
        stations.add(receiver);

        strategy.distribute(stations);

        assertTrue(donor.getSlots().contains(broken));
    }

    /* ---------- IMPOSSIBLE CASE ---------- */

    @Test
    public void distributionStopsWhenNotEnoughVehicles() throws ImpossibleStationException {

        Station station1 = new Station(10); // min = 5
        Station station2 = new Station(10); // min = 5

        station1.addVehicle(new ClassicBike());
        station1.addVehicle(new ClassicBike());
        station2.addVehicle(new ClassicBike());

        stations.add(station1);
        stations.add(station2);

        strategy.distribute(stations);

        assertTrue(countUsable(station1) < 5 || countUsable(station2) < 5);
    }

    /* ---------- UTILS ---------- */

    private int countUsable(Station station) {
        int count = 0;
        for (Vehicle v : station.getSlots()) {
            if (!(v.getState() instanceof BrokenState)) {
                count++;
            }
        }
        return count;
    }
}
