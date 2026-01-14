package exceptions;

public class WrongObservableTypeException extends Exception{

    public WrongObservableTypeException (){
        super("Wrong Observable Type for this update");
    }
    
}
