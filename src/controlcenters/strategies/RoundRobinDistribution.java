package controlcenters.strategies;

import exceptions.VehicleNotInStationException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import stations.Station;
import vehicles.Vehicle;
import vehicles.vehiclestates.BrokenState;

/***
 * Class that implement a type of distribution strategy based on the round robin algorithm for the control center that 
 * @author Noa Coinon
 * @version 1.0.0
 */
public class RoundRobinDistribution implements DistributionStrategy {

    /***
     * Methode that is used to count how many vehicle we can move from a specified station
     * @param station a station where we can move vehicle from
     * @return the number of vehicle we can move
     * @since 1.0.0
     */
    private int countUsableVehicles(Station station) {
        int count = 0;
        for (Vehicle v : station.getSlots()) {
            if (v != null && !(v.getState() instanceof BrokenState)) {
                count++;
            }
        }
        return count;
    }

    /***
     * A Methode that give us a vehicle that can be move from the station
     * @param station the station where we take the vehicle from
     * @return the vehicle to move
     * @since 1.0.0
     */
    private Vehicle getTransferableVehicle(Station station) {
        for (Vehicle v : station.getSlots()) {
            if (v != null && !(v.getState() instanceof BrokenState)) {
                return v;
            }
        }
        return null;
    }

    /***
     * A Methode that used the round robin to redistribute the vehciles between the stations. It try to set all stations to half their capacity.
     * @param stations the list of all the stations
     * @since 1.0.0
     */
    @Override
    public void distribute(ArrayList<Station> stations) {

        Queue<Station> receivers = new LinkedList<>();
        Queue<Station> fullDonors = new LinkedList<>();
        Queue<Station> partialDonors = new LinkedList<>();

        for (Station station : stations) {
            int usable = countUsableVehicles(station);
            int minRequired = station.getCapacity() / 2;

            if (usable < minRequired) {
                receivers.add(station);
            } else if (usable > minRequired) {
                if (station.getNbUsedSlots() == station.getCapacity()) {
                    fullDonors.add(station);
                } else {
                    partialDonors.add(station);
                }
            }
        }

        while (!receivers.isEmpty() &&
            (!fullDonors.isEmpty() || !partialDonors.isEmpty())) {

            Station receiver = receivers.poll();

            Station donor = !fullDonors.isEmpty()
                    ? fullDonors.poll()
                    : partialDonors.poll();

            int donorMin = donor.getCapacity() / 2;
            int receiverMin = receiver.getCapacity() / 2;

            if (countUsableVehicles(donor) <= donorMin) {
                continue;
            }

            Vehicle vehicle = getTransferableVehicle(donor);
            if (vehicle == null) {
                continue;
            }

            try {
                donor.removeVehicle(vehicle);
                receiver.addVehicle(vehicle);
            } catch (VehicleNotInStationException e) {
                continue;
            }

            if (countUsableVehicles(receiver) < receiverMin) {
                receivers.add(receiver);
            }

            if (countUsableVehicles(donor) > donorMin) {
                if (donor.getNbUsedSlots() == donor.getCapacity()) {
                    fullDonors.add(donor);
                } else {
                    partialDonors.add(donor);
                }
            }
        }
    }
}
