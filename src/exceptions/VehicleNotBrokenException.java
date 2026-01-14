package exceptions;

public class VehicleNotBrokenException extends Exception{

    public VehicleNotBrokenException(){
        super("The vehicle is not broken.");
    }

}
