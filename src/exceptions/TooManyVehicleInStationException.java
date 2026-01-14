package exceptions;

public class TooManyVehicleInStationException extends Exception{
    
    public TooManyVehicleInStationException () {
        super ("There is not Enough space to park a vehicle in this station");
    }
}
