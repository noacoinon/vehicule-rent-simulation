package exceptions;

public class VehicleCannotBeRentedException extends Exception{
    public VehicleCannotBeRentedException(){
        super("The vehicle is broken and cannot be rented.");
    }
}
