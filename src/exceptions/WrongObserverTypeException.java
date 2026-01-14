package exceptions;

public class WrongObserverTypeException extends Exception{
    
    public WrongObserverTypeException(){
        super("Wrong Observer Type for this notification");
    }
}
