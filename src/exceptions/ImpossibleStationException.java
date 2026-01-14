package exceptions;

public class ImpossibleStationException extends Exception {
    
    public ImpossibleStationException() {
        super("A station must have between 10 an 20 slots to be created.");
    }

}
