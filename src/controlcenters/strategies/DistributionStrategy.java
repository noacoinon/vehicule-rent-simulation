package controlcenters.strategies;

import java.util.ArrayList;
import stations.Station;

/***
 * Interface for all the strategy to redistribute bikes between stations
 * @author Noa Coinon
 * @version 1.0.0
 */
public interface DistributionStrategy {

    /***
     * Methode used to redistribute the vehicles between the stations 
     * @param stations List of all the stations
     * @since 1.0.0
     */
    public void distribute(ArrayList<Station> stations);
    
}
