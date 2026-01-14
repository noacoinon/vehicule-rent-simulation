package test.stations;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import stations.Station;
import vehicles.ClassicBike;
import vehicles.Vehicle;
import vehicles.vehiclestates.StolenState;
import exceptions.ImpossibleStationException;

public class StationTheftTest {

    @Test
    public void vehicleIsNotStolenAfterOneRoundAlone() throws ImpossibleStationException {
        Station station = new Station(10);
        Vehicle bike = new ClassicBike();

        station.addVehicle(bike);

        // First round
        station.checkTheftAfterRound();

        assertFalse(
            bike.getState() instanceof StolenState,
            "Vehicle should not be stolen after only one round alone"
        );
    }

    @Test
    public void vehicleIsStolenAfterTwoConsecutiveRoundsAlone() throws ImpossibleStationException {
        Station station = new Station(10);
        Vehicle bike = new ClassicBike();

        station.addVehicle(bike);

        // First round alone
        station.checkTheftAfterRound();
        assertFalse(bike.getState() instanceof StolenState);

        // Second consecutive round alone
        station.checkTheftAfterRound();

        assertTrue(
            bike.getState() instanceof StolenState,
            "Vehicle alone for two consecutive rounds must be stolen"
        );
    }
}

