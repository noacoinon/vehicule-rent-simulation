package test.stations;

import exceptions.ImpossibleStationException;
import exceptions.WrongObservableTypeException;
import helpers.Observable;
import stations.Station;

public class StationMock extends Station{

    public StationMock() throws ImpossibleStationException{
        super(10);
    }

    private boolean reached = false;

    public boolean getReached(){
        return reached;
    }

    @Override
    public void update(Observable observable) throws WrongObservableTypeException {
        reached = true;
    }
    
}
