package exceptions;

public class NotInListException extends Exception{
    public NotInListException(){
        super("The elment is not in the list");
    }
}
