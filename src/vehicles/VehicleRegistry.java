package vehicles;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class VehicleRegistry {

    private static final List<VehicleCreator> creators = new ArrayList<>();
    private static final Random random = new Random();

    /**
     * Registers a vehicle creator
     * @param creator the creator to register
     */
    public static void register(VehicleCreator creator) {
        creators.add(creator);
    }

    /**
     * Creates a random vehicle using registered creators
     * @return a new random Vehicle, or null if no creators registered
     */
    public static Vehicle createRandomVehicle() {
        if (creators.isEmpty()) {
            return null;
        }
        int index = random.nextInt(creators.size());
        return creators.get(index).create();
    }
}