package vehicles.vehiclestates;
import stations.Station;
import users.User;

public interface VehicleState {

    public void rentTo(User user, Station station) throws Exception;
    public void depositTo(User user, Station station) throws Exception;
    public void getStolen(Station station) throws Exception;
    public void breaks() throws Exception;
    public void repair() throws Exception;

}