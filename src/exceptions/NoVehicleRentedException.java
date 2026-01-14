package exceptions;

public class NoVehicleRentedException extends Exception{

    public NoVehicleRentedException() {
        super("You can't end a rent if you aren't renting anything !");
    }
    
}
