package professionals;

import helpers.Observable;
import helpers.Observer;

public interface Professional extends Observer, Observable {
    
    public void update(Observable o);
    public void notify(Observer o);
    public void executeAction();

}
