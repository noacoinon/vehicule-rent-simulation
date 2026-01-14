package users;
import java.util.ArrayList;

import exceptions.NoVehicleRentedException;
import exceptions.NotEnoughMoneyException;
import exceptions.NotInListException;
import exceptions.RentAlreadyAVehicleException;
import exceptions.TooManyVehicleInStationException;
import exceptions.VehicleNotInStationException;
import exceptions.WrongObserverTypeException;
import stations.Station;
import helpers.Observer;
import helpers.Observable;
import vehicles.*;

/***
 * Class that represent a user of a vehicle rental services
 * @author Noa Coinon
 * @version 1.0.0
 */
public class User implements Observable{
    
    /** The name of this User */
    private String name;
    /** The amount of money owned by this User */
    private float balance;
    /** The Current Vehicle rented by this User, null if none */
    private Vehicle currentVehicle;

    private Vehicle wantedVehicle;

    private ArrayList<Observer> stations;

    /** 
     * Creates a new User based on its name and money balance 
     */
    public User(String name, float balance) {
        this.name = name;
        this.balance = balance;
        this.currentVehicle = null;
        this.wantedVehicle = null;
        this.stations = new ArrayList<Observer>();
    }

    /**
     * @return this User's name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return this User's balance
     */
    public float getBalance() {
        return this.balance;
    }

    /**
     * @param balance the amount of money we want this User to have
     * Sets the balance of this User
     */
    public void setBalance(float newBalance) {
        this.balance = newBalance;
    }

    /**
     * @return this User's current Vehicle
     */
    public Vehicle getCurrentVehicle(){
        return this.currentVehicle;
    }

    /**
     * @param v the Vehicle we want this User to have as current Vehicle
     * Sets the current Vehicle of this User
     */
    public void setCurrentVehicle(Vehicle v) {
        this.currentVehicle = v;
    }

    /**
     * @return this User's wanted Vehicle
     */
    public Vehicle getWantedVehicle(){
        return this.wantedVehicle;
    }

    /**
     * Sends a rental request to a Station
     * @param station the Station to which we want to send the rental request
     * @param vehicle the Vehicle we want to rent
     * @throws RentAlreadyAVehicleException if this User already has a rented Vehicle
     * @throws NotEnoughMoneyException if this User does not have enough money to rent the Vehicle
     * @throws VehicleNotInStationException if the Vehicle is not in the Station
     */
    public void sendRentalRequest(Station station, Vehicle vehicle) throws RentAlreadyAVehicleException, NotEnoughMoneyException, VehicleNotInStationException{
        if(this.currentVehicle != null){
            throw new RentAlreadyAVehicleException();
        }
        if(vehicle.getPrice() > this.balance){
            throw new NotEnoughMoneyException();
        }
        if(!station.getSlots().contains(vehicle)){
            throw new VehicleNotInStationException();
        }
        this.wantedVehicle = vehicle;
        try{
            this.notify(station);
            this.setBalance(balance - vehicle.getPrice());
        } catch(Exception e){
            System.err.println(e.getMessage());
        }
        

    }

    /**
     * Sends a deposit request to a Station
     * @param station the Station to which we want to send the deposit request
     * @throws TooManyVehicleInStationException if the Station is full
     * @throws NoVehicleRentedException if this User has no rented Vehicle
     */
    public void sendDepositRequest(Station station) throws TooManyVehicleInStationException, NoVehicleRentedException{
        if(station.getNbUsedSlots() == station.getCapacity()){
            throw new TooManyVehicleInStationException();
        }
        if(this.currentVehicle == null){
            throw new NoVehicleRentedException();
        }
        try{
            this.notify(station);
        }catch(Exception e){
            System.err.println(e.getMessage());
        }

    }

    /**
     * Adds an Observer to this User
     * @param observer the Observer to add
     * @throws WrongObserverTypeException if the Observer is not a Station
     */
    public void addObserver(Observer observer) throws WrongObserverTypeException{
        if(observer instanceof Station){
            stations.add(observer);
        } else {
            throw new WrongObserverTypeException();
        }
    }

    /**
     * Removes an Observer from this User
     * @param observer the Observer to remove
     * @throws WrongObserverTypeException if the Observer is not a Station
     * @throws NotInListException if the Observer is not in the list
     */
    public void removeObserver(Observer observer) throws WrongObserverTypeException, NotInListException{
        if(observer instanceof Station){
            if(!stations.remove(observer)){
                throw new NotInListException();
            }
        } else {
            throw new WrongObserverTypeException();
        }
    }

    /**
     * Notify an Observer that this User has been updated
     * @param observer the Observer to notify
     * @throws WrongObserverTypeException if the Observer is not a Station
     */
    public void notify(Observer observer) throws WrongObserverTypeException{
        if(observer instanceof Station){
            try{
                observer.update(this);
            } catch(Exception e){
                System.err.println(e.getMessage());
            }
        } else {
            throw new WrongObserverTypeException();
        }
    }

}
