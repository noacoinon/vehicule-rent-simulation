package exceptions;

public class VehicleCannotBeStolenException extends Exception{
    public VehicleCannotBeStolenException(){
        super("The vehicle cannot be stolen, it is rented or broken");
    }
}
