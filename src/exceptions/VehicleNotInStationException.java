package exceptions;
/***
 * Exception triggerd when you want to acces a vehicle that is not in the station
 * @author Noa Coinon
 * @version 1.0.0
 */
public class VehicleNotInStationException extends Exception{
    
    public VehicleNotInStationException () {
        super("The vehicle is not in the station");
    }
    
}
