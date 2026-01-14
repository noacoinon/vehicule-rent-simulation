package exceptions;

public class VehicleAlreadyStolenException extends Exception{
    public VehicleAlreadyStolenException(){
        super("The vehicle is already stolen.");
    }
}
