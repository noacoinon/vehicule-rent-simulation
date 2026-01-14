package helpers;

import exceptions.WrongObserverTypeException;

/***
 * Interface that represente an object that can send message to another
 * @author Noa Coinon
 * @version 1.0.0
 */
public interface Observable {

    public void notify(Observer observer) throws WrongObserverTypeException;
    
}
