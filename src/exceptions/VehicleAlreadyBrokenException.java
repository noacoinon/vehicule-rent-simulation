package exceptions;

public class VehicleAlreadyBrokenException extends Exception{
    public VehicleAlreadyBrokenException(){
        super("The vehicle is already broken.");
    }
}
