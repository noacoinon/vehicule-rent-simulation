package exceptions;

public class VehicleCannotBreakNowException extends Exception{
    public VehicleCannotBreakNowException(){
        super("The vehicle cannot break, it was stolen");
    }
}
