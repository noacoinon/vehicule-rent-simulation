package vehicles.vehiclestates;
import controlcenters.ControlCenter;
import exceptions.VehicleAlreadyRentedException;
import exceptions.VehicleCannotBeStolenException;
import exceptions.VehicleCannotBreakNowException;
import exceptions.VehicleNotBrokenException;
import stations.Station;
import users.User;
import vehicles.*;

public class RentedState implements VehicleState {

    private final Vehicle vehicle;

    /**
     * Constructor of RentedState
     * @param vehicle the vehicle linked to this state
     */
    public RentedState(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    /**
     * Rent the vehicle to a user
     * @param user the user who rents the vehicle
     */
    @Override
    public void rentTo(User user, Station station) throws VehicleAlreadyRentedException {
        throw new VehicleAlreadyRentedException();
    }

    /**
     * Deposit the vehicle to a station
     * @param user the user who deposits the vehicle
     * @param station the station where the vehicle is deposited
     */
    @Override
    public void depositTo(User user, Station station) {
        user.setCurrentVehicle(null);
        boolean broke = Math.random() < 0.3;
        if (broke) {
            this.vehicle.setState(new BrokenState(this.vehicle));
            this.vehicle.setDepositCount(0);
            System.out.println("  🔧 " + user.getName() + " deposited " + this.vehicle.getDescription() + " → station " + station.getId() + " [BROKEN]");
        } else {
            this.vehicle.setDepositCount(this.vehicle.getDepositCount() + 1);
            this.vehicle.setState(new AvailableState(this.vehicle));
            System.out.println("  ✓ " + user.getName() + " deposited " + this.vehicle.getDescription() + " → station " + station.getId());
        }

        station.addVehicle(this.vehicle); // add after state update so station sees Broken/Available

        try {
            ControlCenter.getInstance().update(station); // immediate dispatch of mecanics
        } catch (Exception e) {
            // ignore to keep simulation flowing
        }
    }

    /**
     * Steal the vehicle from a station
     * @param station the station where the vehicle is stored
     */
    @Override
    public void getStolen(Station station) throws VehicleCannotBeStolenException {
        throw new VehicleCannotBeStolenException();
    }

    /**
     * Break the vehicle
     */
    @Override
    public void breaks() throws VehicleCannotBreakNowException {
        throw new VehicleCannotBreakNowException();
    }

    /**
     * Repair the vehicle
     */
    @Override
    public void repair() throws VehicleNotBrokenException {
        throw new VehicleNotBrokenException();
    }
    
}