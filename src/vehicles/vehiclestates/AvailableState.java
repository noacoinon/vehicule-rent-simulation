package vehicles.vehiclestates;
import exceptions.VehicleAlreadyInStationException;
import exceptions.VehicleNotBrokenException;
import exceptions.VehicleNotInStationException;
import stations.Station;
import users.User;
import vehicles.*;

public class AvailableState implements VehicleState {

    /** 
     * The vehicle linked to this state
     */
    private final Vehicle vehicle;

    /**
     * Constructor of AvailableState
     * @param vehicle the vehicle linked to this state
     */
    public AvailableState(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Rent the vehicle to a user
     * @param user the user who rents the vehicle
     * @param station the station where the vehicle is stored
     */
    @Override
    public void rentTo(User user, Station station) {
        user.setCurrentVehicle(this.vehicle);
        try { station.removeVehicle(this.vehicle); }
        catch (VehicleNotInStationException e) { /* silently ignore */ }
        this.vehicle.setState(new RentedState(this.vehicle));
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
        this.vehicle.setState((VehicleState) new StolenState());
        System.out.println("  🚨 STOLEN: " + this.vehicle.getDescription() + " (station " + station.getId() + ")");
    }

    /**
     * Break the vehicle
     */
    @Override
    public void breaks() {
        this.vehicle.setState(new BrokenState(this.vehicle));
    }
    
    /**
     * Repair the vehicle
     */
    @Override
    public void repair() throws VehicleNotBrokenException {
        throw new VehicleNotBrokenException();
    }
}