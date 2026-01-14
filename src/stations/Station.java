package stations;

import java.util.ArrayList;

import helpers.Observable;
import helpers.Observer;
import exceptions.ImpossibleStationException;
import exceptions.VehicleNotInStationException;
import exceptions.WrongObservableTypeException;
import exceptions.WrongObserverTypeException;
import vehicles.Vehicle;
import users.User;
import controlcenters.ControlCenter;

/**
 * Represents a station where vehicles are parked and managed.
 * A station interacts with users and notifies the control center when its state changes
 * @author Noa Coinon
 * @version 1.0.0
 */
public class Station implements Observer, Observable {
    
    /**
     * The total number of stations in service
     */
    private static int nbStations = 0;
    
    /**
     * The id of this Station
     */
    private int id;

    /**
     * The capacity in vehicles of this Station
     */
    private int capacity;

    /**
     * The number of vehicles parked in this Station
     */
    private int nbUsedSlots;

    /**
     * An array with all the vehicles parked in this Station inside
     */
    private ArrayList<Vehicle> slots;

    /**
    * Number of consecutive rounds where exactly one vehicle is present
    */
    private int aloneRounds = 0;


    /**
     * The ControlCenter managing this Station
     */
    private ControlCenter controlCenter;

    /**
     * Constructor of a station
     * @param capacity number of vehicle that you can park in the station
     */
    public Station(int capacity) throws ImpossibleStationException {
        if (capacity < 10 || capacity > 20) {
            throw new ImpossibleStationException();
        }
        this.id = nbStations;
        this.capacity = capacity;
        this.slots = new ArrayList<Vehicle>();
        nbUsedSlots= 0;
        nbStations ++;
    }

    /**
     * Get the id of this Station
     * @return the id of this Station
     */
    public int getId(){
        return id;
    }

    /**
     * @return the capacity of this Station
     */
    public int getCapacity(){
        return this.capacity;
    }

    /**
     * @return the number of vehicles parked in this Station
     */
    public int getNbUsedSlots(){
        return this.slots.size();
    }

    /**
     * @return a list of all vehicles parked in this Station
     */
    public ArrayList<Vehicle> getSlots(){
        return slots;
    }

    /**
     * Set the ControlCenter managing this Station
     * @param controlCenter the ControlCenter managing this Station
     */
    public void setControlCenter(ControlCenter controlCenter) {
        this.controlCenter = controlCenter;
    }

    /**
     * Add a vehicle to this Station
     * @param vehicle the vehicle to add
     */
    public void addVehicle(Vehicle vehicle){
        slots.add(vehicle);
        nbUsedSlots ++;
        if (controlCenter != null) {
            try {
                notify((Observer) controlCenter);
            } catch (Exception e) {
                System.err.println("Notification error on addVehicle: " + e.getMessage());
            }
        }
    }

    /**
     * Remove a vehicle from this Station
     * @param vehicle the vehicle to remove
     * @throws VehicleNotInStationException if the vehicle is not in this Station
     */
    public void removeVehicle(Vehicle vehicle) throws VehicleNotInStationException{
        if(!slots.remove(vehicle)){
            throw new VehicleNotInStationException();
        }
        nbUsedSlots --;
        if (controlCenter != null) {
            try {
                notify((Observer) controlCenter);
            } catch (Exception e) {
                System.err.println("Notification error on removeVehicle: " + e.getMessage());
            }
        }
    }

    /**
     * Handle a rental request from a user
     * @param user the user who wants to rent a vehicle
     * @param vehicle the vehicle the user wants to rent
     */
    private void handleRentalRequest(User user, Vehicle vehicle){
        try{
            vehicle.rentTo(user, this);
        }catch (Exception e){
            System.err.println(e.getMessage());
        }
        
    }

    /**
     * Handle a deposit request from a user
     * @param user the user who wants to deposit a vehicle
     */
    private void handleDepositRequest(User user){
        try{
            user.getCurrentVehicle().depositTo(user, this);
        }catch(Exception e){
            System.err.println(e.getMessage());
        }
        
    }

    /**
     * Update method called when an Observable notifies this Station
     * @param observable the Observable that notifies this Station
     * @throws WrongObservableTypeException if the Observable is not a User
     */
    public void update(Observable observable)throws WrongObservableTypeException{
        if (observable instanceof User){
            User user = (User) observable;
            if (user.getCurrentVehicle() == null){
                handleRentalRequest(user, user.getWantedVehicle());
            } else {
                handleDepositRequest(user);
            }
            
        } else {
            throw new WrongObservableTypeException();
        }
    }

    /**
     * Notify an Observer that this Station has been updated
     * @param observer the Observer to notify
     * @throws WrongObserverTypeException if the Observer is not a ControlCenter
     */
    public void notify(Observer observer) throws WrongObserverTypeException{
        if(observer instanceof ControlCenter){
            try{
            observer.update(this);
            }catch(Exception e){
                System.err.println(e.getMessage());
            }
        } else {
            throw new WrongObserverTypeException();
        }
    }

    /**
    * Checks whether a vehicle should be stolen.
    * A vehicle is stolen if it remains alone in the station
    * for two consecutive simulation rounds.
    */
    public void checkTheftAfterRound() {
        if (this.slots.size() == 1) {
            aloneRounds++;
            if (aloneRounds >= 2) {
                try {
                    Vehicle v = this.slots.get(0);
                    if (!(v.getState() instanceof vehicles.vehiclestates.StolenState)) {
                        v.getStolen(this);
                    }

                } catch (Exception e) {
                    System.err.println(e.getMessage());
                }
            }
        } else {
            aloneRounds = 0;
        }
    }


}