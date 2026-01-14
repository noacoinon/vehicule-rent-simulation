package controlcenters;

import controlcenters.strategies.DistributionStrategy;
import controlcenters.strategies.RoundRobinDistribution;
import exceptions.ImpossibleStationException;
import exceptions.NoBrokenVehicleException;
import exceptions.WrongObservableTypeException;
import exceptions.WrongObserverTypeException;
import helpers.Observable;
import helpers.Observer;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import professionals.Mecanic;
import stations.Station;
import users.User;
import vehicles.*;
import vehicles.bikeequipments.Bike;
import vehicles.vehiclestates.AvailableState;
import vehicles.vehiclestates.BrokenState;

/**
 * Central supervision entity of the system.
 * The ControlCenter monitors stations, users, vehicles and mechanics,
 * and applies redistribution, repair and theft rules.
 *
 * Implemented as a Singleton.
 */

public class ControlCenter implements Observer, Observable{

    /** Instance of the ControlCenter (Singleton) */
    private static ControlCenter instance = null;
    /** The list of all Stations */
    private List<Station> stations;
    /** The list of all Users */
    private List<User> users;
    /** The list of all the Broken Vehicles that aren't getting repared yet */
    private List<Vehicle> brokenVehicles;
    /** The list of recently created Vehicles, waiting to be distributed */
    private List<Vehicle> recentlyCreatedVehicles;
    /** The list of all the Mecanics */
    private List<Mecanic> mecanics;
    /** The Distribution Strategy we will use */
    private DistributionStrategy distributionStrategy;
    /** A list that changes every round with the stations that aren't already in oneRoundRiskStation and twoRoundRiskStation */
    private List<Station> allStations;
    /** The list of all the Stations that are at risk of breaking down in one round */
    private List<Station> oneRoundRiskStation;
    /** The list of all the Stations that are at risk of breaking down in two rounds */
    private List<Station> twoRoundRiskStation;
    /** A boolean indicating if a redistribution is needed */
    private boolean needRedistribution;


    /**
     * @return true if a redistribution is needed
     */
    public boolean isRedistributionNeeded() {
        return this.needRedistribution;
    }


    /**
     * Private constructor for the ControlCenter (Singleton)
     */
    private ControlCenter() {
        this.stations = new ArrayList<>();
        this.users = new ArrayList<>();
        this.brokenVehicles = new ArrayList<>();
        this.recentlyCreatedVehicles = new ArrayList<>();
        this.mecanics = new ArrayList<>();
        this.distributionStrategy = new RoundRobinDistribution();
        this.allStations = new ArrayList<>();
        this.oneRoundRiskStation = new ArrayList<>();
        this.twoRoundRiskStation = new ArrayList<>();
        this.needRedistribution = false;
    }

    /**
     * Get the instance of the ControlCenter (Singleton)
     * @return The instance of the ControlCenter
     */
    public static ControlCenter getInstance() {
        if (instance == null) {
            instance = new ControlCenter();
        }
        return instance;
    }

    /**
     * Reset the instance for testing purposes
     */
    public static void resetInstance() {
        instance = null;
    }

    /**
     * @return the list of all Stations
     */
    public List<Station> getStations() {
        return this.stations;
    }

    /**
     * @return the list of all Users
     */
    public List<User> getUsers() {
        return this.users;
    }

    /**
     * @return the list of all Broken Vehicles
     */
    public List<Vehicle> getBrokenVehicles() {
        return this.brokenVehicles;
    }

    /**
     * @return the list of all Mecanics
     */
    public List<Mecanic> getMecanics() {
        return this.mecanics;
    }

    /**
     * @return the list of recently created vehicles
     */
    public List<Vehicle> getRecentVehicles() {
        return this.recentlyCreatedVehicles;
    }

    /**
     * Generate the environment, for a simulation
     * @param nbStations The number of stations to create
     * @param nbVehicles The number of vehicles to create
     */
    public void generateEnvironment(int nbStations, int nbVehicles) {
        Random rand = new Random();
        for (int i = 0; i < nbStations; i++) {
            this.createStation(10 + rand.nextInt(11));
        }
        for (int i = 0; i < nbVehicles; i++) {
            Vehicle vehicle = VehicleRegistry.createRandomVehicle();
            if (vehicle instanceof Bike) {
                List<java.util.function.Function<Vehicle, Vehicle>> decorators = DecoratorRegistry.getDecorators(Bike.class);
                for (java.util.function.Function<Vehicle, Vehicle> decorator : decorators) {
                    if (rand.nextDouble() < 0.3) {
                        vehicle = decorator.apply(vehicle);
                    }
                }
            }
            this.addVehicleToRecentList(vehicle);
            if (!this.stations.isEmpty()) {
                Station station = this.stations.get(rand.nextInt(this.stations.size()));
                try {
                    station.addVehicle(vehicle);
                } catch (Exception e) {}
            }
        }
    }

    /**
     * Creates a stations and adds it to the list of stations
     */
    public Station createStation(int capacity) {
        Station station = null;
        try { station = new Station(capacity); } catch (ImpossibleStationException e) { System.err.println(e.getMessage()); }
        if (station != null) { 
            this.stations.add(station);
            station.setControlCenter(this);
        }
        return station;
    }

    /**
     * Creates a user and adds it to the list of users
     */
    public User createUser(String name, float balance) {
        User user = new User(name, balance);
        this.users.add(user);
        return user;
    }

    /**
     * Creates a mecanic and adds it to the list of mecanics
     */
    public Mecanic createMecanic() {
        Mecanic mecanic = new Mecanic();
        this.mecanics.add(mecanic);
        return mecanic;
    }

    /**
     * Adds the given Vehicle to the recentlyCreatedVehicles list
     */
    public void addVehicleToRecentList(Vehicle vehicle) {
        this.recentlyCreatedVehicles.add(vehicle);
    }

    /**
     * Find the station that contains the given vehicle
     * @param vehicle The vehicle to search for
     * @return The station containing the vehicle, or null if not found
     */
    public Station getStationOfVehicle(Vehicle vehicle) {
        for (Station station : this.stations) {
            if (station.getSlots().contains(vehicle)) {
                return station;
            }
        }
        return null;
    }

    /**
     * @return true if there are broken vehicles, else false
     */
    public boolean hasBrokenVehicles() {
        return !this.brokenVehicles.isEmpty();
    }

    /**
     * Can be called by Station or by Mecanic
     * @param observable The observable that notifies the ControlCenter
     * @throws WrongObservableTypeException If the observable is not a Station or a Mecanic
     */
    @Override
    public void update(Observable observable) throws WrongObservableTypeException{
        if (observable instanceof Station) {
            Station station = (Station) observable;

            // Check for broken vehicles
            for (Vehicle vehicle : station.getSlots()) {
                if (vehicle != null
                    && vehicle.getState() instanceof BrokenState
                    && !this.brokenVehicles.contains(vehicle)) {

                    this.brokenVehicles.add(vehicle);
                }
            }

            // Remove station from risk lists
            this.allStations.remove(station);
            this.oneRoundRiskStation.remove(station);
            this.twoRoundRiskStation.remove(station);

        } else if (observable instanceof Mecanic) {
            Mecanic mecanic = (Mecanic) observable;
            try {
                mecanic.getCurrentVehicle().repair();
            } catch (Exception e) {
                System.err.println(e.getMessage());
            }

        } else {
            throw new WrongObservableTypeException();
        }
    }

    /**
     * Notify the observer (Mecanic)
     * @param observer The observer to notify
     * @throws WrongObserverTypeException If the observer is not a Mecanic
     */
    @Override
    public void notify(Observer observer) throws WrongObserverTypeException {

        if (observer instanceof Mecanic) {
            Mecanic mecanic = (Mecanic) observer;
            mecanic.update(this);
        } else {
            throw new WrongObserverTypeException();
        }
    }


    /**
     * Return one broken vehicle from the list and removes it, if there is one
     * @return one broken vehicle
     * @throws NoBrokenVehicleException
     */
    public Vehicle getOneBrokenVehicle() throws NoBrokenVehicleException {
        if (!this.brokenVehicles.isEmpty()) {
            return this.brokenVehicles.remove(0);
        }
        throw new NoBrokenVehicleException();
    }

    /**
     * Execute the required action on the station (make a Vehicle get stolen, redistribute vehicles into this station, etc...)
     */
    public void processStationBeforeRedistribution(Station station) {
        if (station.getSlots().isEmpty()) {
            this.needRedistribution = true;
        }
        if (station.getNbUsedSlots() == station.getCapacity()) {
            this.needRedistribution = true;
        }
        if (station.getNbUsedSlots() == 1) {
            try {
                Vehicle v = station.getSlots().get(0);
                if (!(v.getState() instanceof vehicles.vehiclestates.StolenState)) {
                    v.getStolen(station);
                }
            } catch (Exception e) {}
        }
    }


    /**
     * Distributes broken Vehicles to the Mecanics for repair
     */
    public void distributeBrokenVehicles() {
        for (Mecanic mecanic : this.mecanics) {
            try { this.notify(mecanic); } catch (WrongObserverTypeException e) {}
        }
    }

    /**
     * Generate the station lists for redistribution
     */
    public void generateStationLists() {
        this.allStations.clear();
        for (Station station : this.stations) {
            if (!this.oneRoundRiskStation.contains(station) && !this.twoRoundRiskStation.contains(station)) {
                this.allStations.add(station);
            }
        }
    }


    /**
     * Check stations for redistribution needs
     */
    public void checkStations() {
        this.needRedistribution = false;

        for (Station station : new ArrayList<>(this.twoRoundRiskStation)) {
            this.processStationBeforeRedistribution(station);
        }
        this.twoRoundRiskStation.clear();

        this.twoRoundRiskStation.addAll(this.oneRoundRiskStation);
        this.oneRoundRiskStation.clear();

        this.oneRoundRiskStation.addAll(this.allStations);
        this.allStations.clear();
    }

    /**
     * Initialize the environment with stations, vehicles, and users
     * @param nbStations number of stations
     * @param nbVehicles number of vehicles
     * @param nbUsers number of users
     */
    public void init(int nbStations, int nbVehicles, int nbUsers) {
        generateEnvironment(nbStations, nbVehicles);
        for (int i = 0; i < nbUsers; i++) {
            createUser("User" + i, 100.0f + new Random().nextInt(100));
        } for (int i = 0; i < 3; i++) {
            createMecanic();
        } 
    }

    public void playOneRound() {
        Random rand = new Random();
        generateStationLists();

        for (User user : this.users) { // random user actions
            if (rand.nextDouble() < 0.3) { // 30% chance for each user to perform an action
                if (user.getCurrentVehicle() == null) {
                    List<Station> stations = getStations(); // try to rent a vehicle
                    if (!stations.isEmpty()) {
                        Station station = stations.get(rand.nextInt(stations.size()));
                        List<Vehicle> availableVehicles = new ArrayList<>();
                        for (Vehicle v : station.getSlots()) {
                            if (v != null && v.getState() instanceof AvailableState) {
                                availableVehicles.add(v);
                            }
                        }
                        if (!availableVehicles.isEmpty()) {
                            Vehicle vehicle = availableVehicles.get(rand.nextInt(availableVehicles.size()));
                            try {
                                vehicle.rentTo(user, station);
                                System.out.println(user.getName() + " rented a vehicle from station " + station.getId());
                            } catch (Exception e) {}
                        }
                    }
                } else {
                    List<Station> stations = getStations(); // try to deposit
                    if (!stations.isEmpty()) {
                        Station station = stations.get(rand.nextInt(stations.size()));
                        try {
                            user.getCurrentVehicle().depositTo(user, station);
                        } catch (Exception e) {}
                    }
                }
            }
        }

        for (Station station : this.stations) {
            station.checkTheftAfterRound();
        }

        
        checkStations();

        distributeBrokenVehicles();

        if (isRedistributionNeeded()) {
            System.out.println("  Redistribution of vehicles between stations...");
            DistributionStrategy strategy = new RoundRobinDistribution();
            strategy.distribute(new ArrayList<>(getStations()));
        }
    }
}