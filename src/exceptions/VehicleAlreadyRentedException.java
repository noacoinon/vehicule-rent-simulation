package exceptions;

public class VehicleAlreadyRentedException extends Exception{
    public VehicleAlreadyRentedException(){
        super("The vehicle is already rented.");
    }
}
