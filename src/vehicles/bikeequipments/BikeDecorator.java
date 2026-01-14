package vehicles.bikeequipments;

import stations.Station;
import users.User;
import vehicles.Vehicle;
import vehicles.vehiclestates.VehicleState;

/***
 * Class used to add element to decorate a Bike.
 */
public abstract class BikeDecorator extends Vehicle implements Bike {
    
    protected Bike bike;
    protected float price;
    protected String description;

    /**
     * Constructor of BikeDecorator
     * @param vehicle the bike we want to decorate
     */
    public BikeDecorator(Bike vehicle) {
        super(); // Appeler le constructeur par défaut de Vehicle
        this.bike = vehicle;
        // Copier les attributs du véhicule décoré
        this.state = ((Vehicle) vehicle).getState();
        this.cost = ((Vehicle) vehicle).getPrice();
        this.description = vehicle.getDescription();
        this.depositCount = ((Vehicle) vehicle).getDepositCount();
    }

    /**
     * @return the price of the decorated bike
     */
    @Override
    public float getPrice() {
        return bike.getPrice() + this.price;
    }

    /**
     * @return the description of the decorated bike
     */
    @Override
    public String getDescription() {
        return bike.getDescription() + ", " + this.description;
    }

    /**
     * @return the price of the decorator
     */
    public float getDecoratorPrice() {
        return this.price;
    }

    /**
     * @return the description of the decorator
     */
    public String getDecoratorDescription() {
        return this.description;
    }

    /**
     * Delegated methods to the decorated bike
     */
    @Override
    public void rentTo(User user, Station station) throws Exception {
        ((Vehicle) bike).rentTo(user, station);
    }

    /**
     * Delegated methods to the decorated bike
     */
    @Override
    public void depositTo(User user, Station station) throws Exception {
        ((Vehicle) bike).depositTo(user, station);
    }

    /**
     * Delegated methods to the decorated bike
     */
    @Override
    public void getStolen(Station station) throws Exception {
        ((Vehicle) bike).getStolen(station);
    }

    /**
     * Delegated methods to the decorated bike
     */
    @Override
    public void breaks() throws Exception {
        ((Vehicle) bike).breaks();
    }

    /**
     * Delegated methods to the decorated bike
     */
    @Override
    public void repair() throws Exception {
        ((Vehicle) bike).repair();
    }
    
    /**
     * Sets the state of the decorated bike
     */
    @Override
    public void setState(VehicleState state) {
        ((Vehicle) bike).setState(state);
        this.state = state;
    }

    /**
     * @return the state of the decorated bike
     */
    @Override
    public VehicleState getState() {
        return ((Vehicle) bike).getState();
    }

    /**
     * @return the deposit count of the decorated bike
     */
    @Override
    public int getDepositCount() {
        return ((Vehicle) bike).getDepositCount();
    }

    /**
     * Sets the deposit count of the decorated bike
     */
    @Override
    public void setDepositCount(int n) {
        ((Vehicle) bike).setDepositCount(n);
        this.depositCount = n;
    }
}
