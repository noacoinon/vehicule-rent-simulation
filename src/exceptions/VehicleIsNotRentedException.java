package exceptions;

public class VehicleIsNotRentedException extends Exception{
    public VehicleIsNotRentedException(){
        super("The vehicle is not rented and was stolen.");
    }
}
