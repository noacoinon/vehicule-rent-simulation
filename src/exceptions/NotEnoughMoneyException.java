package exceptions;

public class NotEnoughMoneyException extends Exception{

    public NotEnoughMoneyException(){
        super("Not Enough Money to rent this bike");
    }

}
