package main;
import controlcenters.ControlCenter;
import java.util.List;
import java.util.Scanner;
import stations.Station;
import users.User;
import vehicles.Vehicle;
import vehicles.vehiclestates.BrokenState;
import vehicles.vehiclestates.StolenState;

public class Main {

    static {
        try {
            // Load vehicle classes
            Class.forName("vehicles.ClassicBike");
            Class.forName("vehicles.ElectricalBike");
            // Load decorator classes
            Class.forName("vehicles.bikeequipments.Basket");
            Class.forName("vehicles.bikeequipments.CarryLuggage");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    private static final int NB_STATIONS = 5;
    private static final int NB_VEHICLES = 20;
    private static final int NB_USERS = 10;
    private static final int NB_ROUNDS = 30;

    public static void main(String[] args) {
        ControlCenter controlCenter = ControlCenter.getInstance();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Entrer the number of wanted stations : ");
        int nb_station = scanner.nextInt();
        System.out.println("Enter the number of bike wanted : ");
        int nb_vehcile = scanner.nextInt();
        System.out.println("Enter the number of User wanted : ");
        int nb_user = scanner.nextInt();
        System.out.println("Enter the number of round of simulation wanted : ");
        int nb_round = scanner.nextInt();
        System.out.println("Initialisation...");

        // initialisation
        controlCenter.init(nb_station, nb_vehcile, nb_user);

        System.out.println("\n" + "═".repeat(70));
        System.out.println("   BIKE SHARING SIMULATION");
        System.out.println("  Configuration: " + nb_station + " stations | " + nb_vehcile + " vehicles | " + nb_user + " users | " + nb_round + " rounds");
        System.out.println("═".repeat(70) + "\n");
        
        System.out.println("Initial state:");
        printState(controlCenter);

        // simulation de rounds
        for (int round = 1; round <= nb_round; round++) {
            System.out.println("\n" + "─".repeat(70));
            System.out.println("Round " + round + " / " + nb_round);
            System.out.println("─".repeat(70));
            controlCenter.playOneRound();
            System.out.println("");
            printState(controlCenter);
        }

        System.out.println("\n" + "═".repeat(70));
        System.out.println("   Simulation completed");
        System.out.println("═".repeat(70));
    }

    private static void printState(ControlCenter controlCenter) {
        List<Station> stations = controlCenter.getStations();
        List<Vehicle> allVehicles = controlCenter.getRecentVehicles();
        int nbVehicles = allVehicles.size();
        for (Vehicle vehicle : allVehicles) {
            if (vehicle.getState() instanceof StolenState) nbVehicles--;
        }
        List<User> users = controlCenter.getUsers();

        System.out.println("Stations:");
        for (Station station : stations) {
            int brokenCount = 0;
            for (Vehicle v : station.getSlots()) {
                if (v != null && v.getState() instanceof BrokenState) brokenCount++;
            }
            String indicator;
            if (station.getNbUsedSlots() == 0) {
                indicator = " EMPTY";
            } else if (station.getNbUsedSlots() == station.getCapacity()) {
                indicator = " FULL ";
            } else {
                indicator = "      ";
            }
            String brokenInfo = brokenCount > 0 ? " (" + brokenCount + " )" : "";
            System.out.println("  " + indicator + " Station " + station.getId() + ": " + 
                             station.getNbUsedSlots() + " / " + station.getCapacity() + " vehicles" + brokenInfo);
        }

        long usersRenting = users.stream().filter(u -> u.getCurrentVehicle() != null).count();
        System.out.println("\n Stats: " + nbVehicles + " vehicles total  |  " + 
                         usersRenting + " users renting  |  " +
                         controlCenter.getBrokenVehicles().size() + " awaiting repair");
    }
}