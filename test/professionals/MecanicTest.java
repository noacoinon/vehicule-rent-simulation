package test.professionals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import professionals.Mecanic;
import controlcenters.ControlCenter;
import vehicles.ClassicBike;
import vehicles.vehiclestates.BrokenState;
import vehicles.Vehicle;
import test.professionals.MecanicMock;

public class MecanicTest {

    private Mecanic mecanic;
    private ControlCenter controlCenter;
    private MecanicMock mecanicMock;

    @BeforeEach
    public void init() {
        ControlCenter.resetInstance();
        controlCenter = ControlCenter.getInstance();
        controlCenter.createStation(10); // Add a station for testing
        mecanic = new Mecanic();
        mecanicMock = new MecanicMock();
    }

    @Test
    public void constructorInitializesProperly() {
        assertNull(mecanic.getCurrentVehicle());
    }

    @Test
    public void updateWithNoBrokenVehiclesDoesNothing() {
        assertFalse(controlCenter.hasBrokenVehicles());
        mecanic.update(controlCenter);
        assertNull(mecanic.getCurrentVehicle());
    }

    @Test
    public void updateAssignsBrokenVehicleWhenAvailable() {
        Vehicle vehicle = new ClassicBike();
        vehicle.setState(new BrokenState(vehicle));
        controlCenter.getStations().get(0).addVehicle(vehicle);
        try { controlCenter.getStations().get(0).notify(controlCenter); } catch (Exception e) {}

        assertTrue(controlCenter.hasBrokenVehicles());
        assertNull(mecanicMock.getCurrentVehicle());

        mecanicMock.update(controlCenter);

        assertNotNull(mecanicMock.getCurrentVehicle());
        assertEquals(vehicle, mecanicMock.getCurrentVehicle());
    }

    @Test
    public void updateCallsRepairOnCurrentVehicle() {
        Vehicle vehicle = new ClassicBike();
        vehicle.setState(new BrokenState(vehicle));
        mecanicMock.setCurrentVehicle(vehicle);
        assertTrue(vehicle.getState() instanceof BrokenState);
        try {
            controlCenter.update(mecanicMock);
            assertFalse(vehicle.getState() instanceof BrokenState);  // Assuming repair changes state
        } catch (Exception e) {
            fail("Should not throw exception");
        }
    }
}