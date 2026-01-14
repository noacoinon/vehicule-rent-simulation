package vehicles;
import stations.Station;
import users.User;
import vehicles.vehiclestates.*;

public abstract class Vehicle {

    
    /** The actual State of this vehicle */
    protected VehicleState state;
    /** The cost of this Vehicle */
    protected float cost;
    /** The Description of this Vehicle */
    protected String description;
    /** The number of deposit this Vehicle endured since last repair */
    protected int depositCount;
    
    /**
     * @return the total cost of the Vehicle
     */
    public float getPrice() { return this.cost; }

    /**
     * @return a description of this Vehicle
     */
    public String getDescription() { return this.description; }

    /**
     * @return the number of deposit this Vehicle endured since last repair
     */
    public int getDepositCount() { return this.depositCount; }

    /**
     * Sets the deposit count to the given number
     * @param int the deposit count
     */
    public void setDepositCount(int n) { this.depositCount = n; }

    /**
     * Execute the action, and changes the state of this Vehicle
     * @throws Exceptions all the possible exceptions of current state
     */
    public void rentTo(User user, Station station) throws Exception {
        this.state.rentTo(user, station);
    }

    /**
     * Execute the action, and changes the state of this Vehicle
     * @throws Exceptions all the possible exceptions of current state
     */
    public void depositTo(User user, Station station) throws Exception {
        this.state.depositTo(user, station);
    }

    /**
     * Execute the action, and changes the state of this Vehicle
     * @throws Exceptions all the possible exceptions of current state
     */
    public void getStolen(Station station) throws Exception {
        this.state.getStolen(station);
    }

    /**
     * Execute the action, and changes the state of this Vehicle
     * @throws Exceptions all the possible exceptions of current state
     */
    public void breaks() throws Exception {
        this.state.breaks();
    }

    /**
     * Execute the action, and changes the state of this Vehicle
     * @throws Exceptions all the possible exceptions of current state
     */
    public void repair() throws Exception {
        this.state.repair();
    }

    /**
     * Sets the state of this Vehicle to the one given, mainly for tests
     * @param state the state we want to give to the Vehicle
     */
    public void setState(VehicleState state) {
        this.state = state;
    }

    /**
     * @return the state of this vehicle
     */
    public VehicleState getState() {
        return this.state;
    }
}