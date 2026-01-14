package exceptions;

public class NoBrokenVehicleException extends Exception {
    
    public NoBrokenVehicleException() {
        super("No broken vehicle available.");
    }

}
