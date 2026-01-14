package exceptions;

public class RentAlreadyAVehicleException extends Exception{
    
    public RentAlreadyAVehicleException(){
        super("You cann't rent several vehicule at the same time !");
    }
}
