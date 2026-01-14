package test.professionals;

import helpers.Observable;
import professionals.Mecanic;
import vehicles.Vehicle;

public class MecanicMock extends Mecanic {

    private Vehicle mockCurrentVehicle;
    private boolean updateCalled = false;

    public void setCurrentVehicle(Vehicle vehicle) {
        this.mockCurrentVehicle = vehicle;
    }

    @Override
    public Vehicle getCurrentVehicle() {
        return mockCurrentVehicle;
    }

    @Override
    public void update(Observable o) {
        updateCalled = true;
        super.update(o);
        mockCurrentVehicle = super.getCurrentVehicle();
    }

    public boolean wasUpdateCalled() {
        return updateCalled;
    }

    public void resetUpdateCalled() {
        updateCalled = false;
    }

    @Override
    public void executeAction(){
        // Do nothing to avoid random repair
    }
}