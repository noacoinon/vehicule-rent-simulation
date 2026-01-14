package vehicles.vehiclestates;
import exceptions.VehicleAlreadyBrokenException;
import exceptions.VehicleAlreadyInStationException;
import exceptions.VehicleCannotBeRentedException;
import exceptions.VehicleNotInStationException;
import stations.Station;
import users.User;
import vehicles.*;

public class BrokenState implements VehicleState {

    private final Vehicle vehicle;

    /**
     * Constructor of BrokenState
     * @param vehicle the vehicle linked to this state
     */
    public BrokenState(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Rent the vehicle to a user
     * @param user the user who rents the vehicle
     * @param station the station where the vehicle is stored
     */
    @Override
    public void rentTo(User user, Station station) throws VehicleCannotBeRentedException {
        throw new VehicleCannotBeRentedException();
    }

    /**
     * Deposit the vehicle to a station
     * @param user the user who deposits the vehicle
     * @param station the station where the vehicle is deposited
     */
    @Override
    public void depositTo(User user, Station station) throws VehicleAlreadyInStationException {
        throw new VehicleAlreadyInStationException();
    }

    /**
     * Steal the vehicle from a station
     * @param station the station where the vehicle is stored
     */
    @Override
    public void getStolen(Station station) {
        try { station.removeVehicle(this.vehicle); }
        catch (VehicleNotInStationException e) { /* silently ignore */ }
        this.vehicle.setState(new StolenState());
        System.out.println("  🚨 STOLEN (broken): " + this.vehicle.getDescription() + " (station " + station.getId() + ")");
    }

    /**
     * Break the vehicle
     */
    @Override
    public void breaks() throws VehicleAlreadyBrokenException {
        throw new VehicleAlreadyBrokenException();
    }

    /**
     * Repair the vehicle
     */
    @Override
    public void repair() {
        this.vehicle.setState(new AvailableState(this.vehicle));
    }
}