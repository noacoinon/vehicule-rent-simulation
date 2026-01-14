package vehicles;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class DecoratorRegistry {

    private static final Map<Class<?>, List<Function<Vehicle, Vehicle>>> decorators = new HashMap<>();

    /**
     * Registers a decorator for a specific vehicle type
     * @param type the class of the vehicle type that can be decorated
     * @param decorator a function that takes a vehicle and returns the decorated vehicle
     */
    public static void register(Class<?> type, Function<Vehicle, Vehicle> decorator) {
        decorators.computeIfAbsent(type, k -> new ArrayList<>()).add(decorator);
    }

    /**
     * Gets the list of decorators for a specific vehicle type
     * @param type the class of the vehicle type
     * @return the list of decorator functions
     */
    public static List<Function<Vehicle, Vehicle>> getDecorators(Class<?> type) {
        return decorators.getOrDefault(type, Collections.emptyList());
    }
}