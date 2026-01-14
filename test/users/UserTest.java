package test.users;

import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import controlcenters.ControlCenter;
import exceptions.ImpossibleStationException;
import exceptions.NoVehicleRentedException;
import exceptions.NotEnoughMoneyException;
import exceptions.RentAlreadyAVehicleException;
import exceptions.TooManyVehicleInStationException;
import exceptions.VehicleNotInStationException;
import exceptions.WrongObserverTypeException;
import stations.Station;
import users.User;
import vehicles.ClassicBike;
import vehicles.ElectricalBike;
import vehicles.Vehicle;
import vehicles.vehiclestates.RentedState;
public class UserTest {
    
    private User user;
    private Vehicle vehicle;
    private Station station;
    private ControlCenter controlCenter;

    @BeforeEach
    public void init(){
        user = new User("test", 100.0f);
        vehicle = new ClassicBike();
        try{
            station = new Station(10);
        }catch(ImpossibleStationException e){}
    }

    @Test
    public void rentalRequestWhenAlreadyVehicle(){
        Vehicle vehicle2 = new ElectricalBike();
        user.setCurrentVehicle(vehicle);
        assertThrows(RentAlreadyAVehicleException.class, ()-> {user.sendRentalRequest(station, vehicle2);});
    }

    @Test
    public void rentalRequestWhenNotEnoughMoney(){
        station.addVehicle(vehicle);
        user.setBalance(45.0f);
        assertThrows(NotEnoughMoneyException.class, () -> {user.sendRentalRequest(station, vehicle);});
        
    }

    @Test
    public void rentalRequestWhenVehcileNotInStation(){
        assertThrows(VehicleNotInStationException.class, ()->{user.sendRentalRequest(station, vehicle);});
    }

    @Test
    public void rentalRequestWheneverythingsGoods(){
        station.addVehicle(vehicle);
        float oldBalance = user.getBalance();
        try{
            user.sendRentalRequest(station, vehicle);
        }catch(Exception e){

        }
        assertTrue(user.getWantedVehicle() == vehicle);
        assertTrue(user.getCurrentVehicle() == vehicle);
        assertTrue(user.getBalance() == oldBalance - vehicle.getPrice());
        assertTrue(!station.getSlots().remove(vehicle));
    }
    
    @Test
    public void depositRequestWhenStationFull() {
        for(int i = 0; i<10; i++){
            station.addVehicle(new ElectricalBike());
        }
        user.setCurrentVehicle(vehicle);
        assertThrows(TooManyVehicleInStationException.class, ()->{user.sendDepositRequest(station);;});
    }

    @Test
    public void depositRequestWhenNoVehicleRented(){
        assertThrows(NoVehicleRentedException.class, ()->{user.sendDepositRequest(station);});
    }

    @Test
    public void depositRequestWhenEverythingsOkay(){
        vehicle.setState(new RentedState(vehicle));
        user.setCurrentVehicle(vehicle);
        try{
            user.sendDepositRequest(station); //faild
        }catch(Exception e){
            assertTrue(false);
        }
        assertTrue(user.getCurrentVehicle() == null);
        assertTrue(station.getSlots().contains(vehicle)); 
    }

    @Test
    public void notifyWhenWrongObserverIsPut() {
        assertThrows(WrongObserverTypeException.class, ()->{user.notify(controlCenter);});
    }

}
