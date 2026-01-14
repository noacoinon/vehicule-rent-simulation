package helpers;

import exceptions.WrongObservableTypeException;

/***
 * Interface that represent an object that listen to another
 * @author Noa Coinon
 * @version 1.0.0
 */
public interface Observer {

    public void update(Observable observable) throws WrongObservableTypeException;
    
}
