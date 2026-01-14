package exceptions;

public class VehicleAlreadyInStationException extends Exception{
    public VehicleAlreadyInStationException(){
        super("The vehicle is already in a station.");
    }
}
